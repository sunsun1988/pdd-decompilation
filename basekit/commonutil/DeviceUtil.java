package com.xunmeng.pinduoduo.basekit.commonutil;

import android.app.PddActivityThread;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.PddSystemProperties;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure_interface.d;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class DeviceUtil {
    private static String romBuildId = null;
    private static String romVersion = null;
    private static long sAccessibilityCacheGap = 1000;
    private static boolean sEnableAccessibilityCache;
    private static long sLastAccessibilityUpdateTime;

    public static int getStreamVolume(Context context, int i) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return 0;
            }
            return audioManager.getStreamVolume(i);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String getKernelInfo() {
        String str;
        int i = Build.VERSION.SDK_INT;
        String str2 = com.pushsdk.a.d;
        if (i >= 26) {
            try {
                if (com.xunmeng.pinduoduo.basekit.common.a.a()) {
                    str = d.a().y(19);
                } else {
                    str = "uname -a";
                }
                Process a2 = com.xunmeng.pinduoduo.sensitive_api.d.a.a(str, "com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil");
                InputStream inputStream = null;
                if (a2 != null && a2.waitFor(1L, TimeUnit.SECONDS)) {
                    inputStream = a2.getInputStream();
                }
                if (inputStream != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 100);
                    String readLine = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(readLine)) {
                        str2 = readLine;
                    }
                    bufferedReader.close();
                }
            } catch (Exception e) {
                Logger.e("DeviceUtil", e);
            }
        } else {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/version"));
                String readLine2 = bufferedReader2.readLine();
                if (!TextUtils.isEmpty(readLine2)) {
                    str2 = readLine2;
                }
                bufferedReader2.close();
            } catch (IOException e2) {
                Logger.e("DeviceUtil", e2);
            }
        }
        return str2;
    }

    @Deprecated
    public static String getNetworkOperator(Context context) {
        return com.xunmeng.pinduoduo.sensitive_api.k.c.b(context, "com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil");
    }

    public static int getPhoneCount(Context context) {
        int i;
        Object invoke;
        if (Build.VERSION.SDK_INT >= 21) {
            i = 2;
        } else {
            i = 1;
        }
        TelephonyManager telephonyManager = getTelephonyManager(context);
        if (telephonyManager == null) {
            return i;
        }
        try {
        } catch (Exception e) {
            Logger.e("DeviceUtil", e);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return telephonyManager.getPhoneCount();
        }
        if (Build.VERSION.SDK_INT >= 21 && (invoke = telephonyManager.getClass().getMethod("getPhoneCount", new Class[0]).invoke(telephonyManager, new Object[0])) != null) {
            return b.a(invoke.toString());
        }
        return i;
    }

    public static String getPhoneInfo() {
        return getVendor() + "-" + getPhoneModel() + "-" + getSystemName();
    }

    public static String getPhoneModelWithManufacturer() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String getPhoneType(Context context) {
        int i;
        String str;
        String str2 = com.pushsdk.a.d;
        try {
            String c = com.xunmeng.pinduoduo.basekit.e.a.a().c();
            if (TextUtils.isEmpty(c)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    i = telephonyManager.getPhoneType();
                } else {
                    i = 0;
                }
                if (i != 1) {
                    if (i != 2) {
                        str = EBizType.UNKNOWN_BIZCODE;
                    } else {
                        str = "CDMA";
                    }
                } else {
                    str = "GSM";
                }
                str2 = str;
                com.xunmeng.pinduoduo.basekit.e.a.a().d(str2);
                return str2;
            }
            return c;
        } catch (SecurityException e) {
            Logger.e("DeviceUtil", e);
            return str2;
        }
    }

    public static String getRomBuildId() {
        if (!TextUtils.isEmpty(romBuildId)) {
            return romBuildId;
        }
        if (RomOsUtil.b()) {
            romBuildId = getSystemPropertiesValue("ro.build.version.incremental");
        } else if (RomOsUtil.d()) {
            String systemPropertiesValue = getSystemPropertiesValue("sys.build.display.full_id");
            romBuildId = systemPropertiesValue;
            if (TextUtils.isEmpty(systemPropertiesValue)) {
                romBuildId = getSystemPropertiesValue("ro.build.display.full_id");
            }
            if (TextUtils.isEmpty(romBuildId)) {
                romBuildId = getSystemPropertiesValue("ro.build.display.id");
            }
        } else if (RomOsUtil.c()) {
            romBuildId = getSystemPropertiesValue("ro.vivo.product.version");
        } else if (RomOsUtil.a()) {
            romBuildId = getSystemPropertiesValue("ro.build.display.id");
        } else if (RomOsUtil.e()) {
            romBuildId = getSystemPropertiesValue("ro.build.display.id");
        } else if (TextUtils.equals(Build.MANUFACTURER, "OnePlus")) {
            romBuildId = getSystemPropertiesValue("ro.rom.version");
        } else if (RomOsUtil.h()) {
            romBuildId = getSystemPropertiesValue("ro.build.display.id");
        } else {
            romBuildId = getSystemPropertiesValue("ro.build.display.id");
        }
        return romBuildId;
    }

    public static String getRomVersion() {
        String str = romVersion;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            str = c.a();
        } catch (Exception e) {
            Logger.logE("DeviceUtil", e.getMessage(), "0");
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        romVersion = str;
        return str;
    }

    public static String getSystemName() {
        return "Android" + getOsInfo();
    }

    public static String getSystemPropertiesValue(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    public static TelephonyManager getTelephonyManager(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return (TelephonyManager) context.getSystemService("phone");
        } catch (SecurityException e) {
            Logger.logE("DeviceUtil", e.getMessage(), "0");
            return null;
        } catch (Exception e2) {
            Logger.logE("DeviceUtil", e2.getMessage(), "0");
            return null;
        }
    }

    public static boolean enableAccessibility() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - sLastAccessibilityUpdateTime > sAccessibilityCacheGap) {
            sAccessibilityCacheGap = b.b(Configuration.getInstance().getConfiguration("base.enable_accessibility_gap", "1000"));
            sEnableAccessibilityCache = enableAccessibilityInternal();
            sLastAccessibilityUpdateTime = currentTimeMillis;
        }
        return sEnableAccessibilityCache;
    }

    private static boolean enableAccessibilityInternal() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) NewBaseApplication.getContext().getSystemService("accessibility");
        if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        return false;
    }

    public static String getHwMagicUiVersion() {
        if (!RomOsUtil.a()) {
            return com.pushsdk.a.d;
        }
        return PddSystemProperties.get("ro.build.version.magic", com.pushsdk.a.d);
    }

    public static String getRomDetailVersion() {
        String str;
        if (RomOsUtil.b()) {
            str = Build.VERSION.INCREMENTAL;
        } else {
            str = com.pushsdk.a.d;
        }
        if (RomOsUtil.c()) {
            str = PddSystemProperties.get("ro.vivo.os.build.display.id");
        }
        if (RomOsUtil.h()) {
            String str2 = PddSystemProperties.get("ro.build.version.sep");
            if (!TextUtils.isEmpty(str2)) {
                long b = b.b(str2);
                if (b > 0) {
                    long j = b - 90000;
                    str = "One UI " + (j / VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) + "." + ((j % VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) / 100);
                }
            }
        }
        if ("ONEPLUS".equals(RomOsUtil.j())) {
            str = PddSystemProperties.get("ro.rom.version");
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return RomOsUtil.k();
    }

    public static String getSecurePatchVersion() {
        return c.d();
    }

    public static String getUUID(Context context) {
        return com.xunmeng.pinduoduo.basekit.f.a.a().b();
    }

    public static boolean isEmulator(Context context) {
        return com.xunmeng.pinduoduo.basekit.c.c.a().b(context);
    }

    public static boolean isPddAppClone() {
        String str = PddActivityThread.getApplication().getApplicationInfo().dataDir;
        if (!TextUtils.equals(str, "/data/user/0/com.xunmeng.pinduoduo") && !TextUtils.equals(str, "/data/data/com.xunmeng.pinduoduo")) {
            return true;
        }
        return false;
    }

    public static String getOsInfo() {
        return Build.VERSION.RELEASE;
    }

    public static String getPhoneModel() {
        return Build.MODEL;
    }

    public static String getVendor() {
        return Build.BRAND;
    }
}
