package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ak {
    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            ar.k(fVar);
        } else {
            ar.j(cVar.ct(), fVar);
        }
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            ar.k(fVar);
        } else {
            ar.j(cVar.cu(), fVar);
        }
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 2 && ar.n(0, fVar) != null && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.core.ab)) {
            String a2 = ((com.xunmeng.pinduoduo.lego.v8.core.ab) ar.n(0, fVar).az).a((int) ar.n(1, fVar).br());
            if (a2 == null) {
                ar.k(fVar);
                return;
            } else {
                ar.e(a2, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 2 && ar.n(0, fVar) != null && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.core.ab)) {
            String b = ((com.xunmeng.pinduoduo.lego.v8.core.ab) ar.n(0, fVar).az).b(ar.n(1, fVar).aO());
            if (b == null) {
                ar.k(fVar);
                return;
            } else {
                ar.e(b, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 3 && ar.n(0, fVar) != null && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.core.ab)) {
            ((com.xunmeng.pinduoduo.lego.v8.core.ab) ar.n(0, fVar).az).c(ar.n(1, fVar).aO(), ar.n(2, fVar).toString());
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 2 && ar.n(0, fVar) != null && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.core.ab)) {
            ((com.xunmeng.pinduoduo.lego.v8.core.ab) ar.n(0, fVar).az).d(ar.n(1, fVar).aO());
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 1 && ar.n(0, fVar) != null && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.core.ab)) {
            ((com.xunmeng.pinduoduo.lego.v8.core.ab) ar.n(0, fVar).az).e();
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }
}
