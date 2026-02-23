package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.f(false, fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        int bt = ar.n(1, fVar).bt();
        if (bt >= 0 && bt < n.aJ) {
            ar.h((com.xunmeng.pinduoduo.m2.core.ah) n.aE[bt], fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        int bt = ar.n(1, fVar).bt();
        com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(2, fVar));
        if (bt >= n.aJ) {
            int i = bt + 1;
            n.bK(i);
            n.aJ = i;
        }
        n.aE[bt] = aM;
        ar.h(n, fVar);
    }

    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.m2.core.a.a.f(fVar);
    }
}
