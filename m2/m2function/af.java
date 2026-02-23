package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.core.ay;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af {
    public static void c(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9) {
            ar.h(((ay) n.az).f(), fVar);
            return;
        }
        throw new RuntimeException("[Map_clear]:The type of 1st parameter is expected to be Object, but value type is " + n.aF);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n;
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
        if (n2.aF == 9) {
            ay ayVar = (ay) n2.az;
            if (ar.m(fVar) == 1) {
                n = com.xunmeng.pinduoduo.m2.core.ah.bk();
            } else {
                n = ar.n(1, fVar);
            }
            ar.f(ayVar.b(n), fVar);
            return;
        }
        throw new RuntimeException("[Map_delete]:The type of 1st parameter is expected to be Object, but value type is " + n2.aF);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n;
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
        if (n2.aF == 9) {
            ay ayVar = (ay) n2.az;
            if (ar.m(fVar) == 1) {
                n = com.xunmeng.pinduoduo.m2.core.ah.bk();
            } else {
                n = ar.n(1, fVar);
            }
            ar.h(ayVar.c(n), fVar);
            return;
        }
        throw new RuntimeException("[Map_get]:The type of 1st parameter is expected to be Object, but value type is " + n2.aF);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n;
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
        if (n2.aF == 9) {
            ay ayVar = (ay) n2.az;
            if (ar.m(fVar) == 1) {
                n = com.xunmeng.pinduoduo.m2.core.ah.bk();
            } else {
                n = ar.n(1, fVar);
            }
            ar.f(ayVar.d(n), fVar);
            return;
        }
        throw new RuntimeException("[Map_has]:The type of 1st parameter is expected to be Object, but value type is " + n2.aF);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah bk;
        com.xunmeng.pinduoduo.m2.core.ah bk2;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9) {
            ay ayVar = (ay) n.az;
            int m = ar.m(fVar);
            if (m > 0) {
                bk = ar.n(1, fVar);
            } else {
                bk = com.xunmeng.pinduoduo.m2.core.ah.bk();
            }
            if (m > 1) {
                bk2 = ar.n(2, fVar);
            } else {
                bk2 = com.xunmeng.pinduoduo.m2.core.ah.bk();
            }
            ar.j(ayVar.a(bk, bk2), fVar);
            return;
        }
        throw new RuntimeException("[Map_set]:The type of 1st parameter is expected to be Object, but value type is " + n.aF);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9) {
            ar.c(((ay) n.az).e(), fVar);
            return;
        }
        throw new RuntimeException("[Map_size]:The type of 1st parameter is expected to be Object, but value type is " + n.aF);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9) {
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.bg(((ay) n.az).g(), fVar), fVar);
            return;
        }
        throw new RuntimeException("[Map_keys]:The type of 1st parameter is expected to be Object, but value type is " + n.aF);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9) {
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.bg(((ay) n.az).h(), fVar), fVar);
            return;
        }
        throw new RuntimeException("[Map_values]:The type of 1st parameter is expected to be Object, but value type is " + n.aF);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        ay ayVar = new ay();
        if (ar.m(fVar) > 0) {
            ayVar.i(fVar, ar.n(0, fVar));
        }
        ar.j(ayVar, fVar);
    }

    public static void a(com.xunmeng.el.v8.core.f fVar) {
        ar.k(fVar);
    }
}
