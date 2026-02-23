package com.xunmeng.pinduoduo.safemode;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.apm.process_record.ProcessRecord;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o implements a {
    private static Boolean R;
    public static final o e = new o();
    private final long J;
    private k L;
    private s P;
    private boolean K = false;
    private Context M = NewBaseApplication.f19664a;
    private String N = com.pushsdk.a.d;
    private String O = com.pushsdk.a.d;
    private int Q = 0;
    private boolean S = false;

    private boolean Y(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(str);
        int a3 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.aimi.android.common.build.a.n);
        if (a2 <= 0 || a3 <= 0) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074K5\u0005\u0007%s\u0005\u0007%s", "0", str, com.aimi.android.common.build.a.n);
        return a2 < a3;
    }

    private void Z() {
        this.Q = 0;
    }

    public int l(boolean z) {
        boolean z2;
        if (z && j(this.M)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kg", "0");
            return -1;
        }
        int m = m();
        boolean o = o();
        boolean n = n();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kh\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(m), Boolean.valueOf(o), Boolean.valueOf(n));
        if (m == 0) {
            return 0;
        }
        if (!z) {
            return m > 1 ? -1 : -2;
        } else if (!o) {
            return m > 1 ? -1 : -2;
        } else if (!n || m <= 1) {
            return -2;
        } else {
            File c = u.c(this.M);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(c) && c.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KG\u0005\u0007%s", "0", Boolean.valueOf(z2));
            if (m > 2 && com.aimi.android.common.build.a.l) {
                return 3;
            }
            if (m <= 2 && !z2) {
                return 1;
            }
            return 2;
        }
    }

    public synchronized void p() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074KP", "0");
        ac.b(new Runnable(this) { // from class: com.xunmeng.pinduoduo.safemode.r

            /* renamed from: a  reason: collision with root package name */
            private final o f20097a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20097a.G();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20097a = this;
            }
        }, this.J, TimeUnit.MILLISECONDS);
    }

    public void q() {
        this.Q = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String x(java.io.File r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto La
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.G(r6)
            if (r1 != 0) goto La
            return r0
        La:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 1024(0x400, float:1.435E-42)
            r1.<init>(r2)
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
        L20:
            java.lang.String r0 = r6.readLine()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            if (r0 == 0) goto L2a
            r1.append(r0)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L4b
            goto L20
        L2a:
            r6.close()     // Catch: java.io.IOException -> L42
            goto L46
        L2e:
            r0 = move-exception
            goto L39
        L30:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L4c
        L35:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L39:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)     // Catch: java.lang.Throwable -> L4b
            if (r6 == 0) goto L46
            r6.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r6 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)
        L46:
            java.lang.String r6 = r1.toString()
            return r6
        L4b:
            r0 = move-exception
        L4c:
            if (r6 == 0) goto L56
            r6.close()     // Catch: java.io.IOException -> L52
            goto L56
        L52:
            r6 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)
        L56:
            goto L58
        L57:
            throw r0
        L58:
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.safemode.o.x(java.io.File):java.lang.String");
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.safemode.o$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20094a;

        static {
            int[] iArr = new int[ProcessRecord.ProcessExceptionType.values().length];
            f20094a = iArr;
            try {
                iArr[ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_NATIVE_CRASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20094a[ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_JVM_CRASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void T(boolean z) {
        if (this.K) {
            return;
        }
        this.K = true;
        W(z);
    }

    private boolean V(boolean z, Application application) {
        if (z && j(application)) {
            this.Q = 2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jw", "0");
            return true;
        }
        return false;
    }

    private void W(boolean z) {
        ProcessRecord.ProcessExceptionInfo processExceptionInfo;
        final String str;
        String str2;
        String str3;
        final String str4;
        if (com.aimi.android.common.build.a.f883a) {
            Z();
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("android.app.Instrumentation", PddActivityThread.getInstrumentationName())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074JF", "0");
            Z();
        } else {
            ProcessRecord b = com.xunmeng.pinduoduo.apm.process_record.b.a().b();
            if (b != null) {
                processExceptionInfo = b.f();
            } else {
                processExceptionInfo = null;
            }
            if (b != null && processExceptionInfo != null) {
                long b2 = b.b();
                final long happenTimeMillis = processExceptionInfo.getHappenTimeMillis();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074JG\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(b2), Long.valueOf(happenTimeMillis));
                if (happenTimeMillis > b2 && happenTimeMillis - b2 < this.J) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074JH\u0005\u0007%s", "0", processExceptionInfo);
                    final String d = b.d();
                    if (Y(d)) {
                        Z();
                        return;
                    }
                    k w = w();
                    Logger.logI("PDD.SafeModeManager", "recordLastCrashInfo.safe mode last data:" + w, "0");
                    final ProcessRecord.ProcessExceptionType exceptionType = processExceptionInfo.getExceptionType();
                    Map<String, String> otherInfo = processExceptionInfo.getOtherInfo();
                    if (otherInfo != null) {
                        str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(otherInfo, "KEY_EXCEPTION_NAME");
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    if (otherInfo != null) {
                        str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(otherInfo, "KEY_STACK");
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    if (otherInfo != null) {
                        str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(otherInfo, "KEY_IS_APP_START_BY_USER");
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    if (otherInfo != null) {
                        str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(otherInfo, "KEY_IS_FOREGROUND");
                    } else {
                        str4 = com.pushsdk.a.d;
                    }
                    if (!ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_NATIVE_CRASH.equals(exceptionType) && !ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_ANR.equals(exceptionType) && !j(this.M) && w.a(str, str2)) {
                        Z();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074K4", "0");
                        return;
                    }
                    w.b(w.a() + 1);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.S("true", str3)) {
                        w.d(true);
                    }
                    ad(w);
                    this.Q = l(z);
                    if (i()) {
                        X(exceptionType, str, str2, happenTimeMillis, d, str4);
                        return;
                    } else if (!g()) {
                        final String str5 = str2;
                        ac.a(new Runnable(exceptionType, str, str5, happenTimeMillis, d, str4) { // from class: com.xunmeng.pinduoduo.safemode.p

                            /* renamed from: a  reason: collision with root package name */
                            private final ProcessRecord.ProcessExceptionType f20095a;
                            private final String b;
                            private final String c;
                            private final long d;
                            private final String e;
                            private final String f;

                            @Override // java.lang.Runnable
                            public void run() {
                                ab.l(this.f20095a, this.b, this.c, this.d, this.e, this.f);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f20095a = exceptionType;
                                this.b = str;
                                this.c = str5;
                                this.d = happenTimeMillis;
                                this.e = d;
                                this.f = str4;
                            }
                        });
                        return;
                    } else {
                        return;
                    }
                }
                Z();
                return;
            }
            Z();
        }
    }

    private void X(final ProcessRecord.ProcessExceptionType processExceptionType, final String str, final String str2, final long j, final String str3, final String str4) {
        ac.a(new Runnable(this, processExceptionType, str, str2, j, str3, str4) { // from class: com.xunmeng.pinduoduo.safemode.q

            /* renamed from: a  reason: collision with root package name */
            private final o f20096a;
            private final ProcessRecord.ProcessExceptionType b;
            private final String c;
            private final String d;
            private final long e;
            private final String f;
            private final String g;

            @Override // java.lang.Runnable
            public void run() {
                this.f20096a.H(this.b, this.c, this.d, this.e, this.f, this.g);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20096a = this;
                this.b = processExceptionType;
                this.c = str;
                this.d = str2;
                this.e = j;
                this.f = str3;
                this.g = str4;
            }
        });
    }

    private HashMap<String, String> ab() {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            String x = x(new File(ad.e(this.M), "mmkv_pdd_safe_config"));
            if (!TextUtils.isEmpty(x)) {
                hashMap = (HashMap) JSONFormatUtils.c(x, new TypeToken<HashMap<String, String>>() { // from class: com.xunmeng.pinduoduo.safemode.SafeModeManager$1
                });
            }
        } catch (Exception e2) {
            Logger.i("PDD.SafeModeManager", e2);
        }
        if (hashMap == null) {
            return new HashMap<>();
        }
        return hashMap;
    }

    private void ad(k kVar) {
        this.L = kVar;
        if (kVar.a() == 0) {
            return;
        }
        try {
            File file = new File(ad.e(this.M), "crash_data");
            if (!file.exists()) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.safemode.SafeModeManager#a");
            }
            File[] listFiles = file.listFiles();
            File file2 = null;
            if (listFiles != null) {
                int length = listFiles.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        File file3 = listFiles[i];
                        if (file3 != null && k.f(this.N, file3.getName(), this.O)) {
                            file2 = file3;
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
            }
            if (file2 != null) {
                file2.delete();
            }
            String e2 = kVar.e(this.N, this.O);
            Logger.logD("PDD.SafeModeManager", "updateData.file:" + e2, "0");
            File file4 = new File(file, e2);
            if (!file4.exists()) {
                file4.createNewFile();
            }
        } catch (Exception e3) {
            Logger.e("PDD.SafeModeManager", e3);
        }
    }

    private void ae(Context context) {
        File[] listFiles;
        File file = new File(ad.e(context), "crash_data");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && (listFiles = file.listFiles()) != null) {
            int length = listFiles.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    File file2 = listFiles[i];
                    if (file2 != null && k.f(this.N, file2.getName(), this.O)) {
                        file2.delete();
                        Logger.logD("PDD.SafeModeManager", "clearData.file:" + file2.getName(), "0");
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        if (TextUtils.equals(this.N, this.O)) {
            ad.a();
        }
    }

    public static boolean j(Context context) {
        Boolean bool = R;
        if (bool != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
        }
        if (Build.VERSION.SDK_INT < 21) {
            String i = ad.i(context);
            Logger.logI("PDD.SafeModeManager", "isIllegalInstall64ArchApk.apkArch:" + i, "0");
            R = Boolean.valueOf(TextUtils.equals(i, "ARM64"));
        } else {
            R = false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(R);
    }

    public void A(Context context, int i, t tVar) {
        s sVar = this.P;
        if (sVar != null) {
            sVar.b(context, i, tVar);
        }
    }

    public void B(Context context, boolean z) {
        s sVar = this.P;
        if (sVar != null) {
            sVar.c(context, z);
        }
    }

    public String C() {
        s sVar = this.P;
        if (sVar != null) {
            return sVar.e();
        }
        return com.pushsdk.a.d;
    }

    public String D() {
        s sVar = this.P;
        if (sVar != null) {
            return sVar.f();
        }
        return com.pushsdk.a.d;
    }

    public void f(Application application, String str, s sVar, aa aaVar) {
        this.N = str;
        this.O = application.getPackageName();
        this.P = sVar;
        this.M = application;
        if (com.aimi.android.common.build.b.m()) {
            return;
        }
        boolean equals = TextUtils.equals(str, this.O);
        if (U(equals, application)) {
            return;
        }
        T(equals);
        int k = k();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074J9\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(k), str);
        if (k == 0) {
            p();
        }
        aaVar.c(k);
    }

    public boolean i() {
        String str;
        s sVar = this.P;
        if (sVar != null) {
            str = sVar.g();
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.equals(str, com.aimi.android.common.build.b.s())) {
            return false;
        }
        if (k() != 1 && k() != 2 && k() != 3) {
            return false;
        }
        return true;
    }

    public void r(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lb", "0");
        q();
        ae(context);
    }

    public Intent s(Context context, int i, boolean z) {
        Intent intent = new Intent(context, SafeModeActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("pdd_safe_mode_", i);
        intent.putExtra("automatic_update", z);
        s sVar = this.P;
        if (sVar != null) {
            intent.putExtra("app_name", sVar.d(context));
        }
        return intent;
    }

    public boolean t(Context context) {
        if (i()) {
            try {
                com.xunmeng.pinduoduo.sa.aop.b.a(context, s(context, k(), false), "com.xunmeng.pinduoduo.safemode.SafeModeManager#onSplashOnCreate");
                Logger.logI("PDD.SafeModeManager", "go to safe mode:" + w(), "0");
                return true;
            } catch (Exception e2) {
                Logger.e("PDD.SafeModeManager", e2);
            }
        }
        return false;
    }

    public k w() {
        File[] listFiles;
        k kVar = this.L;
        if (kVar != null) {
            return kVar;
        }
        this.L = new k();
        File file = new File(ad.e(this.M), "crash_data");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
            int length = listFiles.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    File file2 = listFiles[i];
                    if (file2 != null && k.f(this.N, file2.getName(), this.O)) {
                        this.L.g(file2.getName());
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        return this.L;
    }

    public void y() {
        s sVar = this.P;
        if (sVar != null) {
            sVar.h();
        }
    }

    public void z(Context context, int i, long j, File file, String str) {
        s sVar = this.P;
        if (sVar != null) {
            sVar.a(context, i, j, file, str);
        }
    }

    private o() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.J = 12000L;
        } else {
            this.J = 15000L;
        }
    }

    private boolean U(boolean z, Application application) {
        return V(z, application);
    }

    private String aa(String str) {
        HashMap<String, String> ab = ab();
        if (ab.size() > 0 && ab.containsKey(str)) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.L(ab, str);
        }
        return com.pushsdk.a.d;
    }

    private void ac(String str, String str2) {
        FileOutputStream fileOutputStream;
        Throwable th;
        Exception e2;
        HashMap<String, String> ab = ab();
        com.xunmeng.pinduoduo.aop_defensor.l.K(ab, str, str2);
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(ad.e(this.M), "mmkv_pdd_safe_config"));
            } catch (Exception e3) {
                fileOutputStream = null;
                e2 = e3;
            } catch (Throwable th2) {
                fileOutputStream = null;
                th = th2;
                com.aimi.android.common.util.g.d(fileOutputStream);
                throw th;
            }
            try {
                try {
                    fileOutputStream.write(JSONFormatUtils.toJson(ab).getBytes());
                    fileOutputStream.flush();
                } catch (Throwable th3) {
                    th = th3;
                    com.aimi.android.common.util.g.d(fileOutputStream);
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                ThrowableExtension.printStackTrace(e2);
                com.aimi.android.common.util.g.d(fileOutputStream);
            }
            com.aimi.android.common.util.g.d(fileOutputStream);
        } catch (Exception e5) {
            Logger.i("PDD.SafeModeManager", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G() {
        int i;
        if (!g() || (com.aimi.android.common.build.b.i() && ad.d())) {
            if (ad.d()) {
                i = ad.c();
            } else {
                i = this.Q;
            }
            ab.n(i);
        }
        r(this.M);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(ProcessRecord.ProcessExceptionType processExceptionType, String str, String str2, long j, String str3, String str4) {
        ab.k(processExceptionType, str, str2);
        try {
            SafeModeExceptionInfo safeModeExceptionInfo = new SafeModeExceptionInfo();
            safeModeExceptionInfo.setExceptionName(str);
            safeModeExceptionInfo.setStack(str2);
            safeModeExceptionInfo.setExceptionHappenTime(j);
            safeModeExceptionInfo.setAppDetailVersionCode(str3);
            safeModeExceptionInfo.setAppForeground("true".equalsIgnoreCase(str4));
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f20094a, processExceptionType.ordinal());
            int i = 2;
            if (b != 1) {
                if (b == 2) {
                    i = 1;
                }
            } else {
                i = 0;
            }
            safeModeExceptionInfo.setExceptionType(i);
            v("safe_mode_exception_info", JSONFormatUtils.toJson(safeModeExceptionInfo));
        } catch (Throwable th) {
            Logger.e("PDD.SafeModeManager", "[safeMode] save exception info error!", th);
        }
    }

    public boolean g() {
        if (k() == 0) {
            return true;
        }
        return false;
    }

    public void h(int i) {
        if (com.aimi.android.common.build.b.m()) {
            this.Q = i;
        }
    }

    public int m() {
        return w().a();
    }

    public boolean n() {
        return w().c();
    }

    public boolean o() {
        return com.aimi.android.common.build.b.v();
    }

    public String u(String str) {
        return aa(str);
    }

    public void v(String str, String str2) {
        ac(str, str2);
    }

    public boolean E() {
        return this.S;
    }

    public int k() {
        return this.Q;
    }

    public void F(boolean z) {
        this.S = z;
    }
}
