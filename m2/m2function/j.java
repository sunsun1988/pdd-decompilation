package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        Object P = com.xunmeng.pinduoduo.m2.core.a.i.P(ar.n(0, fVar), fVar);
        if (!(P instanceof String)) {
            M2Error.f(fVar, 4, "Cannot convert key to a string");
        }
        com.xunmeng.pinduoduo.m2.core.ah A = fVar.i.x().A(fVar, P);
        if (A != null) {
            ar.h(A, fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar = new com.xunmeng.pinduoduo.m2.core.ah(new i((String) P));
        fVar.i.x().N(P, ahVar);
        ar.h(ahVar, fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 11) {
            M2Error.f(fVar, 4, "is not a symbol");
        }
        String str = ((i) n.az).f17277a;
        if (fVar.i.x().K(fVar, str) == null) {
            ar.k(fVar);
        } else {
            ar.e(str, fVar);
        }
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        ar.e(((i) ar.n(0, fVar).az).f17277a, fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.f17245a != fVar.i.y()) {
            M2Error.f(fVar, 4, "Symbol.prototype.valueOf requires that 'this' be a Symbol");
        }
        if (n.aF == 6) {
            ar.h(n.C("[[PrimitiveValue]]", null), fVar);
        } else {
            ar.i((i) n.az, fVar);
        }
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.f17245a != fVar.i.y()) {
            M2Error.f(fVar, 4, "Symbol.prototype.valueOf requires that 'this' be a Symbol");
        }
        ar.e(((i) n.az).toString(), fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.f17245a != fVar.i.y()) {
            M2Error.f(fVar, 4, "Symbol.prototype.valueOf requires that 'this' be a Symbol");
        }
        if (n.aF == 6) {
            ar.h(n.C("[[PrimitiveValue]]", null), fVar);
        } else {
            ar.i((i) n.az, fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().K(fVar, "asyncIterator"), fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "hasInstance"), fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "iterator"), fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "match"), fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "replace"), fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "isConcatSpreadable"), fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().K(fVar, "matchAll"), fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().K(fVar, "toStringTag"), fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().K(fVar, "unscopables"), fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().K(fVar, "species"), fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "search"), fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "split"), fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.i.x().K(fVar, "toPrimitive"), fVar);
    }

    public static void s(int i, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.h(fVar.i.x(), fVar);
    }

    public static void v(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.x().y(fVar), fVar);
    }

    public static void a(com.xunmeng.el.v8.core.f fVar) {
        String str = null;
        if (ar.m(fVar) > 0) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (n.aF == 11) {
                M2Error.f(fVar, 4, "Convert a symbol to a string");
                str = com.pushsdk.a.d;
            } else if (n.aF != 7) {
                str = n.toString();
            }
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.bj(str, fVar), fVar);
            return;
        }
        ar.h(com.xunmeng.pinduoduo.m2.core.ah.bj(null, fVar), fVar);
    }
}
