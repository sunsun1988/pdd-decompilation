package com.xunmeng.pinduoduo.basekit.c;

import android.content.Context;
import android.os.Build;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private Boolean c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final c f8725a = new c();
    }

    private boolean d(Context context) {
        int i;
        if (context == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IR", "0");
            return false;
        }
        int i2 = f().f8724a;
        if (i2 != 0) {
            if (i2 == 1) {
                return true;
            }
            i = 0;
        } else {
            i = 1;
        }
        int i3 = g().f8724a;
        if (i3 != 0) {
            if (i3 == 1) {
                return true;
            }
        } else {
            i++;
        }
        int i4 = h().f8724a;
        if (i4 != 0) {
            if (i4 == 1) {
                return true;
            }
        } else {
            i++;
        }
        int i5 = i().f8724a;
        if (i5 != 0) {
            if (i5 == 1) {
                return true;
            }
        } else {
            i++;
        }
        int i6 = j().f8724a;
        if (i6 != 0) {
            if (i6 == 1) {
                return true;
            }
        } else {
            i++;
        }
        int i7 = k().f8724a;
        if (i7 != 0) {
            if (i7 == 1) {
                return true;
            }
        } else {
            i++;
        }
        int i8 = l().f8724a;
        if (i8 != 0) {
            if (i8 == 1) {
                return true;
            }
        } else {
            i += 2;
        }
        if (!n(context)) {
            i++;
        }
        if (!m(context)) {
            i++;
        }
        if (!o(context)) {
            i++;
        }
        if (p().f8724a == 0) {
            i++;
        }
        return i > 3;
    }

    public synchronized boolean b(Context context) {
        if (this.c == null) {
            this.c = Boolean.valueOf(d(context));
        }
        return p.g(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f8724a;
        public String b;

        public a(int i, String str) {
            this.f8724a = i;
            this.b = str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r2, "ttvm") != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.xunmeng.pinduoduo.basekit.c.c.a f() {
        /*
            r7 = this;
            java.lang.String r0 = "ro.hardware"
            java.lang.String r0 = r7.e(r0)
            r1 = 0
            if (r0 != 0) goto L10
            com.xunmeng.pinduoduo.basekit.c.c$a r0 = new com.xunmeng.pinduoduo.basekit.c.c$a
            r2 = 0
            r0.<init>(r1, r2)
            return r0
        L10:
            java.lang.String r2 = r0.toLowerCase()
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r2)
            r5 = 2
            r6 = 1
            switch(r4) {
                case -1367724016: goto L5a;
                case -822798509: goto L50;
                case 109271: goto L46;
                case 3570999: goto L3d;
                case 3613077: goto L33;
                case 100361430: goto L29;
                case 937844646: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L64
        L1f:
            java.lang.String r1 = "android_x86"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 6
            goto L65
        L29:
            java.lang.String r1 = "intel"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 3
            goto L65
        L33:
            java.lang.String r1 = "vbox"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 4
            goto L65
        L3d:
            java.lang.String r4 = "ttvm"
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r4)
            if (r2 == 0) goto L64
            goto L65
        L46:
            java.lang.String r1 = "nox"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 1
            goto L65
        L50:
            java.lang.String r1 = "vbox86"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 5
            goto L65
        L5a:
            java.lang.String r1 = "cancro"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r1)
            if (r1 == 0) goto L64
            r1 = 2
            goto L65
        L64:
            r1 = -1
        L65:
            switch(r1) {
                case 0: goto L69;
                case 1: goto L69;
                case 2: goto L69;
                case 3: goto L69;
                case 4: goto L69;
                case 5: goto L69;
                case 6: goto L69;
                default: goto L68;
            }
        L68:
            goto L6a
        L69:
            r5 = 1
        L6a:
            com.xunmeng.pinduoduo.basekit.c.c$a r1 = new com.xunmeng.pinduoduo.basekit.c.c$a
            r1.<init>(r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.c.c.f():com.xunmeng.pinduoduo.basekit.c.c$a");
    }

    private a g() {
        String e = e("ro.build.flavor");
        if (e == null) {
            return new a(0, null);
        }
        String lowerCase = e.toLowerCase();
        int i = 1;
        if (!lowerCase.contains("vbox") && !lowerCase.contains("sdk_gphone")) {
            i = 2;
        }
        return new a(i, e);
    }

    private a h() {
        String e = e("ro.product.model");
        if (e == null) {
            return new a(0, null);
        }
        String lowerCase = e.toLowerCase();
        int i = 1;
        if (!lowerCase.contains("google_sdk") && !lowerCase.contains("emulator") && !lowerCase.contains("android sdk built for x86")) {
            i = 2;
        }
        return new a(i, e);
    }

    private a i() {
        String e = e("ro.product.manufacturer");
        if (e == null) {
            return new a(0, null);
        }
        String lowerCase = e.toLowerCase();
        int i = 1;
        if (!lowerCase.contains("genymotion") && !lowerCase.contains("netease")) {
            i = 2;
        }
        return new a(i, e);
    }

    private a j() {
        String e = e("ro.product.board");
        if (e == null) {
            return new a(0, null);
        }
        String lowerCase = e.toLowerCase();
        int i = 1;
        if (!lowerCase.contains("android") && !lowerCase.contains("goldfish")) {
            i = 2;
        }
        return new a(i, e);
    }

    private a k() {
        int i;
        String e = e("ro.board.platform");
        if (e == null) {
            return new a(0, null);
        }
        if (e.toLowerCase().contains("android")) {
            i = 1;
        } else {
            i = 2;
        }
        return new a(i, e);
    }

    private a l() {
        int i;
        String e = e("gsm.version.baseband");
        if (e == null) {
            return new a(0, null);
        }
        if (e.contains("1.0.0.0")) {
            i = 1;
        } else {
            i = 2;
        }
        return new a(i, e);
    }

    private boolean m(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
        }
        return true;
    }

    private String q(String str) {
        BufferedReader bufferedReader;
        InputStream inputStream;
        StringBuilder sb = new StringBuilder();
        InputStream inputStream2 = null;
        try {
            Process a2 = com.xunmeng.pinduoduo.sensitive_api.d.a.a(str, "EmulatorCheckHelper");
            inputStream = a2.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(a2.getInputStream()));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                        sb.append("\n");
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        r(inputStream2);
                        r(bufferedReader);
                        Logger.e("EmulatorCheckHelper#exec_cmd", th);
                        inputStream = inputStream2;
                        r(inputStream);
                        r(bufferedReader);
                        return sb.toString();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        r(inputStream);
        r(bufferedReader);
        return sb.toString();
    }

    private String e(String str) {
        String str2 = PddSystemProperties.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    private boolean n(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    private boolean o(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }

    private a p() {
        String str;
        if (com.xunmeng.pinduoduo.basekit.common.a.a()) {
            str = com.xunmeng.pinduoduo.secure_interface.d.a().y(20);
        } else {
            str = "cat /proc/self/cgroup";
        }
        return new a(2, q(str));
    }

    private c() {
    }

    public static c a() {
        return b.f8725a;
    }

    private static void r(Closeable closeable) {
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }
}
