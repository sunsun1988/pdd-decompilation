package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai {
    public static void a(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        try {
            ((JSONObject) ((com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n.aQ(), "PropagationContainer")).az).put("Propagation", true);
        } catch (Exception unused) {
        }
        ar.h(n, fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        try {
            ((JSONObject) ((com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n.aQ(), "PropagationContainer")).az).put("Propagation", false);
        } catch (Exception unused) {
        }
        ar.h(n, fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double br;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (fVar.Z()) {
            br = com.xunmeng.pinduoduo.lego.v8.utils.b.p(cVar, n.br());
        } else {
            br = n.br();
        }
        ar.d(br, fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        double br;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (fVar.Z()) {
            br = com.xunmeng.pinduoduo.lego.v8.utils.b.q(cVar, n.br());
        } else {
            br = n.br();
        }
        ar.d(br, fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) == 0) {
            ar.k(fVar);
            return;
        }
        ar.d(com.xunmeng.pinduoduo.lego.v8.g.w.s(cVar, fVar.Z(), ar.n(0, fVar).br()), fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        cVar.cT();
        ar.k(fVar);
    }
}
