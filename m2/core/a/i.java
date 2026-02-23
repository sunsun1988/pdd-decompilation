package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.TC39;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.aj;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.core.bc;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static void B(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        if (n.ax) {
            ar.h(bb.z(n, n2, fVar, null), fVar);
        } else {
            ar.h(C(fVar, n, n2), fVar);
        }
    }

    public static void F(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.h(bb.y(n, fVar, null), fVar);
        } else {
            ar.h(E(n, fVar), fVar);
        }
    }

    public static void H(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.h(bb.u(n, fVar, null), fVar);
            return;
        }
        ah bd = ah.bd(fVar);
        for (Object obj : n.aQ().keySet()) {
            if (obj instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                bd.bM(new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj));
            }
        }
        ar.h(bd, fVar);
    }

    public static void I(com.xunmeng.el.v8.core.f fVar) {
        ar.f(ar.n(0, fVar).x(), fVar);
    }

    public static void J(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        n.f().h = false;
        n.f().i = true;
        ar.h(n, fVar);
    }

    public static void K(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah n = ar.n(0, fVar);
        int i = n.aF;
        if (i != 6) {
            if (i == 7 || i == 10) {
                M2Error.f(fVar, 4, "Cannot convert undefined or null to object\n    at valueOf");
            }
            ar.h(n, fVar);
            return;
        }
        ah K = n.K(fVar, "valueOf");
        if (K.aS()) {
            ar.h(ar.n(0, fVar), fVar);
        } else {
            ar.h(fVar.T(K, null, ar.n(0, fVar)), fVar);
        }
    }

    public static void M(com.xunmeng.el.v8.core.f fVar) {
        ar.f((ar.n(0, fVar).Y(BaseTValue.o(ar.n(1, fVar), fVar, false)) & 2) == 0, fVar);
    }

    public static void N(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(ar.n(0, fVar).C("constructor", null), fVar);
    }

    public static void R(com.xunmeng.el.v8.core.f fVar) {
        try {
            ar.e(Q(ar.n(0, fVar).aO()), fVar);
        } catch (Throwable unused) {
            ar.k(fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        int i = 0;
        ah n = ar.n(0, fVar);
        if (n.aF == 10 || n.aF == 7) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        ah d = d(fVar, n);
        ah bd = ah.bd(fVar);
        if (d.aF == 5) {
            for (long j = 0; j < d.aJ; j++) {
                int i2 = (int) j;
                if (d.aE[i2] != ah.aw && (d.Y(Long.valueOf(j)) & 2) == 0) {
                    ah bf = ah.bf(2, fVar);
                    bf.bN(new ah(j));
                    bf.bN((ah) d.aE[i2]);
                    bd.bM(bf);
                }
            }
        } else if (d.aF == 2) {
            String aO = d.aO();
            while (i < aO.length()) {
                ah bf2 = ah.bf(2, fVar);
                bf2.bN(new ah(i + com.pushsdk.a.d));
                int i3 = i + 1;
                bf2.bN(new ah(aO.substring(i, i3)));
                bd.bM(bf2);
                i = i3;
            }
        } else if (d.aF == 8) {
            if (d.y(fVar).aF != 7 && (d.f().d & 2) == 0) {
                ah bf3 = ah.bf(2, fVar);
                bf3.bN(new ah("prototype"));
                bf3.bN(ah.aM(d.y(fVar)));
                bd.bM(bf3);
            }
        } else if (d.aF == 6) {
            if (d.ar == 19) {
                int bt = d.K(fVar, "length").bt();
                while (i < bt) {
                    ah bf4 = ah.bf(2, fVar);
                    bf4.bN(new ah(i + com.pushsdk.a.d));
                    bf4.bN(ah.aM(d.K(fVar, i + com.pushsdk.a.d)));
                    bd.bM(bf4);
                    i++;
                }
            } else {
                int i4 = d.ar;
            }
        }
        for (Object obj : d.aQ().keySet()) {
            if ((d.Y(obj) & 2) == 0) {
                if (obj instanceof String) {
                    ah bf5 = ah.bf(2, fVar);
                    bf5.bN(new ah((String) obj));
                    bf5.bN(ah.aM(d.A(fVar, obj)));
                    bd.bM(bf5);
                } else if (obj instanceof Number) {
                    ah bf6 = ah.bf(2, fVar);
                    bf6.bN(new ah(((Long) obj).longValue()));
                    bf6.bN(ah.aM(d.B(fVar, obj, null)));
                    bd.bM(bf6);
                }
            }
        }
        ar.h(bd, fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah n = ar.n(0, fVar);
        if (n.aF == 5) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < n.aJ; i++) {
                ah ahVar = (ah) n.aE[i];
                if (ahVar.aF == 5) {
                    for (int i2 = 0; i2 < ahVar.aJ; i2++) {
                        arrayList.add((ah) ahVar.aE[i2]);
                    }
                }
            }
            ar.h(ah.bc(arrayList, fVar), fVar);
        } else if (n.aF == 6) {
            ar.g(n.b.m(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        int i = 0;
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.h(bb.v(n, fVar, null), fVar);
            return;
        }
        if (n.aF == 10 || n.aF == 7) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        ah bd = ah.bd(fVar);
        if (n.aF == 5) {
            for (long j = 0; j < n.aJ; j++) {
                if (n.aE[(int) j] != ah.aw && (n.Y(Long.valueOf(j)) & 2) == 0) {
                    bd.bM(new ah(j));
                }
            }
        } else if (n.aF == 2) {
            String aO = n.aO();
            while (i < aO.length()) {
                bd.bM(new ah(i + com.pushsdk.a.d));
                i++;
            }
        } else if (n.aF == 8) {
            if (n.y(fVar).aF != 7 && (n.f().d & 2) == 0) {
                bd.bM(new ah("prototype"));
            }
        } else if (n.aF == 6) {
            if (n.ar == 19) {
                int bt = n.K(fVar, "length").bt();
                while (i < bt) {
                    bd.bM(new ah(i + com.pushsdk.a.d));
                    i++;
                }
                ar.h(bd, fVar);
                return;
            } else if (n.ar == 22) {
                ar.h(bd, fVar);
                return;
            }
        }
        for (Object obj : n.aQ().keySet()) {
            if ((n.Y(obj) & 2) == 0) {
                if (obj instanceof String) {
                    bd.bM(new ah((String) obj));
                } else if (obj instanceof Number) {
                    if (obj instanceof Long) {
                        bd.bM(new ah(((Long) obj).longValue()));
                    } else {
                        bd.bM(new ah(((Double) obj).doubleValue()));
                    }
                }
            }
        }
        ar.h(bd, fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        int i = 0;
        ah n = ar.n(0, fVar);
        if (n.aF == 10 || n.aF == 7) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        ah d = d(fVar, n);
        ah bd = ah.bd(fVar);
        if (d.aF == 5) {
            for (long j = 0; j < d.aJ; j++) {
                int i2 = (int) j;
                if (d.aE[i2] != ah.aw && (d.Y(Long.valueOf(j)) & 2) == 0) {
                    bd.bM(ah.aM((ah) d.aE[i2]));
                }
            }
        } else if (d.aF == 2) {
            String aO = d.aO();
            while (i < aO.length()) {
                int i3 = i + 1;
                bd.bM(new ah(aO.substring(i, i3)));
                i = i3;
            }
        } else if (d.aF == 8) {
            if (d.y(fVar).aF != 7 && (d.f().d & 2) == 0) {
                bd.bM(ah.aM(d.y(fVar)));
            }
        } else if (d.aF == 6) {
            if (d.ar == 19) {
                int bt = d.K(fVar, "length").bt();
                while (i < bt) {
                    bd.bM(ah.aM(d.K(fVar, i + com.pushsdk.a.d)));
                    i++;
                }
            } else {
                int i4 = d.ar;
            }
        }
        for (Object obj : d.aQ().keySet()) {
            if ((d.Y(obj) & 2) == 0 && (obj instanceof String)) {
                bd.bM(ah.aM(d.A(fVar, obj)));
            }
        }
        ar.h(bd, fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.ax) {
            n = bb.p(n);
        }
        if (n.bC()) {
            ah G = TC39.G(fVar, n, new ah("toString"));
            if (TC39.E(fVar, G)) {
                ah C = TC39.C(fVar, G, n, new ah[0]);
                if (!C.bC()) {
                    ar.h(C, fVar);
                    return;
                }
            }
        }
        ar.e(n.toString(), fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah aM = ah.aM(ar.n(0, fVar));
        ah aZ = ah.aZ();
        aZ.f17245a = aM;
        if (ar.m(fVar) == 2) {
            U(aZ, ar.n(1, fVar), fVar);
        }
        ar.h(aZ, fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.f().s(ar.n(1, fVar))) {
            ar.f(true, fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        ar.h(ar.n(0, fVar), fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        switch (n.aF) {
            case 1:
            case 2:
            case 3:
            case 4:
                M2Error.f(fVar, 4, "TypeError: Object.defineProperty called on non-object");
                break;
            case 7:
                M2Error.f(fVar, 4, "TypeError: Object.defineProperty called on non-object");
                break;
            case 10:
                M2Error.f(fVar, 4, "TypeError: Object.defineProperty called on non-object");
                break;
        }
        ah n2 = ar.n(1, fVar);
        ah n3 = ar.n(2, fVar);
        if (n.ax) {
            ar.h(bb.C(n, n2, n3, fVar, n), fVar);
            return;
        }
        n.n(n2, n3, fVar);
        ar.h(n, fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah n = ar.n(0, fVar);
        U(n, ar.n(1, fVar), fVar);
        ar.h(n, fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        n.bF(fVar);
        ah n2 = ar.n(1, fVar);
        for (ah ahVar = n.f17245a; ahVar != null; ahVar = ahVar.f17245a) {
            if (ahVar == n2) {
                ar.f(true, fVar);
                return;
            }
        }
        ar.f(false, fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        if (n.ax) {
            ar.h(bb.c(n, n2, fVar, null, true), fVar);
            return;
        }
        if (aj.a(n)) {
            M2Error.f(fVar, 4, "target is not an Object");
        }
        if (!n.c()) {
            M2Error.f(fVar, 4, "TypeError: #<Object> is not extensible");
        }
        if (!n2.bC() && n2.aF != 10) {
            M2Error.f(fVar, 4, "Type(proto) is not Object and proto is not null");
        }
        if (n.equals(fVar.i.r())) {
            M2Error.f(fVar, 4, "Immutable prototype object '#<Object>' cannot have their prototype set");
        }
        n.f17245a = ah.aM(n2);
        ar.h(n, fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ah n = ar.n(0, fVar);
        if (aj.a(n)) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        if (n.ax) {
            ar.h(bb.d(n, fVar, null), fVar);
            return;
        }
        n.bF(fVar);
        if (n.f17245a == null) {
            ar.l(fVar);
        } else {
            ar.h(n.f17245a, fVar);
        }
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        ah bd;
        int i = 0;
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.h(bb.t(n, fVar, null), fVar);
            return;
        }
        if (n.aF == 7 || n.aF == 10) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        if (n.aF == 5) {
            bd = ah.bd(fVar);
            while (i < n.aJ) {
                bd.bM(new ah(i + com.pushsdk.a.d));
                i++;
            }
            if (n.d()) {
                bd.bM(new ah("length"));
            } else {
                for (Object obj : n.aQ().keySet()) {
                    if (!(obj instanceof com.xunmeng.pinduoduo.m2.m2function.i)) {
                        bd.bM(new ah((String) obj));
                    }
                }
            }
        } else {
            if (n.ar == 19) {
                ah bd2 = ah.bd(fVar);
                int length = n.aP().get("[[StringData]]").aD.length();
                while (i < length) {
                    bd2.bM(new ah(i + com.pushsdk.a.d));
                    i++;
                }
                for (Object obj2 : n.aQ().keySet()) {
                    if (!(obj2 instanceof com.xunmeng.pinduoduo.m2.m2function.i) && !obj2.equals("[[StringData]]")) {
                        bd2.bM(new ah((String) obj2));
                    }
                }
                ar.h(bd2, fVar);
            }
            bd = ah.bd(fVar);
            for (Object obj3 : n.aQ().keySet()) {
                if (!(obj3 instanceof com.xunmeng.pinduoduo.m2.m2function.i)) {
                    if (obj3 instanceof Number) {
                        if (obj3 instanceof Long) {
                            bd.bM(new ah(((Long) obj3).longValue()));
                        } else if (obj3 instanceof Double) {
                            bd.bM(new ah(((Double) obj3).doubleValue()));
                        } else {
                            bd.bM(new ah(Double.valueOf(((Integer) obj3).intValue()).doubleValue()));
                        }
                    } else {
                        bd.bM(new ah((String) obj3));
                    }
                }
            }
        }
        ar.h(bd, fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        ar.n(0, fVar).af(true);
    }

    public static void v(com.xunmeng.el.v8.core.f fVar) {
        ar.f(ar.n(0, fVar).ae(), fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.f(bb.a(n, fVar, null), fVar);
        } else {
            ar.f(n.f().h, fVar);
        }
    }

    public static void x(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (!n.bC()) {
            ar.f(true, fVar);
        } else if (n.ax) {
            bb.b(n, fVar, null);
            ar.h(n, fVar);
        } else {
            n.f().h = false;
            ar.h(n, fVar);
        }
    }

    public static void A(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.v()[4], fVar);
    }

    public static ah C(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        if (ahVar.aF == 7 || ahVar.aF == 10) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        if (ahVar2.aF == 5) {
            ahVar2 = (ah) ahVar2.aE[0];
        }
        return D(ahVar, BaseTValue.o(ahVar2, fVar, ahVar.D()), fVar);
    }

    public static String L(ah ahVar) {
        int i = ahVar.aF;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i != 7) {
                        if (i != 8) {
                            if (i != 11) {
                                return "object";
                            }
                            return "symbol";
                        }
                        return "function";
                    }
                    return "undefined";
                }
                return "number";
            }
            return "string";
        }
        return "boolean";
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        int i;
        Object sb;
        Object obj;
        int i2;
        Object sb2;
        Object obj2;
        long j;
        Object sb3;
        Object obj3;
        ah n = ar.n(0, fVar);
        if (n.aF == 10 || n.aF == 7) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        ah d = d(fVar, n);
        boolean D = d.D();
        for (int i3 = 1; i3 < ar.m(fVar); i3++) {
            ah d2 = d(fVar, ar.n(i3, fVar));
            if (d2.ax) {
                ah m = bc.m(fVar, d2);
                for (int i4 = 0; i4 < m.aJ; i4++) {
                    Object obj4 = m.aE[i4];
                    if (bb.z(d2, (ah) obj4, fVar, null).C("enumerable", ah.av).bq()) {
                        if (d.ax) {
                            bb.g(d, obj4, d2.A(fVar, obj4), d, fVar, d);
                        } else {
                            d.M(obj4, d2.A(fVar, obj4), fVar);
                        }
                    }
                }
            } else {
                if (d2.aF == 5) {
                    long j2 = 0;
                    while (j2 < d2.aJ) {
                        if (d2.aE[(int) j2] != ah.aw && (d2.Y(Long.valueOf(j2)) & 2) == 0) {
                            if (d.ax) {
                                if (D) {
                                    obj3 = Long.valueOf(j2);
                                } else {
                                    obj3 = j2 + com.pushsdk.a.d;
                                }
                                bb.g(d, obj3, d2.A(fVar, Long.valueOf(j2)), d, fVar, d);
                                j = j2;
                            } else {
                                long j3 = j2;
                                if (D) {
                                    sb3 = Long.valueOf(j3);
                                    j = j3;
                                } else {
                                    StringBuilder sb4 = new StringBuilder();
                                    j = j3;
                                    sb4.append(j);
                                    sb4.append(com.pushsdk.a.d);
                                    sb3 = sb4.toString();
                                }
                                d.M(sb3, d2.A(fVar, Long.valueOf(j)), fVar);
                            }
                        } else {
                            j = j2;
                        }
                        j2 = j + 1;
                    }
                } else if (d2.aF == 2) {
                    String aO = d2.aO();
                    int i5 = 0;
                    while (i5 < aO.length()) {
                        if (d.ax) {
                            if (D) {
                                obj2 = Integer.valueOf(i5);
                            } else {
                                obj2 = i5 + com.pushsdk.a.d;
                            }
                            bb.g(d, obj2, new ah(aO.substring(i5, i5 + 1)), d, fVar, d);
                            i2 = i5;
                        } else {
                            int i6 = i5;
                            if (D) {
                                sb2 = Integer.valueOf(i6);
                                i2 = i6;
                            } else {
                                StringBuilder sb5 = new StringBuilder();
                                i2 = i6;
                                sb5.append(i2);
                                sb5.append(com.pushsdk.a.d);
                                sb2 = sb5.toString();
                            }
                            d.M(sb2, new ah(aO.substring(i2, i2 + 1)), fVar);
                        }
                        i5 = i2 + 1;
                    }
                } else if (d2.aF == 8) {
                    if (d2.y(fVar).aF != 7 && (d2.f().d & 2) == 0) {
                        if (d.ax) {
                            bb.g(d, "prototype", d2.y(fVar), d, fVar, d);
                        } else {
                            d.M("prototype", ah.aM(d2.y(fVar)), fVar);
                        }
                    }
                } else if (d2.aF == 6) {
                    if (d2.ar == 19) {
                        int bt = d2.K(fVar, "length").bt();
                        int i7 = 0;
                        while (i7 < bt) {
                            if (d.ax) {
                                if (D) {
                                    obj = Integer.valueOf(i7);
                                } else {
                                    obj = i7 + com.pushsdk.a.d;
                                }
                                bb.g(d, obj, ah.aM(d2.K(fVar, i7 + com.pushsdk.a.d)), d, fVar, d);
                                i = i7;
                            } else {
                                int i8 = i7;
                                if (D) {
                                    sb = Integer.valueOf(i8);
                                    i = i8;
                                } else {
                                    StringBuilder sb6 = new StringBuilder();
                                    i = i8;
                                    sb6.append(i);
                                    sb6.append(com.pushsdk.a.d);
                                    sb = sb6.toString();
                                }
                                d.M(sb, ah.aM(d2.K(fVar, i + com.pushsdk.a.d)), fVar);
                            }
                            i7 = i + 1;
                        }
                    } else {
                        int i9 = d2.ar;
                    }
                }
                for (Object obj5 : d2.aQ().keySet()) {
                    if ((d2.Y(obj5) & 2) == 0) {
                        if (obj5 instanceof String) {
                            if (d.ax) {
                                bb.g(d, obj5, d2.A(fVar, obj5), d, fVar, d);
                            } else {
                                d.M((String) obj5, ah.aM(d2.A(fVar, obj5)), fVar);
                            }
                        }
                        if (obj5 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                            if (d.ax) {
                                bb.g(d, obj5, d2.A(fVar, obj5), d, fVar, d);
                            } else {
                                d.M((com.xunmeng.pinduoduo.m2.m2function.i) obj5, ah.aM(d2.A(fVar, obj5)), fVar);
                            }
                        }
                    }
                }
            }
        }
        ar.h(d, fVar);
    }

    public static ah d(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        ah aZ;
        switch (ahVar.aF) {
            case 1:
                aZ = ah.aZ();
                aZ.ar = 18;
                fVar.T(fVar.af().j(fVar), new ah[]{new ah(ahVar.aA)}, aZ);
                break;
            case 2:
                aZ = ah.aZ();
                aZ.ar = 19;
                fVar.T(fVar.af().l(fVar), new ah[]{new ah(ahVar.aO())}, aZ);
                break;
            case 3:
                aZ = ah.aZ();
                fVar.T(fVar.af().h(fVar), new ah[]{new ah(ahVar.br())}, aZ);
                aZ.ar = 20;
                aZ.bF(fVar);
                break;
            case 4:
                aZ = ah.aZ();
                aZ.ar = 20;
                fVar.T(fVar.af().h(fVar), new ah[]{new ah(ahVar.bu())}, aZ);
                break;
            case 5:
                ahVar.bF(fVar);
                return ahVar;
            case 6:
                ahVar.bF(fVar);
                return ahVar;
            case 7:
                ah ahVar2 = new ah();
                ahVar2.f17245a = fVar.i.r();
                ahVar2.aF = 6;
                return ahVar2;
            case 8:
                return ahVar;
            case 9:
                ah ahVar3 = new ah();
                ahVar3.f17245a = fVar.i.r();
                ahVar3.aF = 6;
                return ahVar3;
            case 10:
                ah ahVar4 = new ah();
                ahVar4.f17245a = fVar.i.r();
                ahVar4.aF = 6;
                return ahVar4;
            case 11:
                ahVar.bF(fVar);
                ahVar.aF = 6;
                ahVar.ar = 22;
                return ahVar;
            default:
                ah ahVar5 = new ah();
                ahVar5.f17245a = fVar.i.r();
                ahVar5.aF = 6;
                return ahVar5;
        }
        return aZ;
    }

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.r(), fVar);
    }

    public static void y(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.p(), fVar);
    }

    public static ah D(ah ahVar, Object obj, com.xunmeng.el.v8.core.f fVar) {
        int i;
        ah bp;
        ah bp2;
        boolean z;
        Object ai;
        int ag = ahVar.ag(obj);
        if (ag < 0) {
            return ah.bn();
        }
        if (ag == 0) {
            i = ahVar.Y(obj);
        } else {
            i = ag >>> 16;
        }
        ah bb = ah.bb(fVar);
        if ((i & 4) == 0) {
            bp = ah.bo();
        } else {
            bp = ah.bp();
        }
        bb.N("configurable", bp);
        if ((i & 2) == 0) {
            bp2 = ah.bo();
        } else {
            bp2 = ah.bp();
        }
        bb.N("enumerable", bp2);
        ah r = ahVar.r(obj);
        ah s = ahVar.s(obj);
        boolean z2 = false;
        if (r == null && s == null) {
            z = true;
        } else {
            if (r == null) {
                r = ah.bn();
            }
            bb.N("get", r);
            if (s == null) {
                s = ah.bn();
            }
            bb.N("set", s);
            z = false;
        }
        if (z) {
            if ((i & 1) == 0) {
                z2 = true;
            }
            bb.N("writable", new ah(z2));
            if (ag == 0) {
                ai = ahVar.L(obj, ah.aw, fVar);
            } else {
                ai = ahVar.ai(65535 & ag, fVar);
            }
            if (ai == ah.aw) {
                return ah.bk();
            }
            bb.N("value", (ah) ai);
        }
        return bb;
    }

    public static ah E(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah C;
        String str;
        ah bb = ah.bb(fVar);
        if (ahVar.aF == 10 || ahVar.aF == 7) {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
        if (ahVar.aF == 5) {
            for (long j = 0; j < ahVar.aJ; j++) {
                if (ahVar.aE[(int) j] != ah.aw) {
                    bb.N(Long.valueOf(j), G(ahVar.A(fVar, Long.valueOf(j)), ahVar.Y(Long.valueOf(j))));
                }
            }
        } else {
            int i = 0;
            if (ahVar.aF == 2) {
                String aO = ahVar.aO();
                while (i < aO.length()) {
                    int i2 = i + 1;
                    bb.N(i + com.pushsdk.a.d, G(new ah(aO.substring(i, i2)), 5));
                    i = i2;
                }
                bb.N("length", G(new ah(aO.length()), 7));
            } else if (ahVar.aF == 8) {
                if (ahVar.y(fVar).aF != 7) {
                    bb.N("prototype", G(ahVar.y(fVar), ahVar.f().d));
                }
                if (ahVar.aS()) {
                    C = ahVar.C("length", new ah(0L));
                } else if (((ak.a) ahVar.az).f17258a != null) {
                    C = new ah(((ak.a) ahVar.az).f17258a.f - 2);
                } else {
                    C = ahVar.C("length", new ah(0L));
                }
                bb.N("length", G(C, ahVar.f().g));
                if (ahVar.aS()) {
                    str = ahVar.aT();
                } else {
                    str = "上层函数,未知name";
                }
                bb.N("name", G(new ah(str), 3));
            } else if (ahVar.aF == 6) {
                if (ahVar.ar == 19) {
                    int bt = ahVar.K(fVar, "length").bt();
                    while (i < bt) {
                        bb.N(i + com.pushsdk.a.d, G(new ah(i + com.pushsdk.a.d), 5));
                        i++;
                    }
                    bb.N("length", G(new ah(bt + com.pushsdk.a.d), 7));
                    return bb;
                } else if (ahVar.ar == 22) {
                    return bb;
                }
            }
        }
        for (Object obj : ahVar.aQ().keySet()) {
            bb.N(obj, D(ahVar, obj, fVar));
        }
        return bb;
    }

    public static ah G(ah ahVar, int i) {
        ah bp;
        ah bp2;
        ah bp3;
        ah aZ = ah.aZ();
        aZ.N("value", ahVar);
        if ((i & 1) == 0) {
            bp = ah.bo();
        } else {
            bp = ah.bp();
        }
        aZ.N("writable", bp);
        if ((i & 4) == 0) {
            bp2 = ah.bo();
        } else {
            bp2 = ah.bp();
        }
        aZ.N("configurable", bp2);
        if ((i & 2) == 0) {
            bp3 = ah.bo();
        } else {
            bp3 = ah.bp();
        }
        aZ.N("enumerable", bp3);
        return aZ;
    }

    public static void O(com.xunmeng.el.v8.core.f fVar) {
        ah aZ;
        ah bn = ah.bn();
        int m = ar.m(fVar);
        if (m >= 2 && fVar.d.f17259a.p) {
            bn = ar.n(1, fVar);
        }
        if (m == 1) {
            bn = ar.n(0, fVar);
        }
        if (m == 0) {
            bn = ah.bn();
        }
        int i = bn.aF;
        if (i != 11) {
            switch (i) {
                case 1:
                    aZ = ah.aZ();
                    fVar.T(fVar.af().j(fVar), new ah[]{new ah(bn.aA)}, aZ);
                    if (fVar.af().j(fVar) != null) {
                        aZ.f17245a = fVar.af().k(fVar);
                    }
                    bn = aZ;
                    break;
                case 2:
                    aZ = ah.aZ();
                    fVar.T(fVar.af().l(fVar), new ah[]{new ah(bn.aO())}, aZ);
                    if (fVar.af().l(fVar) != null) {
                        aZ.f17245a = fVar.af().m(fVar);
                    }
                    bn = aZ;
                    break;
                case 3:
                    aZ = ah.aZ();
                    fVar.T(fVar.af().h(fVar), new ah[]{new ah(bn.br())}, aZ);
                    if (fVar.af().h(fVar) != null) {
                        aZ.f17245a = fVar.af().i(fVar);
                    }
                    bn = aZ;
                    break;
                case 4:
                    aZ = ah.aZ();
                    fVar.T(fVar.af().h(fVar), new ah[]{new ah(bn.bu())}, aZ);
                    if (fVar.af().h(fVar) != null) {
                        aZ.f17245a = fVar.af().i(fVar);
                    }
                    bn = aZ;
                    break;
                case 5:
                    bn.bF(fVar);
                    break;
                case 6:
                    bn.bF(fVar);
                    break;
                default:
                    bn = new ah();
                    bn.f17245a = fVar.i.r();
                    bn.aF = 6;
                    break;
            }
        } else {
            bn.bF(fVar);
        }
        ar.h(bn, fVar);
    }

    public static Object P(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.bC()) {
            ah G = TC39.G(fVar, ahVar, new ah("toString"));
            if (TC39.E(fVar, G)) {
                ah C = TC39.C(fVar, G, ahVar, new ah[0]);
                if (!C.bC()) {
                    return C;
                }
            }
        }
        return ahVar.toString();
    }

    public static String Q(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '_' && charAt != '-' && charAt != ' ') {
                if (z) {
                    sb.append(Character.toUpperCase(charAt));
                    z = false;
                } else {
                    sb.append(charAt);
                    z2 = true;
                }
            } else if (z2) {
                z = true;
            }
        }
        return sb.toString();
    }

    public static void S(com.xunmeng.el.v8.core.f fVar) {
        try {
            int m = ar.m(fVar);
            boolean z = true;
            if (m > 1 && !ar.n(1, fVar).bq()) {
                z = false;
            }
            HashSet hashSet = new HashSet();
            if (m > 2) {
                ah n = ar.n(2, fVar);
                if (n.aF == 5) {
                    for (int i = 0; i < n.aJ; i++) {
                        ah ahVar = (ah) n.aE[i];
                        if (ahVar.aF == 2) {
                            hashSet.add(ahVar.aO());
                        }
                    }
                }
            }
            ar.h(V(ar.n(0, fVar), z, hashSet, new HashSet()), fVar);
        } catch (Throwable unused) {
            ar.k(fVar);
        }
    }

    public static ah T(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah bd = ah.bd(fVar);
        if (ahVar.aF == 5) {
            for (long j = 0; j < ahVar.aJ; j++) {
                if (ahVar.aE[(int) j] != ah.aw && (ahVar.Y(Long.valueOf(j)) & 2) == 0) {
                    bd.bM(new ah(j));
                }
            }
        } else {
            int i = 0;
            if (ahVar.aF == 2) {
                String aO = ahVar.aO();
                while (i < aO.length()) {
                    bd.bM(new ah(i + com.pushsdk.a.d));
                    i++;
                }
            } else if (ahVar.aF == 8) {
                if (ahVar.y(fVar).aF != 7 && (ahVar.f().d & 2) == 0) {
                    bd.bM(new ah("prototype"));
                }
            } else if (ahVar.aF == 6) {
                if (ahVar.ar == 19) {
                    int bt = ahVar.K(fVar, "length").bt();
                    while (i < bt) {
                        bd.bM(new ah(i + com.pushsdk.a.d));
                        i++;
                    }
                    return bd;
                } else if (ahVar.ar == 22) {
                    return bd;
                }
            }
        }
        for (Object obj : ahVar.aQ().keySet()) {
            if ((ahVar.Y(obj) & 2) == 0 && (obj instanceof String)) {
                bd.bM(new ah((String) obj));
            }
        }
        return bd;
    }

    private static ah V(ah ahVar, boolean z, Set<String> set, Set<ah> set2) {
        if (set2.contains(ahVar)) {
            return ahVar;
        }
        set2.add(ahVar);
        if (ahVar.aF != 6 && ahVar.aF != 5) {
            return ahVar;
        }
        if (ahVar.aF == 6) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<Object, ah> entry : ahVar.aQ().entrySet()) {
                Object key = entry.getKey();
                ah value = entry.getValue();
                if (key instanceof String) {
                    String str = (String) key;
                    String Q = Q(str);
                    if (!set.contains(str) && z) {
                        value = V(value, true, set, set2);
                    }
                    hashMap.put(Q, value);
                } else {
                    hashMap.put(key, value);
                }
            }
            ah aZ = ah.aZ();
            aZ.f().l(hashMap);
            return aZ;
        } else if (!z) {
            return ahVar;
        } else {
            ah be = ah.be(ahVar.aJ);
            for (int i = 0; i < ahVar.aJ; i++) {
                be.bN(V((ah) ahVar.aE[i], true, set, set2));
            }
            return be;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.xunmeng.el.v8.core.f r9) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.i.c(com.xunmeng.el.v8.core.f):void");
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) == 1) {
            ar.h(ar.n(0, fVar).y(fVar), fVar);
        } else {
            ar.n(0, fVar).bB(ah.aM(ar.n(1, fVar)));
        }
    }

    public static void z(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) == 1) {
            ah n = ar.n(0, fVar);
            n.bF(fVar);
            ar.h(n.I("constructor", ah.bn(), fVar), fVar);
            return;
        }
        ar.n(0, fVar).M("constructor", ah.aM(ar.n(1, fVar)), fVar);
    }

    private static void U(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) throws Exception {
    }

    public static void a() {
    }
}
