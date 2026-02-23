package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bc {
    private static String[] p = {"apply", "construct", "defineProperty", "deleteProperty", "get", "set", "has", "getOwnPropertyDescriptor", "getPrototypeOf", "setPrototypeOf", "isExtensible", "ownKeys", "preventExtensions"};

    public static ah a(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah z = fVar.i.z();
        if (z == null) {
            z = ah.bb(fVar);
            com.xunmeng.el.v8.c.g.g(fVar.i.x().K(fVar, "toStringTag")).a(false).b(false).c(true).d(new ah("Reflect")).e(z, fVar);
            z.f17245a = fVar.i.r();
            int i = 0;
            while (true) {
                String[] strArr = p;
                if (i >= strArr.length) {
                    break;
                }
                String str = strArr[i];
                com.xunmeng.el.v8.c.g.g(new ah(str)).a(true).b(false).c(true).d(ah.aX(10, str, i, "Reflect", fVar.i.s(), 0)).e(z, fVar);
                i++;
            }
            fVar.i.A(z);
        }
        return z;
    }

    public static ah b(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah ahVar3) throws Exception {
        if (ahVar.aF != 8) {
            M2Error.f(fVar, 4, "'target' is not callable");
        }
        return fVar.T(ahVar, com.xunmeng.el.v8.c.d.a(fVar, ahVar3), ahVar2);
    }

    public static ah e(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) throws Exception {
        if (ahVar.ax) {
            return bb.h(ahVar, ahVar2, fVar, null);
        }
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        return new ah(ahVar.X(com.xunmeng.el.v8.c.d.c(fVar, ahVar2), fVar));
    }

    public static ah m(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        if (ahVar.ax) {
            return bb.v(ahVar, fVar, null);
        }
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        ah bd = ah.bd(fVar);
        if (ahVar.aF == 8) {
            bd.bM(new ah("prototype"));
        }
        if (ahVar.aF == 5) {
            for (int i = 0; i < ahVar.aJ; i++) {
                if (ahVar.aE[i] != ah.aw) {
                    bd.bM(new ah(i));
                }
            }
        }
        for (Object obj : ahVar.aQ().keySet()) {
            if (obj instanceof String) {
                bd.bM(new ah((String) obj));
            } else if (obj instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                bd.bM(new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj));
            } else if (obj instanceof Number) {
                if (obj instanceof Long) {
                    bd.bM(new ah(((Long) obj).longValue()));
                } else {
                    bd.bM(new ah(((Double) obj).doubleValue()));
                }
            }
        }
        return bd;
    }

    private static boolean q(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) throws Exception {
        Integer valueOf;
        if (ahVar2.aF == 5) {
            if (ahVar.aF == 2) {
                valueOf = com.xunmeng.el.v8.c.g.f(ahVar.aO());
            } else {
                valueOf = Integer.valueOf(ahVar.bt());
            }
            if (valueOf != null && valueOf.intValue() < ahVar2.aJ) {
                return true;
            }
        }
        return ahVar2.z(ahVar, fVar);
    }

    public static ah c(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah ahVar3) throws Exception {
        if (bb.r(ahVar, fVar)) {
            bb.a A = bb.A(ahVar, ahVar2, ahVar3, fVar);
            if (A.f17264a) {
                return A.b;
            }
            ahVar = A.c;
        }
        if (ahVar3 == null) {
            ahVar3 = ahVar;
        }
        if (ahVar.aF != 8 || ahVar3.aF != 8) {
            M2Error.f(fVar, 4, "target or newTarget is not an constructor");
        }
        ah bb = ah.bb(fVar);
        bb.f17245a = ahVar3.y(fVar);
        ah T = fVar.T(ahVar, com.xunmeng.el.v8.c.d.a(fVar, ahVar2), bb);
        if (com.xunmeng.pinduoduo.m2.core.a.i.L(T).equals("object")) {
            return T;
        }
        return bb;
    }

    public static ah d(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah ahVar3) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        if (bb.r(ahVar, fVar)) {
            bb.a B = bb.B(ahVar, ahVar2, ahVar3, fVar);
            if (B.f17264a) {
                return new ah(B.b.bq());
            }
            ahVar = B.c;
        }
        return new ah(ahVar.n(com.xunmeng.el.v8.c.d.c(fVar, ahVar2), ahVar3, fVar));
    }

    public static ah f(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah ahVar3) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        if (ahVar3 != null && !ahVar3.bC()) {
            return new ah(false);
        }
        return ahVar.E(fVar, BaseTValue.o(com.xunmeng.el.v8.c.d.c(fVar, ahVar2), fVar, ahVar.D()), ah.bn(), ahVar3);
    }

    public static ah g(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah ahVar3, ah ahVar4) throws Exception {
        if (bb.r(ahVar, fVar)) {
            bb.a w = bb.w(ahVar, ahVar2, ahVar3, fVar);
            if (w.f17264a) {
                return w.b;
            }
            ahVar = w.c;
        }
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        if (ahVar4 != null && !ahVar4.bC()) {
            return new ah(false);
        }
        return new ah(ahVar.Q(BaseTValue.o(com.xunmeng.el.v8.c.d.c(fVar, ahVar2), fVar, ahVar.D()), ahVar3, ahVar4, fVar));
    }

    public static ah h(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        return com.xunmeng.pinduoduo.m2.core.a.i.C(fVar, ahVar, ahVar2);
    }

    public static ah i(com.xunmeng.el.v8.core.f fVar, ah ahVar) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        ah ahVar2 = ahVar.f17245a;
        if (ahVar2 == null) {
            return ah.bl();
        }
        return ahVar2;
    }

    public static ah j(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        if (!ahVar2.bC() && ahVar2.aF != 10) {
            M2Error.f(fVar, 4, "Type(proto) is not Object and proto is not null");
        }
        if (ahVar.f17245a != null && ahVar.f17245a.equals(ahVar2)) {
            return new ah(true);
        }
        if (ahVar.equals(ahVar2)) {
            return new ah(false);
        }
        if (!ahVar.f().h) {
            return new ah(false);
        }
        if (ahVar.equals(ahVar2.f17245a)) {
            return new ah(false);
        }
        ahVar.f17245a = ah.aM(ahVar2);
        return new ah(true);
    }

    public static ah k(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        return new ah(q(fVar, ahVar2, ahVar));
    }

    public static ah l(com.xunmeng.el.v8.core.f fVar, ah ahVar) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        return new ah(ahVar.f().h);
    }

    public static ah n(com.xunmeng.el.v8.core.f fVar, ah ahVar) throws Exception {
        if (!ahVar.bC()) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        ahVar.f().h = false;
        return new ah(true);
    }

    public static void o(int i, String str, com.xunmeng.el.v8.core.f fVar) throws Exception {
        switch (i) {
            case 0:
                com.xunmeng.pinduoduo.m2.m2function.ag.b(i, fVar, fVar.K());
                return;
            case 1:
                com.xunmeng.pinduoduo.m2.m2function.ag.c(i, fVar, fVar.K());
                return;
            case 2:
                com.xunmeng.pinduoduo.m2.m2function.ag.d(i, fVar, fVar.K());
                return;
            case 3:
                com.xunmeng.pinduoduo.m2.m2function.ag.e(i, fVar, fVar.K());
                return;
            case 4:
                com.xunmeng.pinduoduo.m2.m2function.ag.f(i, fVar, fVar.K());
                return;
            case 5:
                com.xunmeng.pinduoduo.m2.m2function.ag.g(i, fVar, fVar.K());
                return;
            case 6:
                com.xunmeng.pinduoduo.m2.m2function.ag.h(i, fVar, fVar.K());
                return;
            case 7:
                com.xunmeng.pinduoduo.m2.m2function.ag.i(i, fVar, fVar.K());
                return;
            case 8:
                com.xunmeng.pinduoduo.m2.m2function.ag.j(i, fVar, fVar.K());
                return;
            case 9:
                com.xunmeng.pinduoduo.m2.m2function.ag.k(i, fVar, fVar.K());
                return;
            case 10:
                com.xunmeng.pinduoduo.m2.m2function.ag.l(i, fVar, fVar.K());
                return;
            case 11:
                com.xunmeng.pinduoduo.m2.m2function.ag.m(i, fVar, fVar.K());
                return;
            case 12:
                com.xunmeng.pinduoduo.m2.m2function.ag.n(i, fVar, fVar.K());
                return;
            default:
                com.xunmeng.pinduoduo.lego.log.d.b("lego", "NativeReflect not do " + str);
                return;
        }
    }
}
