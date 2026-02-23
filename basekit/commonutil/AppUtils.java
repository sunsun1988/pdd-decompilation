package com.xunmeng.pinduoduo.basekit.commonutil;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.PddActivityThread;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.util.s;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppUtils {
    private static volatile String C;
    private static LEVEL D;
    private static final FileFilter E = new FileFilter() { // from class: com.xunmeng.pinduoduo.basekit.commonutil.AppUtils.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    };
    private static long F = 0;
    private static long G = 0;
    private static int H = 0;
    private static int I = -1;
    private static long J = 0;
    private static int K = 0;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private String g = com.pushsdk.a.d;
        private String h = com.pushsdk.a.d;
        private String i = com.pushsdk.a.d;
        private String j = com.pushsdk.a.d;

        public void a(String str) {
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            this.g = str;
        }

        public void c(String str) {
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            this.h = str;
        }

        public void d(String str) {
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            this.i = str;
        }

        public void f(String str) {
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            this.j = str;
        }

        public String toString() {
            return "AppFingerPrint{packageName='" + this.g + "', vCode='" + this.h + "', vName='" + this.i + "', pubKeySha1='" + this.j + "'}";
        }

        public String b() {
            return this.h;
        }

        public String e() {
            return this.j;
        }
    }

    private static int N(String str) {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, "UTF-8"));
                    String readLine = bufferedReader.readLine();
                    bufferedReader.close();
                    if (readLine != null && readLine.matches("0-[\\d]+$")) {
                        int parseInt = Integer.parseInt(readLine.substring(2)) + 1;
                        try {
                            fileInputStream2.close();
                        } catch (IOException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        return parseInt;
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

    public static boolean a(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        List<ActivityManager.RunningAppProcessInfo> list = null;
        try {
            list = activityManager.getRunningAppProcesses();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (list != null && !list.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                if (TextUtils.equals(runningAppProcessInfo.processName, packageName) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int b(Context context) {
        if (context == null) {
            return 0;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningTaskInfo> list = null;
        if (activityManager != null) {
            list = activityManager.getRunningTasks(1);
        }
        if (list == null || list.get(0) == null) {
            return 0;
        }
        return list.get(0).numActivities;
    }

    public static boolean g(Context context, int i) {
        if (i != 5) {
            return false;
        }
        return h(context, "com.eg.android.AlipayGphone");
    }

    public static Debug.MemoryInfo t(Context context) {
        ActivityManager activityManager;
        try {
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Exception e) {
            Logger.logI("AppUtils", "getProcessMemoryInfo fail, error: " + e.toString(), "0");
        }
        if (activityManager == null) {
            return null;
        }
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{s.b()});
        if (processMemoryInfo.length > 0) {
            return processMemoryInfo[0];
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum LEVEL {
        BEST(5),
        HIGH(4),
        MIDDLE(3),
        LOW(2),
        BAD(1),
        UN_KNOW(-1);
        
        int value;

        LEVEL(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    private static String L(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return com.pushsdk.a.d;
        }
        try {
            return M("SHA1", (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr)));
        } catch (Throwable th) {
            Logger.logI("AppUtils", Log.getStackTraceString(th), "0");
            return com.pushsdk.a.d;
        }
    }

    private static int O(String str) {
        File[] listFiles = new File(str).listFiles(E);
        if (listFiles == null) {
            return 0;
        }
        return listFiles.length;
    }

    private static int P() {
        int i;
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            i = N("/sys/devices/system/cpu/possible");
            if (i == 0) {
                i = N("/sys/devices/system/cpu/present");
            }
            if (i == 0) {
                i = O("/sys/devices/system/cpu/");
            }
        } catch (Exception unused) {
            i = 0;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    private static void Q() {
        FileReader fileReader;
        BufferedReader bufferedReader;
        Exception e;
        long j;
        int v = v();
        for (int i = 0; i < v; i++) {
            BufferedReader bufferedReader2 = null;
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    bufferedReader = new BufferedReader(fileReader, 1024);
                } catch (Exception e2) {
                    bufferedReader = null;
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e3) {
                bufferedReader = null;
                e = e3;
                fileReader = null;
            } catch (Throwable th2) {
                th = th2;
                fileReader = null;
            }
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        j = Long.parseLong(readLine);
                    } else {
                        j = 0;
                    }
                    if (J < j) {
                        J = j;
                    }
                    Logger.logD("AppUtils", String.format(Locale.getDefault(), "initCpuFreq  [%d, %d Khz]", Integer.valueOf(i), Long.valueOf(j)), "0");
                    try {
                        bufferedReader.close();
                    } catch (Exception e4) {
                        Logger.w("AppUtils", "initCpuFreq error", e4);
                    }
                    try {
                        fileReader.close();
                    } catch (Exception e5) {
                        Logger.w("AppUtils", "initCpuFreq error", e5);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception e6) {
                            Logger.w("AppUtils", "initCpuFreq error", e6);
                        }
                    }
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e7) {
                            Logger.w("AppUtils", "initCpuFreq error", e7);
                        }
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                Logger.w("AppUtils", "initCpuFreq error", e);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e9) {
                        Logger.w("AppUtils", "initCpuFreq error", e9);
                    }
                }
                if (fileReader != null) {
                    fileReader.close();
                }
            }
        }
    }

    public static a f(String str) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        a aVar = new a();
        if (TextUtils.isEmpty(str)) {
            return aVar;
        }
        aVar.a(str);
        Application application = PddActivityThread.getApplication();
        String str2 = com.pushsdk.a.d;
        if (application == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IU", "0");
            return aVar;
        }
        PackageManager packageManager = application.getPackageManager();
        if (packageManager == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IV", "0");
            return aVar;
        }
        try {
            packageInfo = packageManager.getPackageInfo(str, 134234176);
        } catch (Throwable th) {
            Logger.logI("AppUtils", Log.getStackTraceString(th), "0");
        }
        if (packageInfo == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072J5", "0");
            return aVar;
        }
        aVar.d(packageInfo.versionName);
        aVar.c(String.valueOf(packageInfo.versionCode));
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo != null) {
                signatureArr = signingInfo.getApkContentsSigners();
            } else {
                signatureArr = null;
            }
        } else {
            signatureArr = packageInfo.signatures;
        }
        if (signatureArr != null && signatureArr.length > 0) {
            str2 = L(signatureArr[0].toByteArray());
        }
        if (str2 != null) {
            aVar.f(str2);
        }
        return aVar;
    }

    public static synchronized boolean h(Context context, String str) {
        boolean z;
        synchronized (AppUtils.class) {
            z = false;
            if (context != null) {
                try {
                    context.getPackageManager().getPackageInfo(str, TDnsSourceType.kDSourceProxy);
                    z = true;
                } catch (Exception e) {
                    Logger.logE("AppUtils", Log.getStackTraceString(e), "0");
                }
            }
        }
        return z;
    }

    public static boolean j(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            if (((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() != 0) {
                return false;
            }
            return true;
        } catch (ClassNotFoundException e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        } catch (IllegalAccessException e2) {
            ThrowableExtension.printStackTrace(e2);
            return false;
        } catch (NoSuchFieldException e3) {
            ThrowableExtension.printStackTrace(e3);
            return false;
        } catch (NoSuchMethodException e4) {
            ThrowableExtension.printStackTrace(e4);
            return false;
        } catch (InvocationTargetException e5) {
            ThrowableExtension.printStackTrace(e5);
            return false;
        } catch (Exception e6) {
            ThrowableExtension.printStackTrace(e6);
            return false;
        }
    }

    public static String k(Context context) {
        String str = C;
        if (TextUtils.isEmpty(str)) {
            try {
                str = MD5Utils.digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
                C = str;
                return str;
            } catch (Exception unused) {
                return str;
            }
        }
        return str;
    }

    public static int n() {
        File[] fileArr;
        try {
            fileArr = new File("/proc/self/fd").listFiles();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            fileArr = null;
        }
        if (fileArr == null) {
            return 0;
        }
        return fileArr.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long o(android.content.Context r10) {
        /*
            java.lang.String r0 = "0"
            java.lang.String r1 = "get available memory error "
            java.lang.String r2 = "AppUtils"
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 16
            if (r3 < r4) goto L1f
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo
            r0.<init>()
            java.lang.String r1 = "activity"
            java.lang.Object r10 = r10.getSystemService(r1)
            android.app.ActivityManager r10 = (android.app.ActivityManager) r10
            r10.getMemoryInfo(r0)
            long r0 = r0.availMem
            return r0
        L1f:
            r3 = 0
            r10 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            java.lang.String r8 = "/proc/meminfo"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            java.lang.String r8 = "UTF-8"
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L80
            java.lang.String r10 = r5.readLine()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
        L39:
            if (r10 == 0) goto L5e
            java.lang.String r6 = "\\s+"
            java.lang.String[] r10 = r10.split(r6)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            java.lang.String r6 = "MemFree:"
            r7 = 0
            r7 = r10[r7]     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            if (r6 == 0) goto L59
            r6 = 1
            r10 = r10[r6]     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            long r3 = (long) r10     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            r6 = 1024(0x400, double:5.06E-321)
            long r3 = r3 * r6
            goto L5e
        L59:
            java.lang.String r10 = r5.readLine()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> La8
            goto L39
        L5e:
            r5.close()     // Catch: java.lang.Exception -> L62
            goto La7
        L62:
            r10 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L68:
            r5.append(r1)
            java.lang.String r10 = r10.toString()
            r5.append(r10)
            java.lang.String r10 = r5.toString()
            com.xunmeng.core.log.Logger.logE(r2, r10, r0)
            goto La7
        L7a:
            r10 = move-exception
            goto L84
        L7c:
            r3 = move-exception
            r5 = r10
            r10 = r3
            goto La9
        L80:
            r5 = move-exception
            r9 = r5
            r5 = r10
            r10 = r9
        L84:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r6.<init>()     // Catch: java.lang.Throwable -> La8
            r6.append(r1)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> La8
            r6.append(r10)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r6.toString()     // Catch: java.lang.Throwable -> La8
            com.xunmeng.core.log.Logger.logE(r2, r10, r0)     // Catch: java.lang.Throwable -> La8
            if (r5 == 0) goto La7
            r5.close()     // Catch: java.lang.Exception -> La0
            goto La7
        La0:
            r10 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L68
        La7:
            return r3
        La8:
            r10 = move-exception
        La9:
            if (r5 == 0) goto Lc6
            r5.close()     // Catch: java.lang.Exception -> Laf
            goto Lc6
        Laf:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = r3.toString()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            com.xunmeng.core.log.Logger.logE(r2, r1, r0)
        Lc6:
            goto Lc8
        Lc7:
            throw r10
        Lc8:
            goto Lc7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.commonutil.AppUtils.o(android.content.Context):long");
    }

    public static long p(Context context) {
        long j = F;
        if (0 != j) {
            return j * 1024;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 16) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        activityManager.getMemoryInfo(memoryInfo);
        F = memoryInfo.totalMem;
        G = memoryInfo.threshold;
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory == Long.MAX_VALUE) {
            H = activityManager.getMemoryClass();
        } else {
            H = (int) (maxMemory / 1048576);
        }
        Logger.logI("AppUtils", "getTotalMemory cost:" + (System.currentTimeMillis() - currentTimeMillis) + ", total_mem:" + F + ", LowMemoryThresold:" + G + ", Memory Class:" + H, "0");
        return F * 1024;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(5:4|5|6|7|8)|9|10|12|13|14|15|16|17|(1:19)(1:23)|20|21) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:2|3|(5:4|5|6|7|8)|9|10|12|13|14|15|16|17|(1:19)(1:23)|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f2, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f3, code lost:
        com.xunmeng.core.log.Logger.logI("AppUtils", "close app reader " + r0.toString(), "0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x010b, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x010c, code lost:
        r1 = r0;
        r9 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0110, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0111, code lost:
        r9 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0116, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0117, code lost:
        com.xunmeng.core.log.Logger.logI("AppUtils", "RandomAccessFile(App Stat) reader fail, error: " + r0.toString(), "0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012f, code lost:
        if (r9 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0131, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0135, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0136, code lost:
        com.xunmeng.core.log.Logger.logI("AppUtils", "close app reader " + r0.toString(), "0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014d, code lost:
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0184, code lost:
        if (r9 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0186, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x018a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x018b, code lost:
        com.xunmeng.core.log.Logger.logI("AppUtils", "close app reader " + r0.toString(), "0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01a2, code lost:
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.RandomAccessFile] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double q() {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.commonutil.AppUtils.q():double");
    }

    public static LEVEL r(Context context) {
        LEVEL level = D;
        if (level != null) {
            return level;
        }
        System.currentTimeMillis();
        long p = p(context);
        int P = P();
        if (p >= 4294967296L) {
            D = LEVEL.BEST;
        } else if (p >= 3221225472L) {
            D = LEVEL.HIGH;
        } else if (p >= 2147483648L) {
            if (P >= 4) {
                D = LEVEL.HIGH;
            } else if (P >= 2) {
                D = LEVEL.MIDDLE;
            } else if (P > 0) {
                D = LEVEL.LOW;
            }
        } else if (p >= 1073741824) {
            if (P >= 4) {
                D = LEVEL.MIDDLE;
            } else if (P >= 2) {
                D = LEVEL.LOW;
            } else if (P > 0) {
                D = LEVEL.LOW;
            }
        } else if (0 <= p && p < 1073741824) {
            D = LEVEL.BAD;
        } else {
            D = LEVEL.UN_KNOW;
        }
        return D;
    }

    public static int u(Context context) {
        int i = K;
        if (i != 0) {
            return i;
        }
        try {
            if (Build.VERSION.SDK_INT < 18) {
                K = -1;
                return -1;
            }
            int v = v();
            if (v <= 0) {
                K = -1;
                return -1;
            }
            int w = (int) (w() / 100000);
            if (w <= 0) {
                K = -1;
                return -1;
            }
            int p = (int) (p(context) / 1073741824);
            if (p <= 0) {
                K = -1;
                return -1;
            }
            int i2 = 100;
            int i3 = (((v * CommandConfig.VIDEO_DUMP) + ((w * w) * 10)) + (((p / 1024) * (p / 1024)) * 100)) / 400;
            if (i3 <= 100) {
                i2 = i3;
            }
            Logger.logD("AppUtils", "getDeviceBenchmarkLevel coreNum:" + v + " cpuFreq:" + w + " ramSize:" + p + " score:" + i2, "0");
            K = i2;
            return i2;
        } catch (Throwable th) {
            Logger.w("AppUtils", "getDeviceBenchmarkLevel error", th);
            K = -1;
            return -1;
        }
    }

    public static int v() {
        if (I == -1 && Build.VERSION.SDK_INT >= 17) {
            I = Runtime.getRuntime().availableProcessors();
        }
        return I;
    }

    public static long w() {
        if (J == 0) {
            Q();
        }
        return J;
    }

    public static void x() {
        Application application = PddActivityThread.getApplication();
        if (Build.VERSION.SDK_INT >= 21 && application != null) {
            ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
            if (activityManager == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jq", "0");
                return;
            }
            List<ActivityManager.AppTask> list = null;
            try {
                list = activityManager.getAppTasks();
            } catch (Throwable th) {
                Logger.e("AppUtils", th);
            }
            if (list != null && list.size() != 0) {
                for (ActivityManager.AppTask appTask : list) {
                    try {
                        appTask.finishAndRemoveTask();
                    } catch (Throwable th2) {
                        Logger.e("AppUtils", th2);
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072JY", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jz", "0");
        }
    }

    public static void y(int i) {
        ActivityManager activityManager;
        ComponentName componentName;
        Application application = PddActivityThread.getApplication();
        if (application == null || (activityManager = (ActivityManager) application.getSystemService("activity")) == null) {
            return;
        }
        List<ActivityManager.RunningServiceInfo> list = null;
        try {
            list = activityManager.getRunningServices(Integer.MAX_VALUE);
        } catch (Throwable th) {
            Logger.e("AppUtils", th);
        }
        if (list != null && list.size() != 0) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : list) {
                if (runningServiceInfo != null && runningServiceInfo.pid == i && (componentName = runningServiceInfo.service) != null) {
                    Intent intent = new Intent();
                    intent.setPackage(application.getPackageName());
                    intent.setComponent(componentName);
                    try {
                        Logger.logI("AppUtils", "stop service " + componentName.getClassName(), "0");
                        application.stopService(intent);
                    } catch (Throwable th2) {
                        Logger.e("AppUtils", th2);
                    }
                }
            }
        }
    }

    public static boolean A() {
        try {
            AudioManager audioManager = (AudioManager) PddActivityThread.getApplication().getSystemService("audio");
            if (audioManager != null) {
                return audioManager.isMusicActive();
            }
            return false;
        } catch (Throwable th) {
            Logger.e("AppUtils", th);
            return false;
        }
    }

    private static String M(String str, Certificate certificate) {
        try {
            return StringUtil.toHexString(MessageDigest.getInstance(str).digest(certificate.getEncoded()), ":");
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return com.pushsdk.a.d;
        }
    }

    @Deprecated
    public static String c() {
        return PddActivityThread.currentProcessName();
    }

    public static String d(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        if (!TextUtils.isEmpty(c())) {
            return c();
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            list = activityManager.getRunningAppProcesses();
        } else {
            list = null;
        }
        if (list != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }

    public static String e(String str) {
        a f = f(str);
        if (f != null) {
            return f.toString();
        }
        return com.pushsdk.a.d;
    }

    public static boolean i(Context context) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            Logger.logE("AppUtils", Log.getStackTraceString(e), "0");
        }
        if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 262144) == 0) {
            return false;
        }
        return true;
    }

    public static boolean l(Context context) {
        return "6E26E5A980E0BA33FE2E4EF23607DC54".equals(k(context));
    }

    public static long m() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    public static int z() {
        Configuration configuration;
        Resources resources = PddActivityThread.getApplication().getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            return configuration.orientation;
        }
        return 0;
    }

    public static boolean B() {
        return false;
    }
}
