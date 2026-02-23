package com.xunmeng.pinduoduo.safemode;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.Closeable;
import java.io.File;
import java.util.Properties;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ad {
    private static volatile SharedPreferences k = null;
    private static Boolean l = null;
    private static String m = "";

    public static int c() {
        try {
            return n().getInt("enter_safe_mode_level", 0);
        } catch (Exception e) {
            Logger.e("PDD.SafeModeUtils", "getSafeModeFlag error!", e);
            return 0;
        }
    }

    public static boolean d() {
        boolean z;
        try {
            if (l == null) {
                if (!n().getBoolean("enter_safe_mode", false) && n().getInt("enter_safe_mode_level", 0) == 0) {
                    z = false;
                    l = Boolean.valueOf(z);
                }
                z = true;
                l = Boolean.valueOf(z);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KK\u0005\u0007%s", "0", l);
            return l.booleanValue();
        } catch (Exception e) {
            Logger.e("PDD.SafeModeUtils", "hasEnterSafeMode error!", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074JA", "0");
            l = false;
            n().edit().putBoolean("enter_safe_mode", false).apply();
            n().edit().putInt("enter_safe_mode_level", 0).apply();
        } catch (Exception e) {
            Logger.e("PDD.SafeModeUtils", "clearFlag error!", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(int i) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074K9", "0");
            l = true;
            n().edit().putInt("enter_safe_mode_level", i).commit();
        } catch (Exception e) {
            Logger.e("PDD.SafeModeUtils", "setSafeModeFlag error!", e);
        }
    }

    public static File e(Context context) {
        File file = new File(com.xunmeng.pinduoduo.aop_defensor.l.E(context), "safe_mode");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.safemode.k_0#a");
        }
        return file;
    }

    public static File f(Context context) {
        File file = new File(e(context), "unsafe");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.safemode.k_0#b");
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static String i(Context context) {
        Closeable closeable;
        if (TextUtils.isEmpty(m)) {
            ?? properties = new Properties();
            ?? r1 = 0;
            r1 = 0;
            try {
                try {
                    r1 = context.getResources().getAssets().open("ci.properties");
                    properties.load(r1);
                    closeable = r1;
                } catch (Exception e) {
                    Logger.e("PDD.SafeModeUtils", "getAPKArch error!", e);
                    closeable = r1;
                }
                com.aimi.android.common.util.g.d(closeable);
                r1 = com.pushsdk.a.d;
                String property = properties.getProperty("arch", com.pushsdk.a.d);
                m = property;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lg\u0005\u0007%s", "0", property);
            } catch (Throwable th) {
                com.aimi.android.common.util.g.d(r1);
                throw th;
            }
        }
        return m;
    }

    private static SharedPreferences n() {
        if (k == null) {
            k = NewBaseApplication.c().getSharedPreferences("safemode", 0);
        }
        return k;
    }

    public static int g(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int h(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static byte[] j(byte[] bArr, String str) {
        byte[] o = o(str);
        byte[] bArr2 = new byte[bArr.length];
        if (o == null) {
            return bArr2;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            i2 = ((o[i] & 255) + i2) & 255;
            byte b = o[i];
            o[i] = o[i2];
            o[i2] = b;
            bArr2[i3] = (byte) (o[((o[i] & 255) + (o[i2] & 255)) & 255] ^ bArr[i3]);
        }
        return bArr2;
    }

    private static byte[] o(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[TDnsSourceType.kDSourceProxy];
        for (int i = 0; i < 256; i++) {
            bArr[i] = (byte) i;
        }
        if (bytes.length == 0) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            i3 = ((bytes[i2] & 255) + (bArr[i4] & 255) + i3) & 255;
            byte b = bArr[i4];
            bArr[i4] = bArr[i3];
            bArr[i3] = b;
            i2 = (i2 + 1) % bytes.length;
        }
        return bArr;
    }
}
