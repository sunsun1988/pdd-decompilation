package com.xunmeng.pinduoduo.m2.core;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bb {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f17264a;
        public ah b;
        public ah c;
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        if (n.aF == 1 || n.aF == 4 || n.aF == 3 || n.aF == 10 || n.aF == 2 || n.aF == 11 || n.aF == 7 || n2.aF == 1 || n2.aF == 4 || n2.aF == 3 || n2.aF == 10 || n2.aF == 2 || n2.aF == 11 || n2.aF == 7) {
            M2Error.f(fVar, 4, "Cannot create proxy with a non-object as target or handler");
        }
        ar.h(E(n, n2, fVar), fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ah E = E(ar.n(0, fVar), ar.n(1, fVar), fVar);
        ah aX = ah.aX(11, com.pushsdk.a.d, 1, E, fVar.i.s(), 0);
        ah bb = ah.bb(fVar);
        bb.N("proxy", E);
        bb.N("revoke", aX);
        ar.h(bb, fVar);
    }

    public static void l(ah ahVar, com.xunmeng.el.v8.core.f fVar, int i, Object obj) {
        ah ahVar2;
        if (i != 0) {
            if (i == 1) {
                ar.n(0, fVar);
                ((b) ((ah) obj).ay.az).c = true;
                ar.k(fVar);
                return;
            }
            return;
        }
        if (ahVar.aF != 8) {
            M2Error.f(fVar, 4, "call on not a function");
        }
        int m = ar.m(fVar);
        if (m > 0) {
            ahVar2 = ar.n(1, fVar);
        } else {
            ahVar2 = new ah();
        }
        int i2 = m - 1;
        ah[] ahVarArr = new ah[Math.max(i2, 0)];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            ahVarArr[i3] = ar.n(i4, fVar);
            i3 = i4;
        }
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar4.L("apply", ah.aw, fVar);
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ar.h(fVar.T(L, new ah[]{ahVar3, ahVar2, ah.bg(ahVarArr, fVar)}, ahVar4), fVar);
                return;
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'apply' of object '#<Object>' is not a function", L.toString()));
                return;
            }
        }
        ar.h(fVar.T(ahVar3, ahVarArr, ahVar2), fVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public ah f17265a;
        public ah b;
        public boolean c = false;

        public b(ah ahVar, ah ahVar2) {
            this.f17265a = ahVar;
            this.b = ahVar2;
        }
    }

    public static a A(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return L(ahVar, ahVar2, ahVar3, fVar);
        }
        if (ahVar.f17245a != null && ahVar.f17245a.ax) {
            return L(ahVar, ahVar2, ahVar3, fVar);
        }
        a aVar = new a();
        aVar.c = ahVar;
        return aVar;
    }

    public static a B(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return M(ahVar, ahVar2, ahVar3, fVar);
        }
        if (ahVar.f17245a != null && ahVar.f17245a.ax) {
            return M(ahVar, ahVar2, ahVar3, fVar);
        }
        a aVar = new a();
        aVar.c = ahVar;
        return aVar;
    }

    public static ah C(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar, ah ahVar4) {
        ah ahVar5 = ((b) ahVar.ay.az).f17265a;
        ah ahVar6 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar6.L("defineProperty", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (!D(ahVar5, fVar)) {
                M2Error.f(fVar, 4, "TypeError:  the proxy target is extensible in defineProperty");
            }
            if (L.aF == 8) {
                boolean z = false;
                ah T = fVar.T(L, new ah[]{ahVar5, ahVar2, ahVar3}, ahVar6);
                if (T.bq()) {
                    if (ahVar5.aF == 5) {
                        z = true;
                    }
                    ahVar5.l(fVar, BaseTValue.o(ahVar2, fVar, z), ahVar5, ahVar3);
                }
                return T;
            }
            M2Error.f(fVar, 4, "handler defineProperty is not a function");
            return null;
        } else if (!ahVar5.ax) {
            ahVar5.n(ahVar2, ahVar3, fVar);
            return null;
        } else {
            return C(ahVar5, ahVar2, ahVar3, fVar, ahVar4);
        }
    }

    private static boolean D(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return a(ahVar, fVar, null);
        }
        return ahVar.c();
    }

    private static ah E(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar3 = new ah();
        ahVar3.aF = ahVar.aF;
        ahVar3.f17245a = ahVar.f17245a;
        ahVar3.ax = true;
        ahVar3.ay = new ah(new b(ah.aM(ahVar), ah.aM(ahVar2)));
        return ahVar3;
    }

    private static boolean G(ah ahVar) {
        int i = ahVar.aJ;
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < i; i4++) {
                if (ahVar.aE[i2].equals(ahVar.aE[i4])) {
                    return false;
                }
            }
            i2 = i3;
        }
        return true;
    }

    private static boolean H(ah ahVar, ah ahVar2) {
        if (ahVar.aJ < ahVar2.aJ) {
            return false;
        }
        for (int i = 0; i < ahVar2.aJ; i++) {
            for (int i2 = 0; i2 < ahVar.aJ && !ahVar.aE[i2].equals(ahVar2.aE[i]); i2++) {
                if (i2 == ahVar.aJ - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    private static a I(ah ahVar, ah ahVar2, ah ahVar3, ah ahVar4, com.xunmeng.el.v8.core.f fVar) {
        a aVar = new a();
        ah ahVar5 = ((b) ahVar.ay.az).f17265a;
        ah ahVar6 = ((b) ahVar.ay.az).b;
        ah L = ahVar6.L("set", ah.aw, fVar);
        aVar.c = ahVar5;
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            aVar.f17264a = true;
            if (L.aF == 8) {
                aVar.b = new ah(fVar.T(L, new ah[]{ahVar5, ahVar2, ahVar3, ahVar4}, ahVar6).bq());
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'has' of object '#<Object>' is not a function", L.toString()));
            }
        } else if (ahVar5.ax) {
            return I(ahVar5, ahVar2, ahVar3, ahVar4, fVar);
        }
        return aVar;
    }

    private static a J(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        a aVar = new a();
        ah ahVar2 = ((b) ahVar.ay.az).f17265a;
        ah ahVar3 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar3.L("isExtensible", ah.aw, fVar);
        aVar.c = ahVar2;
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            aVar.f17264a = true;
            if (L.aF == 8) {
                aVar.b = new ah(fVar.T(L, new ah[]{ahVar2}, ahVar3).bq());
                if (ahVar2.f().h != aVar.b.aA) {
                    M2Error.f(fVar, 4, "'isExtensible' on proxy: trap result does not reflect extensibility of proxy target");
                }
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'deleteProperty' of object '#<Object>' is not a function", L.toString()));
            }
        } else if (ahVar2.ax) {
            return J(ahVar2, fVar);
        }
        return aVar;
    }

    private static a K(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        a aVar = new a();
        ah ahVar2 = ((b) ahVar.ay.az).f17265a;
        ah ahVar3 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar3.L("preventExtensions", ah.aw, fVar);
        aVar.c = ahVar2;
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            aVar.f17264a = true;
            if (L.aF == 8) {
                aVar.b = new ah(fVar.T(L, new ah[]{ahVar2}, ahVar3).bq());
                if (ahVar2.f().h && aVar.b.aA) {
                    M2Error.f(fVar, 4, "'preventExtensions' on proxy: trap returned truish but the proxy target is extensible");
                }
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'preventExtensions' of object '#<Object>' is not a function", L.toString()));
            }
        } else if (ahVar2.ax) {
            return J(ahVar2, fVar);
        }
        return aVar;
    }

    private static a L(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
        a aVar = new a();
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar5.L("construct", ah.aw, fVar);
        aVar.c = ahVar4;
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            aVar.f17264a = true;
            if (L.aF == 8) {
                aVar.b = fVar.T(L, new ah[]{ahVar4, ahVar2, ahVar3}, ahVar5);
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'construct' of object '#<Object>' is not a function", L.toString()));
            }
        } else if (ahVar4.ax) {
            return L(ahVar4, ahVar2, ahVar3, fVar);
        }
        return aVar;
    }

    private static a M(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
        ah L;
        ah K;
        a aVar = new a();
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L2 = ahVar5.L("defineProperty", ah.aw, fVar);
        aVar.c = ahVar4;
        if (L2 != ah.aw && L2.aF != 10 && L2.aF != 7) {
            aVar.f17264a = true;
            if (L2.aF == 8) {
                aVar.b = new ah(fVar.T(L2, new ah[]{ahVar4, ahVar2, ahVar3}, ahVar5).bq());
                if (aVar.b.aA && (L = ahVar3.L("configurable", null, fVar)) != null && L.aF == 1 && !L.aA && (K = com.xunmeng.pinduoduo.m2.core.a.i.C(fVar, ahVar4, ahVar2).K(fVar, "configurable")) != null && K.aF == 1 && K.aA) {
                    M2Error.f(fVar, 4, String.format("'defineProperty' on proxy: trap returned truish for defining non-configurable property '%s' which is either non-existent or configurable in the proxy target", ahVar2.toString()));
                }
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'defineProperty' of object '#<Object>' is not a function", L2.toString()));
            }
        } else if (ahVar4.ax) {
            return M(ahVar4, ahVar2, ahVar3, fVar);
        }
        return aVar;
    }

    public static boolean a(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("isExtensible", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah T = fVar.T(L, new ah[]{ahVar3}, ahVar4);
                if (!ahVar3.ax ? ahVar3.f().h != T.bq() : a(ahVar3, fVar, null)) {
                    M2Error.f(fVar, 4, "'isExtensible' on proxy: trap result does not reflect extensibility of proxy target");
                }
                return T.bq();
            }
            M2Error.f(fVar, 4, "handler isExtensible is not a function");
            return ahVar.f().h;
        } else if (!ahVar3.ax) {
            return ahVar3.f().h;
        } else {
            return a(ahVar3, fVar, ahVar2);
        }
    }

    public static ah b(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("preventExtensions", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                if (!fVar.T(L, new ah[]{ahVar3}, ahVar4).bq()) {
                    M2Error.f(fVar, 4, "TypeError: 'preventExtensions' on proxy: trap returned falsish");
                }
                if (D(ahVar3, fVar)) {
                    M2Error.f(fVar, 4, "TypeError:  trap returned truish but the proxy target is extensible");
                }
                return null;
            }
            M2Error.f(fVar, 4, "handler preventExtensions is not a function");
            return null;
        } else if (!ahVar3.ax) {
            try {
                ahVar3.f().h = false;
                return null;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        } else {
            return b(ahVar3, fVar, ahVar2);
        }
    }

    public static ah c(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar, ah ahVar3, boolean z) {
        ah ahVar4;
        ah ahVar5 = ((b) ahVar.ay.az).f17265a;
        ah ahVar6 = ((b) ahVar.ay.az).b;
        ah L = ahVar6.L("setPrototypeOf", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                if (!fVar.T(L, new ah[]{ahVar5, ahVar2}, ahVar6).bq()) {
                    if (z) {
                        M2Error.f(fVar, 4, "'setPrototypeOf' on proxy: trap returned falsish ");
                    } else {
                        return ah.bp();
                    }
                }
                if (!D(ahVar5, fVar)) {
                    if (ahVar5.ax) {
                        ahVar4 = d(ahVar5, fVar, null);
                    } else {
                        ahVar4 = ahVar5.f17245a;
                    }
                    if (!ahVar2.equals(ahVar4)) {
                        M2Error.f(fVar, 4, "如果 target 不可扩展，原型参数必须与 Object.getPrototypeOf(target) 的值相同。");
                    }
                }
                return ah.bo();
            }
            M2Error.f(fVar, 4, "handler setPrototypeOf is not a function");
            return null;
        } else if (!ahVar5.ax) {
            if (!ahVar5.c()) {
                M2Error.f(fVar, 4, "target is not extensible at Function.setPrototypeOf");
            }
            ahVar5.f17245a = ah.aM(ahVar2);
            return ah.bk();
        } else {
            return c(ahVar5, ahVar2, fVar, ahVar3, z);
        }
    }

    public static ah d(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("getPrototypeOf", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah T = fVar.T(L, new ah[]{ahVar3}, ahVar4);
                if (T.aF == 1 || T.aF == 2 || T.aF == 4 || T.aF == 3 || T.aF == 11 || T.aF == 7) {
                    M2Error.f(fVar, 4, "'getPrototypeOf' on proxy: trap returned neither object nor null");
                }
                if (!ahVar3.f().h && T != ahVar3.f17245a) {
                    M2Error.f(fVar, 4, "'getPrototypeOf' on proxy: proxy target is non-extensible but the trap did not return its actual prototype");
                }
                return T;
            }
            M2Error.f(fVar, 4, "handler getPrototypeOf is not a function");
            return null;
        } else if (!ahVar3.ax) {
            if (ahVar3.f17245a == null) {
                return ah.bm();
            }
            return ahVar3.f17245a;
        } else {
            return d(ahVar3, fVar, ahVar2);
        }
    }

    public static ah e(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("get", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                return fVar.T(L, new ah[]{ahVar3, new ah("length"), ahVar}, ahVar4);
            }
            M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'get' of object '#<Object>' is not a function", L.toString()));
            return ah.bk();
        } else if (!ahVar3.ax) {
            if (ahVar3.aF == 2) {
                return new ah(com.xunmeng.el.v8.c.g.a(ahVar3).length());
            }
            return com.xunmeng.pinduoduo.m2.core.a.e.d(ahVar3, fVar);
        } else {
            return e(ahVar3, fVar, ahVar2);
        }
    }

    public static void f(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar, ah ahVar3) {
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        ah L = ahVar5.L("set", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                fVar.T(L, new ah[]{ahVar4, new ah("length"), ahVar2}, ahVar5);
                return;
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'set' of object '#<Object>' is not a function", L.toString()));
                return;
            }
        }
        ah C = z(ahVar, new ah("length"), fVar, ahVar5).C("writable", null);
        if (C != null && !C.bq()) {
            M2Error.f(fVar, 4, "attr is not writable");
        }
        ah L2 = ahVar5.L("defineProperty", null, fVar);
        if (L2 != null) {
            ah aZ = ah.aZ();
            aZ.N("value", ahVar2);
            aZ.N("enumerable", ah.bo());
            aZ.N("writable", ah.bo());
            aZ.N("configurable", ah.bo());
            fVar.T(L2, new ah[]{ahVar4, new ah("length"), aZ}, ahVar5);
        } else if (!ahVar4.ax) {
            com.xunmeng.pinduoduo.m2.core.a.e.f(ahVar4, ahVar2, fVar);
        } else {
            f(ahVar4, ahVar2, fVar, ahVar3);
        }
    }

    public static void g(ah ahVar, Object obj, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar, ah ahVar4) {
        ah ahVar5;
        ah ahVar6 = ((b) ahVar.ay.az).f17265a;
        ah ahVar7 = ((b) ahVar.ay.az).b;
        ah L = ahVar7.L("set", null, fVar);
        if (obj instanceof ah) {
            ahVar5 = (ah) obj;
        } else if (obj instanceof String) {
            ahVar5 = new ah((String) obj);
        } else {
            ahVar5 = new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj);
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                fVar.T(L, new ah[]{ahVar6, ahVar5, ahVar2, ahVar3}, ahVar7);
                return;
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'set' of object '#<Object>' is not a function", L.toString()));
                return;
            }
        }
        ah C = z(ahVar, ahVar5, fVar, ahVar7).C("writable", null);
        if (C != null && !C.bq()) {
            M2Error.f(fVar, 4, "attr is not writable");
        }
        ah L2 = ahVar7.L("defineProperty", null, fVar);
        if (L2 != null) {
            ah aZ = ah.aZ();
            aZ.N("value", ahVar2);
            aZ.N("enumerable", ah.bo());
            aZ.N("writable", ah.bo());
            aZ.N("configurable", ah.bo());
            fVar.T(L2, new ah[]{ahVar6, ahVar5, aZ}, ahVar7);
        } else if (!ahVar6.ax) {
            ahVar6.Q(obj, ahVar2, ahVar4, fVar);
        } else {
            g(ahVar6, obj, ahVar2, ahVar3, fVar, ahVar4);
        }
    }

    public static ah h(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar, ah ahVar3) {
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        ah L = ahVar5.L("deleteProperty", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah ahVar6 = ahVar4;
                while (ahVar6.ax) {
                    ahVar6 = ((b) ahVar.ay.az).f17265a;
                }
                if (ahVar6.z(ahVar2, fVar)) {
                    if (fVar.T(L, new ah[]{ahVar4, ahVar2}, ahVar5).bq()) {
                        if (!D(ahVar4, fVar)) {
                            M2Error.f(fVar, 4, "'deleteProperty' on proxy: trap returned truish for property 'prop' but the proxy target is non-extensible");
                        }
                        if ((ahVar6.Z(ahVar2) & 4) != 0) {
                            M2Error.f(fVar, 4, "'deleteProperty' on proxy: trap returned truish for property 'prop'  which is non-configurable in the proxy target");
                        }
                        return ah.bo();
                    }
                    return ah.bp();
                } else if (fVar.T(L, new ah[]{ahVar4, ahVar2}, ahVar5).bq()) {
                    return ah.bo();
                } else {
                    return ah.bp();
                }
            }
            M2Error.f(fVar, 4, "handler delete is not a function");
            return ah.bo();
        } else if (!ahVar4.ax) {
            if (ahVar4.X(ahVar2, fVar)) {
                return ah.bo();
            }
            return ah.bp();
        } else {
            return h(ahVar4, ahVar2, fVar, ahVar3);
        }
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ak.a aVar = new ak.a();
        ahVar.az = aVar;
        aVar.c = true;
        aVar.d = 11;
        aVar.e = "Proxy";
        ahVar.aF = 8;
        ahVar.f17245a = fVar.i.s();
        ar.h(ahVar, fVar);
    }

    public static ah m(ah ahVar, ah[] ahVarArr, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar4.L("apply", ah.aw, fVar);
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                return fVar.T(L, new ah[]{ahVar3, ahVar2, ah.bg(ahVarArr, fVar)}, ahVar4);
            }
            M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'apply' of object '#<Object>' is not a function", L.toString()));
            throw new IllegalStateException("never arrive here");
        }
        return fVar.T(ahVar3, ahVarArr, ahVar2);
    }

    public static a n(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return o(ahVar, ahVar2, fVar);
        }
        if (ahVar.f17245a != null && ahVar.f17245a.ax) {
            return o(ahVar.f17245a, ahVar2, fVar);
        }
        a aVar = new a();
        aVar.c = ahVar;
        return aVar;
    }

    public static a o(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        a aVar = new a();
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        ah L = ahVar4.L("has", ah.aw, fVar);
        aVar.c = ahVar3;
        if (L != ah.aw && L.aF != 10 && L.aF != 7) {
            aVar.f17264a = true;
            if (L.aF == 8) {
                aVar.b = new ah(fVar.T(L, new ah[]{ahVar3, ahVar2}, ahVar4).bq());
                if (ahVar3.L(ahVar2, ah.aw, fVar) != ah.aw && (!ahVar3.f().h || !F(ahVar3, ahVar2, fVar))) {
                    M2Error.f(fVar, 4, "proxy target is not extensible");
                }
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'has' of object '#<Object>' is not a function", L.toString()));
            }
        } else if (ahVar3.ax) {
            return o(ahVar3, ahVar2, fVar);
        }
        return aVar;
    }

    public static ah p(ah ahVar) {
        ah ahVar2 = ((b) ahVar.ay.az).f17265a;
        if (ahVar2.ax) {
            return p(ahVar2);
        }
        return ahVar2;
    }

    public static boolean q(ah ahVar, ah ahVar2, ah[] ahVarArr, com.xunmeng.el.v8.core.f fVar, ah ahVar3) {
        boolean z;
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        ah L = ahVar5.L("get", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ahVarArr[0] = ah.aM(fVar.T(L, new ah[]{ahVar4, ahVar2, ahVar}, ahVar5));
            } else {
                M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'has' of object '#<Object>' is not a function", L.toString()));
            }
            return true;
        } else if (!ahVar4.ax) {
            if (ahVar3 != null) {
                ahVar = ahVar3;
            }
            if (ahVar4.aF == 5) {
                z = true;
            } else {
                z = false;
            }
            ahVarArr[0] = ah.aM(ahVar4.E(fVar, BaseTValue.o(ahVar2, fVar, z), ah.at, ahVar));
            return true;
        } else {
            return q(ahVar4, ahVar2, ahVarArr, fVar, ahVar3);
        }
    }

    public static boolean r(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (!ahVar.ax && (ahVar.f17245a == null || !ahVar.f17245a.ax)) {
            return false;
        }
        return true;
    }

    public static ah s(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("ownKeys", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah T = fVar.T(L, new ah[]{ahVar3}, ahVar4);
                if (T.aF != 5) {
                    M2Error.f(fVar, 4, " CreateListFromArrayLike called on non-object");
                } else {
                    for (int i = 0; i < T.aJ; i++) {
                        int i2 = ((ah) T.aE[i]).aF;
                        if (i2 != 2 && i2 != 11) {
                            M2Error.f(fVar, 4, " is not a valid property name");
                        }
                    }
                }
                return T;
            }
            M2Error.f(fVar, 4, "handler ownKeys is not a function");
            return null;
        } else if (!ahVar3.ax) {
            try {
                return bc.m(fVar, ahVar3);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        } else {
            return s(ahVar3, fVar, ahVar2);
        }
    }

    public static ah t(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah bd;
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("ownKeys", null, fVar);
        int i = 0;
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                return fVar.T(L, new ah[]{ahVar3}, ahVar4);
            }
            M2Error.f(fVar, 4, "handler ownKeys is not a function");
            return null;
        } else if (!ahVar3.ax) {
            try {
                if (ahVar3.aF == 7 || ahVar3.aF == 10) {
                    M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
                }
                if (ahVar3.aF == 5) {
                    bd = ah.bd(fVar);
                    while (i < ahVar3.aJ) {
                        bd.bM(new ah(i));
                        i++;
                    }
                    if (ahVar3.d()) {
                        bd.bM(new ah("length"));
                    } else {
                        for (Object obj : ahVar3.aQ().keySet()) {
                            if (!(obj instanceof com.xunmeng.pinduoduo.m2.m2function.i)) {
                                bd.bM(new ah((String) obj));
                            }
                        }
                    }
                } else if (ahVar3.ar == 19) {
                    ah bd2 = ah.bd(fVar);
                    int length = ahVar3.aP().get("[[StringData]]").aD.length();
                    while (i < length) {
                        bd2.bM(new ah(i + com.pushsdk.a.d));
                        i++;
                    }
                    for (Object obj2 : ahVar3.aQ().keySet()) {
                        if (!(obj2 instanceof com.xunmeng.pinduoduo.m2.m2function.i) && !obj2.equals("[[StringData]]")) {
                            bd2.bM(new ah((String) obj2));
                        }
                    }
                    return bd2;
                } else {
                    bd = ah.bd(fVar);
                    for (Object obj3 : ahVar3.aQ().keySet()) {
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
                return bd;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        } else {
            return s(ahVar3, fVar, ahVar2);
        }
    }

    public static ah u(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("ownKeys", null, fVar);
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                return fVar.T(L, new ah[]{ahVar3}, ahVar4);
            }
            M2Error.f(fVar, 4, "handler ownKeys is not a function");
            return null;
        } else if (!ahVar3.ax) {
            try {
                ah bd = ah.bd(fVar);
                for (Object obj : ahVar3.aQ().keySet()) {
                    if (obj instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                        bd.bM(new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj));
                    }
                }
                return bd;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        } else {
            return s(ahVar3, fVar, ahVar2);
        }
    }

    public static ah v(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("ownKeys", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        int i = 0;
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah T = fVar.T(L, new ah[]{ahVar3}, ahVar4);
                if (T.aF != 5) {
                    M2Error.f(fVar, 4, " CreateListFromArrayLike called on non-object");
                } else {
                    for (int i2 = 0; i2 < T.aJ; i2++) {
                        int i3 = ((ah) T.aE[i2]).aF;
                        if (i3 != 2 && i3 != 11) {
                            M2Error.f(fVar, 4, " is not a valid property name");
                        }
                    }
                    ah ahVar5 = ahVar3;
                    while (ahVar5.ax) {
                        ahVar5 = ((b) ahVar5.ay.az).f17265a;
                    }
                    if (!ahVar3.c()) {
                        ah T2 = com.xunmeng.pinduoduo.m2.core.a.i.T(ahVar5, fVar);
                        if (!H(T, T2)) {
                            M2Error.f(fVar, 4, "proxy keys error");
                        }
                        return T2;
                    }
                    if (!G(T)) {
                        M2Error.f(fVar, 4, "dupilicate keys");
                    }
                    ah bd = ah.bd(fVar);
                    while (i < T.aJ) {
                        if ((ahVar5.Z((ah) T.aE[i]) & 2) == 0) {
                            bd.bM(T.aE[i]);
                        }
                        i++;
                    }
                    return bd;
                }
            } else {
                M2Error.f(fVar, 4, "handler ownKeys is not a function");
            }
            return null;
        } else if (!ahVar3.ax) {
            try {
                if (ahVar3.aF == 10 || ahVar3.aF == 7) {
                    M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
                }
                ah bd2 = ah.bd(fVar);
                if (ahVar3.aF == 5) {
                    for (long j = 0; j < ahVar3.aJ; j++) {
                        if (ahVar3.aE[(int) j] != ah.aw && (ahVar3.Y(Long.valueOf(j)) & 2) == 0) {
                            bd2.bM(new ah(j));
                        }
                    }
                } else if (ahVar3.aF == 2) {
                    String aO = ahVar3.aO();
                    while (i < aO.length()) {
                        bd2.bM(new ah(i + com.pushsdk.a.d));
                        i++;
                    }
                } else if (ahVar3.aF == 8) {
                    if (ahVar3.y(fVar).aF != 7 && (ahVar3.f().d & 2) == 0) {
                        bd2.bM(new ah("prototype"));
                    }
                } else if (ahVar3.aF == 6) {
                    if (ahVar3.ar == 19) {
                        int bt = ahVar3.K(fVar, "length").bt();
                        while (i < bt) {
                            bd2.bM(new ah(i + com.pushsdk.a.d));
                            i++;
                        }
                        return bd2;
                    } else if (ahVar3.ar == 22) {
                        return bd2;
                    }
                }
                for (Object obj : ahVar3.aQ().keySet()) {
                    if ((ahVar3.Y(obj) & 2) == 0) {
                        if (obj instanceof String) {
                            bd2.bM(new ah((String) obj));
                        } else if (obj instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                            bd2.bM(new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj));
                        } else if (obj instanceof Number) {
                            if (obj instanceof Long) {
                                bd2.bM(new ah(((Long) obj).longValue()));
                            } else {
                                bd2.bM(new ah(((Double) obj).doubleValue()));
                            }
                        }
                    }
                }
                return bd2;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        } else {
            return s(ahVar3, fVar, ahVar2);
        }
    }

    public static a w(ah ahVar, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return I(ahVar, ahVar2, ahVar3, ahVar, fVar);
        }
        if (ahVar.f17245a != null && ahVar.f17245a.ax) {
            return I(ahVar.f17245a, ahVar2, ahVar3, ahVar, fVar);
        }
        a aVar = new a();
        aVar.c = ahVar;
        return aVar;
    }

    public static a x(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            return K(ahVar, fVar);
        }
        if (ahVar.f17245a != null && ahVar.f17245a.ax) {
            return K(ahVar, fVar);
        }
        a aVar = new a();
        aVar.c = ahVar;
        return aVar;
    }

    public static ah y(ah ahVar, com.xunmeng.el.v8.core.f fVar, ah ahVar2) {
        ah ahVar3 = ((b) ahVar.ay.az).f17265a;
        ah ahVar4 = ((b) ahVar.ay.az).b;
        ah L = ahVar4.L("getOwnPropertyDescriptor", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                ah m = bc.m(fVar, ahVar);
                ah aZ = ah.aZ();
                for (int i = 0; i < m.aJ; i++) {
                    aZ.M(m.aE[i], z(ahVar, (ah) m.aE[i], fVar, ahVar4), fVar);
                }
                return aZ;
            }
            M2Error.f(fVar, 4, "handler getOwnPropertyDescriptor is not a function");
            return null;
        } else if (!ahVar3.ax) {
            return com.xunmeng.pinduoduo.m2.core.a.i.E(ahVar3, fVar);
        } else {
            return y(ahVar3, fVar, ahVar2);
        }
    }

    public static ah z(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar, ah ahVar3) {
        ah ahVar4 = ((b) ahVar.ay.az).f17265a;
        ah ahVar5 = ((b) ahVar.ay.az).b;
        ah L = ahVar5.L("getOwnPropertyDescriptor", null, fVar);
        if (((b) ahVar.ay.az).c) {
            M2Error.f(fVar, 4, "proxy has been revoked");
        }
        if (L != null && L.aF != 10 && L.aF != 7) {
            if (L.aF == 8) {
                if (!ahVar4.f().h) {
                    M2Error.f(fVar, 4, "'preventExtensions' on proxy: trap returned truish but the proxy target is extensible");
                }
                if (!com.xunmeng.pinduoduo.m2.core.a.i.C(fVar, ahVar, ahVar2).C("configurable", ah.bo()).bq()) {
                    M2Error.f(fVar, 4, "如果属性作为目标对象的不可配置的属性存在，则该属性无法报告为不存在。");
                }
                ah T = fVar.T(L, new ah[]{ahVar4, ahVar2}, ahVar5);
                if (T.aF != 6 && T.aF != 7) {
                    M2Error.f(fVar, 4, "'getOwnPropertyDescriptor' on proxy: trap returned neither object");
                }
                return T;
            }
            M2Error.f(fVar, 4, "handler getOwnPropertyDescriptor is not a function");
            return null;
        } else if (!ahVar4.ax) {
            return com.xunmeng.pinduoduo.m2.core.a.i.C(fVar, ahVar4, ahVar2);
        } else {
            return z(ahVar4, ahVar2, fVar, ahVar3);
        }
    }

    private static boolean F(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        ah C = com.xunmeng.pinduoduo.m2.core.a.i.C(fVar, ahVar, ahVar2);
        if (C != null) {
            return C.I("configurable", null, fVar).bq();
        }
        return true;
    }
}
