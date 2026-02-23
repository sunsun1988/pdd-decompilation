package com.xunmeng.pinduoduo.xlog_upload;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.a.a;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    private static int h = 10;
    private static long i = 86400000;
    private static long j = 86400000;
    private static long k = 314572800;
    private static int l;
    private static long m;
    private static long n;
    private static g o;
    private final a.InterfaceC0181a p = com.xunmeng.core.a.b.c().a("MMKV_MODULE_FOR_UPLOAD_LIMIT", false);

    public static g e() {
        if (o == null) {
            synchronized (g.class) {
                if (o == null) {
                    o = new g();
                }
            }
        }
        return o;
    }

    public void f(long j2) {
        a.InterfaceC0181a interfaceC0181a = this.p;
        if (interfaceC0181a == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cX", "0");
        } else if (j2 > 0) {
            long h2 = interfaceC0181a.h("MMKV_KEY_FOR_UPLOAD_NET_FLOW_LIMIT", 0L);
            if (h2 == -1) {
                h2 = m;
            }
            long j3 = h2 + j2;
            this.p.i("MMKV_KEY_FOR_UPLOAD_NET_FLOW_LIMIT", j3);
            m = j3;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dt\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j3), Long.valueOf(j2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(java.util.HashMap<java.lang.String, java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.xlog_upload.g.g(java.util.HashMap):boolean");
    }

    private g() {
    }

    public static void a(int i2) {
        h = i2;
    }

    public static void b(long j2) {
        k = j2;
    }

    public static void c(long j2) {
        i = j2;
    }

    public static void d(long j2) {
        j = j2;
    }
}
