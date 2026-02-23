package com.xunmeng.pinduoduo.apm.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static String v;
    private static final FileFilter r = new FileFilter() { // from class: com.xunmeng.pinduoduo.apm.common.utils.c.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    };
    private static long s = 0;
    private static long t = 0;
    private static int u = 0;
    private static int w = 0;
    private static long x = 0;
    private static Boolean y = null;

    private static int A(String str) {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, "UTF-8"));
                    String readLine = bufferedReader.readLine();
                    bufferedReader.close();
                    if (readLine != null && readLine.matches("0-[\\d]+$")) {
                        int a2 = com.xunmeng.pinduoduo.apm.common.c.a.a(com.xunmeng.pinduoduo.aop_defensor.i.a(readLine, 2)) + 1;
                        try {
                            fileInputStream2.close();
                        } catch (IOException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        return a2;
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                    return 0;
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    ThrowableExtension.printStackTrace(e);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            ThrowableExtension.printStackTrace(e4);
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            ThrowableExtension.printStackTrace(e5);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            e = e6;
        }
    }

    private static boolean z() {
        Process process = null;
        try {
            process = com.xunmeng.pinduoduo.apm.common.c.h().o().K(new String[]{"/system/xbin/which", "su"}, c.class.getName());
            boolean z = new BufferedReader(new InputStreamReader(process.getInputStream())).readLine() != null;
            if (process != null) {
                process.destroy();
            }
            return z;
        } catch (Throwable unused) {
            if (process != null) {
                process.destroy();
            }
            return false;
        }
    }

    private static int B(String str) {
        File[] listFiles = new File(str).listFiles(r);
        if (listFiles == null) {
            return 0;
        }
        return listFiles.length;
    }

    private static int C() {
        int i;
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            i = A("/sys/devices/system/cpu/possible");
            if (i == 0) {
                i = A("/sys/devices/system/cpu/present");
            }
            if (i == 0) {
                i = B("/sys/devices/system/cpu/");
            }
        } catch (Exception unused) {
            i = 0;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    private static void D() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        long j;
        int C = C();
        for (int i = 0; i < C; i++) {
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    bufferedReader = new BufferedReader(fileReader, 1024);
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                }
            } catch (Throwable th3) {
                fileReader = null;
                th = th3;
                bufferedReader = null;
            }
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    j = com.xunmeng.pinduoduo.apm.common.c.b.a(readLine);
                } else {
                    j = 0;
                }
                if (x < j) {
                    x = j;
                }
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.DeviceUtil", String.format(Locale.getDefault(), "initCpuFreq  [%d, %d Khz]", Integer.valueOf(i), Long.valueOf(j)));
                try {
                    bufferedReader.close();
                    fileReader.close();
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.DeviceUtil", "initCpuFreq error", th);
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileReader != null) {
                        fileReader.close();
                    }
                } catch (Throwable th5) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            ThrowableExtension.printStackTrace(e2);
                            throw th5;
                        }
                    }
                    if (fileReader != null) {
                        fileReader.close();
                    }
                    throw th5;
                }
            }
        }
    }

    public static boolean a() {
        boolean z;
        if (y == null) {
            if (!b() && !c() && !z()) {
                z = false;
            } else {
                z = true;
            }
            y = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(y);
    }

    public static boolean b() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(new File(strArr[i]))) {
                return true;
            }
        }
        return false;
    }

    public static long d() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long e(Context context) {
        if (Build.VERSION.SDK_INT >= 16) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity")).getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        }
        return 0L;
    }

    public static long f(Context context) {
        long j = s;
        if (0 != j) {
            return j;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 16) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity");
            activityManager.getMemoryInfo(memoryInfo);
            s = memoryInfo.totalMem;
            t = memoryInfo.threshold;
            long maxMemory = Runtime.getRuntime().maxMemory();
            if (maxMemory == Long.MAX_VALUE) {
                u = activityManager.getMemoryClass();
            } else {
                u = (int) (maxMemory / 1048576);
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.DeviceUtil", "getTotalMemory cost:" + (System.currentTimeMillis() - currentTimeMillis) + ", total_mem:" + s + ", LowMemoryThresold:" + t + ", Memory Class:" + u);
        }
        return s;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double g() {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.common.utils.c.g():double");
    }

    public static String j(Context context) {
        String str = v;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(str)) {
            v = str;
            return str;
        }
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused2) {
        }
        if (!TextUtils.isEmpty(str)) {
            v = str;
            return str;
        }
        return com.pushsdk.a.d;
    }

    public static long k() {
        if (x == 0) {
            D();
        }
        return x;
    }

    public static int l(Context context) {
        int i = w;
        if (i != 0) {
            return i;
        }
        try {
            if (Build.VERSION.SDK_INT < 18) {
                w = -1;
                return -1;
            }
            int C = C();
            if (C <= 0) {
                w = -1;
                return -1;
            }
            int k = (int) (k() / 100000);
            if (k <= 0) {
                w = -1;
                return -1;
            }
            int f = (int) (f(context) / 1048576);
            if (f <= 0) {
                w = -1;
                return -1;
            }
            int i2 = (((C * CommandConfig.VIDEO_DUMP) + ((k * k) * 10)) + (((f / 1024) * (f / 1024)) * 100)) / 400;
            if (i2 <= 100) {
                w = i2;
            } else {
                w = i2;
            }
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.DeviceUtil", "getDeviceBenchmarkLevel coreNum:" + C + " cpuFreq:" + k + " ramSize:" + f + " score:" + w);
            return w;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.DeviceUtil", "getDeviceBenchmarkLevel error", th);
            w = -1;
            return -1;
        }
    }

    public static boolean n() {
        String str = Build.HARDWARE;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("mt");
    }

    public static boolean o() {
        String str = Build.HARDWARE;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("qcom");
    }

    public static boolean p() {
        return com.xunmeng.pinduoduo.aop_defensor.l.S("HUAWEI", Build.BRAND);
    }

    public static boolean q() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.S(BotRomOsUtil.ROM_VIVO, Build.BRAND) && Build.MODEL != null && Build.MODEL.contains("Y75")) {
            return true;
        }
        return false;
    }

    public static long h() {
        StatFs statFs = new StatFs(com.xunmeng.pinduoduo.aop_defensor.l.H(Environment.getDataDirectory()));
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    public static String i(Context context) {
        String j = j(context);
        if (TextUtils.isEmpty(j)) {
            return UUID.randomUUID().toString().replaceAll("-", com.pushsdk.a.d);
        }
        return j;
    }

    public static String m() {
        FileReader fileReader;
        long j;
        int C = C();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < C; i++) {
            BufferedReader bufferedReader = null;
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader, 1024);
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine != null) {
                            j = Long.parseLong(readLine);
                        } else {
                            j = 0;
                        }
                        sb.append("cpu");
                        sb.append(i);
                        sb.append(":");
                        sb.append(j);
                        if (i < C - 1) {
                            sb.append(", ");
                        }
                        try {
                            bufferedReader2.close();
                            fileReader.close();
                        } catch (IOException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    } catch (Throwable unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (fileReader != null) {
                            fileReader.close();
                        }
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileReader = null;
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
