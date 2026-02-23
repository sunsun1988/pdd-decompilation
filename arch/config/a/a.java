package com.xunmeng.pinduoduo.arch.config.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.e.d;
import com.xunmeng.pinduoduo.arch.config.internal.b.e_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.g_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.j_0;
import com.xunmeng.pinduoduo.arch.config.j;
import java.util.HashMap;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a f;
    private final Object i = new Object();
    private volatile d j = null;
    private final h_0 g = com.xunmeng.pinduoduo.arch.config.internal.d.f8202a;
    private final j h = com.xunmeng.pinduoduo.arch.config.internal.d.b();

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    public void b(Set<String> set) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mI", "0");
        this.g.c(new e_0(set));
    }

    public void c(String str) {
        this.g.c(new j_0(str, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020 A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x0012, B:15:0x0020, B:17:0x002f, B:19:0x0036, B:21:0x003d, B:23:0x0046, B:25:0x0053, B:27:0x005a, B:28:0x0066), top: B:33:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.xunmeng.pinduoduo.arch.config.e.d r8, com.xunmeng.pinduoduo.arch.config.e.d r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.i
            monitor-enter(r0)
            com.xunmeng.pinduoduo.arch.config.e.d r1 = r7.j     // Catch: java.lang.Throwable -> L68
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            com.xunmeng.pinduoduo.arch.config.e.d r1 = r7.j     // Catch: java.lang.Throwable -> L68
            boolean r1 = r1.b()     // Catch: java.lang.Throwable -> L68
            if (r1 != 0) goto L12
            goto L1d
        L12:
            com.xunmeng.pinduoduo.arch.config.e.d r1 = r7.j     // Catch: java.lang.Throwable -> L68
            boolean r1 = r8.h(r1)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            goto L1e
        L1d:
            r1 = 1
        L1e:
            if (r1 == 0) goto L66
            java.lang.String r1 = "PinRC.Dispatcher"
            java.lang.String r4 = "dispatchCvvChangeEvent. newCv: %s, localCv: %s, lastCv: %s"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L68
            java.lang.String r6 = r8.g()     // Catch: java.lang.Throwable -> L68
            r5[r2] = r6     // Catch: java.lang.Throwable -> L68
            if (r9 == 0) goto L34
            java.lang.String r2 = r9.g()     // Catch: java.lang.Throwable -> L68
            goto L36
        L34:
            java.lang.String r2 = "0"
        L36:
            r5[r3] = r2     // Catch: java.lang.Throwable -> L68
            r2 = 2
            com.xunmeng.pinduoduo.arch.config.e.d r3 = r7.j     // Catch: java.lang.Throwable -> L68
            if (r3 == 0) goto L44
            com.xunmeng.pinduoduo.arch.config.e.d r3 = r7.j     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = r3.g()     // Catch: java.lang.Throwable -> L68
            goto L46
        L44:
            java.lang.String r3 = "0"
        L46:
            r5[r2] = r3     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logI(r1, r4, r2, r5)     // Catch: java.lang.Throwable -> L68
            com.xunmeng.pinduoduo.arch.config.internal.b.h_0 r1 = r7.g     // Catch: java.lang.Throwable -> L68
            com.xunmeng.pinduoduo.arch.config.internal.b.f_0 r2 = new com.xunmeng.pinduoduo.arch.config.internal.b.f_0     // Catch: java.lang.Throwable -> L68
            if (r9 == 0) goto L58
            java.lang.String r9 = r9.g()     // Catch: java.lang.Throwable -> L68
            goto L5a
        L58:
            java.lang.String r9 = "0"
        L5a:
            java.lang.String r3 = r8.g()     // Catch: java.lang.Throwable -> L68
            r2.<init>(r9, r3)     // Catch: java.lang.Throwable -> L68
            r1.c(r2)     // Catch: java.lang.Throwable -> L68
            r7.j = r8     // Catch: java.lang.Throwable -> L68
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L68
            return
        L68:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L68
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.config.a.a.d(com.xunmeng.pinduoduo.arch.config.e.d, com.xunmeng.pinduoduo.arch.config.e.d):void");
    }

    public void e(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        l.I(hashMap, "key_check_update", str);
        if (str2 == null) {
            str2 = com.pushsdk.a.d;
        }
        l.I(hashMap, "key_update_result", str2);
        this.g.c(new g_0(hashMap));
    }

    private a() {
    }
}
