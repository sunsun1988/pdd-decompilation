package com.xunmeng.pinduoduo.deviceinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.sensitive_api.p;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private Context F;

    /* renamed from: a  reason: collision with root package name */
    public final String f14318a = "PhoneInfoHelper";
    private final String E = "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper";
    public final String b = "unknown";
    private int G = -1;
    private int H = -1;
    private float I = -1.0f;
    private int J = -1;
    private float K = -1.0f;
    private boolean L = false;
    private boolean M = false;
    private boolean N = false;

    private void O() {
        WindowManager windowManager;
        if (Build.VERSION.SDK_INT < 17 || (windowManager = (WindowManager) l.P(this.F, "window")) == null) {
            return;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        this.G = displayMetrics.widthPixels;
        int i = displayMetrics.heightPixels;
        this.H = i;
        int i2 = this.G;
        if (i2 > i) {
            this.G = i;
            this.H = i2;
        }
        float f = this.G / displayMetrics.xdpi;
        float f2 = this.H / displayMetrics.ydpi;
        this.I = (float) com.xunmeng.pinduoduo.deviceinfo.a.a.b(Math.sqrt((f * f) + (f2 * f2)), 2);
        int i3 = this.G;
        int i4 = this.H;
        double sqrt = Math.sqrt((i3 * i3) + (i4 * i4));
        double d = this.I;
        Double.isNaN(d);
        this.J = (int) (sqrt / d);
        this.K = com.xunmeng.pinduoduo.aop_defensor.d.d(defaultDisplay);
    }

    private void P() {
        boolean z;
        boolean z2;
        SensorManager sensorManager = (SensorManager) l.P(this.F, "sensor");
        if (sensorManager == null) {
            return;
        }
        boolean z3 = true;
        if (p.a(sensorManager, 1, "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper") != null) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        if (p.a(sensorManager, 4, "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.M = z2;
        if (p.a(sensorManager, 2, "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper") == null) {
            z3 = false;
        }
        this.N = z3;
    }

    public long o() {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        long j = -1;
        if (Build.VERSION.SDK_INT >= 16) {
            ActivityManager activityManager = (ActivityManager) l.P(this.F, "activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager == null) {
                return -1L;
            }
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        }
        try {
            randomAccessFile = new RandomAccessFile("/proc/meminfo", "r");
        } catch (Exception e2) {
            randomAccessFile = null;
            e = e2;
        } catch (Throwable th2) {
            randomAccessFile = null;
            th = th2;
            com.aimi.android.common.util.g.d(randomAccessFile);
            throw th;
        }
        try {
            try {
                Matcher matcher = Pattern.compile("(\\d+)").matcher(randomAccessFile.readLine());
                while (matcher.find()) {
                    String group = matcher.group(1);
                    if (group != null) {
                        j = Long.parseLong(group);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                com.aimi.android.common.util.g.d(randomAccessFile);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            Logger.i("PhoneInfoHelper", e);
            com.aimi.android.common.util.g.d(randomAccessFile);
            return j;
        }
        com.aimi.android.common.util.g.d(randomAccessFile);
        return j;
    }

    public long p() {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                return new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes();
            } catch (Exception e) {
                Logger.i("PhoneInfoHelper", e);
            }
        } else {
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                return statFs.getBlockSize() * statFs.getBlockCount();
            } catch (Exception e2) {
                Logger.i("PhoneInfoHelper", e2);
            }
        }
        return -1L;
    }

    public int q() {
        TelephonyManager telephonyManager;
        if (Build.VERSION.SDK_INT < 23 || (telephonyManager = (TelephonyManager) l.P(this.F, "phone")) == null) {
            return -1;
        }
        return telephonyManager.getPhoneCount();
    }

    public String r() {
        WifiManager wifiManager = (WifiManager) l.P(this.F.getApplicationContext(), "wifi");
        if (Build.VERSION.SDK_INT >= 21 && wifiManager != null) {
            try {
                if (wifiManager.is5GHzBandSupported()) {
                    return "5G";
                }
                return "2.4G";
            } catch (Exception e) {
                Logger.i("PhoneInfoHelper", e);
            }
        }
        return "unknown";
    }

    public String s() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS[0];
        }
        return "unknown";
    }

    public String w() {
        String str = "unknown";
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("/system/bin/cat");
            arrayList.add("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            InputStream inputStream = com.xunmeng.pinduoduo.sensitive_api.d.a.f(arrayList, "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper").start().getInputStream();
            byte[] bArr = new byte[24];
            String str2 = com.pushsdk.a.d;
            while (inputStream.read(bArr) != -1) {
                str2 = str2 + new String(bArr);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "unknown";
            }
            inputStream.close();
            str = str2;
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return l.l(str);
    }

    public String x() {
        String str = "unknown";
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("/system/bin/cat");
            arrayList.add("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq");
            InputStream inputStream = com.xunmeng.pinduoduo.sensitive_api.d.a.f(arrayList, "com.xunmeng.pinduoduo.deviceinfo.PhoneInfoHelper").start().getInputStream();
            byte[] bArr = new byte[24];
            String str2 = com.pushsdk.a.d;
            while (inputStream.read(bArr) != -1) {
                str2 = str2 + new String(bArr);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "unknown";
            }
            inputStream.close();
            str = str2;
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return l.l(str);
    }

    public String y() {
        String str;
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr = Build.SUPPORTED_ABIS;
            str = com.pushsdk.a.d;
            for (String str2 : strArr) {
                str = str + str2 + " ";
            }
        } else {
            str = Build.CPU_ABI + " " + Build.CPU_ABI2;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return "unknown";
    }

    public String z() {
        String str = Build.FINGERPRINT;
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        return str;
    }

    public b(Context context) {
        this.F = context;
        O();
        P();
    }

    public String A() {
        return com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.board.platform", "unknown");
    }

    public String B() {
        return com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.product.odm.device", "unknown");
    }

    public String C() {
        return com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.product.odm.name", "unknown");
    }

    public String D() {
        return com.xunmeng.pinduoduo.basekit.util.e.a().c("ro.config.cpu_info_display", "unknown");
    }

    public String t() {
        return DeviceUtil.getKernelInfo();
    }

    public String u() {
        return DeviceUtil.getRomDetailVersion();
    }

    public String v() {
        return DeviceUtil.getSecurePatchVersion();
    }

    public String c() {
        return Build.MODEL;
    }

    public String d() {
        return Build.MANUFACTURER;
    }

    public String e() {
        return Build.BRAND;
    }

    public String f() {
        return Build.VERSION.RELEASE;
    }

    public int g() {
        return this.G;
    }

    public int h() {
        return this.H;
    }

    public float i() {
        return this.I;
    }

    public int j() {
        return this.J;
    }

    public float k() {
        return this.K;
    }

    public boolean l() {
        return this.L;
    }

    public boolean m() {
        return this.M;
    }

    public boolean n() {
        return this.N;
    }
}
