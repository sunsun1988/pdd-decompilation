package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.TC39;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        ar.f(TC39.d(fVar, ar.n(0, fVar)), fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        ar.c(TC39.K(fVar, ar.n(0, fVar)), fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah v = TC39.v(fVar, ar.n(0, fVar));
        if (v == null) {
            ar.k(fVar);
        } else {
            ar.h(v, fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah w = TC39.w(fVar, ar.n(0, fVar));
        if (w == null) {
            ar.k(fVar);
        } else {
            ar.h(w, fVar);
        }
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah w = TC39.w(fVar, ar.n(0, fVar));
        if (w == null) {
            M2Error.e(fVar, "InternalError");
        } else if (w.aF == 3) {
            double d = w.aB;
            if (!Double.isNaN(d) && d != 0.0d && !Double.isInfinite(d)) {
                ar.c(((long) d) & 65535, fVar);
            } else {
                ar.c(0L, fVar);
            }
        } else {
            ar.c(w.aC & 65535, fVar);
        }
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        double d;
        com.xunmeng.pinduoduo.m2.core.ah g = g(fVar, ar.n(0, fVar));
        if ((g.aF == 3 && (Double.isInfinite(g.aB) || Double.isNaN(g.aB) || g.aB == 0.0d)) || (g.aF == 4 && g.aC == 0)) {
            ar.c(0L, fVar);
            return;
        }
        if (g.aF == 3) {
            d = g.aB;
        } else {
            d = g.aC;
        }
        long v = v((long) ((d / Math.abs(d)) * Math.floor(Math.abs(d))), (long) Math.pow(2.0d, 32.0d));
        if (v >= ((long) Math.pow(2.0d, 31.0d))) {
            v -= (long) Math.pow(2.0d, 32.0d);
        }
        ar.c(v, fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        ar.h(j(fVar, ar.n(0, fVar), null), fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah x = x(fVar, ar.n(0, fVar));
        if (x == null) {
            ar.l(fVar);
        } else {
            ar.h(x, fVar);
        }
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah y = TC39.y(fVar, ar.n(0, fVar));
        if (y == null) {
            ar.l(fVar);
        } else {
            ar.h(y, fVar);
        }
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        try {
            ar.h(ar.n(0, fVar), fVar);
        } catch (Exception unused) {
            ar.k(fVar);
        }
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 7 && n.aF != 10) {
            ar.h(n, fVar);
        } else {
            M2Error.f(fVar, 4, "Cannot convert undefined or null to object");
        }
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah x = x(fVar, ar.n(0, fVar));
        if (x == null) {
            M2Error.e(fVar, "'RangeError'");
        } else if (x.aF == 3) {
            if (x.aB == Double.POSITIVE_INFINITY) {
                ar.h(new com.xunmeng.pinduoduo.m2.core.ah(9007199254740991L), fVar);
            } else if (x.aB == Double.NEGATIVE_INFINITY) {
                ar.h(new com.xunmeng.pinduoduo.m2.core.ah(0L), fVar);
            } else {
                M2Error.e(fVar, "'RangeError'");
            }
        } else {
            long j = x.aC;
            if (j <= 0) {
                ar.h(new com.xunmeng.pinduoduo.m2.core.ah(0L), fVar);
            } else {
                ar.h(new com.xunmeng.pinduoduo.m2.core.ah(Math.min(j, 9007199254740991L)), fVar);
            }
        }
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 7) {
            ar.h(new com.xunmeng.pinduoduo.m2.core.ah(0L), fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah x = x(fVar, n);
        if (x != null && x.aF != 3) {
            long j = x.aC;
            if (j < 0) {
                M2Error.e(fVar, "'RangeError'");
                return;
            } else {
                ar.h(new com.xunmeng.pinduoduo.m2.core.ah(j), fVar);
                return;
            }
        }
        M2Error.e(fVar, "'RangeError'");
    }

    private static long v(long j, long j2) {
        long j3 = j % j2;
        if (j3 < 0) {
            return j3 + j2;
        }
        return j3;
    }

    public static com.xunmeng.pinduoduo.m2.core.ah m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.m2.core.ah ahVar2, com.xunmeng.pinduoduo.m2.core.ah... ahVarArr) {
        if (ahVarArr == null) {
            ahVarArr = new com.xunmeng.pinduoduo.m2.core.ah[0];
        }
        if (ahVar.aF != 8) {
            M2Error.f(fVar, 4, "TC39.Call: not callable");
        }
        return fVar.T(ahVar, ahVarArr, ahVar2);
    }

    public static com.xunmeng.pinduoduo.m2.core.ah g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        com.xunmeng.pinduoduo.m2.core.ah w = TC39.w(fVar, ahVar);
        if (w == null) {
            return com.xunmeng.pinduoduo.m2.core.ah.bk();
        }
        return w;
    }

    public static com.xunmeng.pinduoduo.m2.core.ah j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, TC39.PreferredType preferredType) {
        String str;
        if (!ahVar.bC()) {
            return ahVar;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = n(fVar, ahVar, fVar.i.x().K(fVar, "toPrimitive"));
        if (n.aF != 7) {
            if (preferredType == null) {
                str = "default";
            } else if (preferredType == TC39.PreferredType.string) {
                str = "string";
            } else {
                str = "number";
            }
            com.xunmeng.pinduoduo.m2.core.ah m = m(fVar, n, ahVar, new com.xunmeng.pinduoduo.m2.core.ah(str));
            if (m != null && (m.bC() || m.aF == 11)) {
                M2Error.f(fVar, 4, "ToPrimitive: TO_PRIMITIVE function return non-primitive");
            } else {
                return m;
            }
        }
        if (preferredType == null) {
            preferredType = TC39.PreferredType.number;
        }
        return l(fVar, ahVar, preferredType);
    }

    public static com.xunmeng.pinduoduo.m2.core.ah k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.m2.core.ah ahVar2) {
        com.xunmeng.pinduoduo.m2.core.ah A = ahVar.A(fVar, ahVar2);
        if (A == null) {
            return com.xunmeng.pinduoduo.m2.core.ah.bk();
        }
        return A;
    }

    public static com.xunmeng.pinduoduo.m2.core.ah l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, TC39.PreferredType preferredType) {
        ahVar.bF(fVar);
        for (String str : preferredType == TC39.PreferredType.string ? new String[]{"toString", "valueOf"} : new String[]{"valueOf", "toString"}) {
            com.xunmeng.pinduoduo.m2.core.ah k = k(fVar, ahVar, new com.xunmeng.pinduoduo.m2.core.ah(str));
            if (k.aF == 8) {
                com.xunmeng.pinduoduo.m2.core.ah m = m(fVar, k, ahVar, new com.xunmeng.pinduoduo.m2.core.ah[0]);
                if (!m.bC()) {
                    return m;
                }
            }
        }
        if (preferredType == TC39.PreferredType.string) {
            return new com.xunmeng.pinduoduo.m2.core.ah("[object " + w(fVar, ahVar) + "]");
        }
        return new com.xunmeng.pinduoduo.m2.core.ah(Double.NaN);
    }

    public static com.xunmeng.pinduoduo.m2.core.ah n(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.m2.core.ah ahVar2) {
        com.xunmeng.pinduoduo.m2.core.ah o = o(fVar, ahVar, ahVar2);
        if (o.aF != 7 && o.aF != 10) {
            if (o.aF != 8) {
                M2Error.f(fVar, 4, "GetMethod: func is not callable");
            }
            return o;
        }
        return com.xunmeng.pinduoduo.m2.core.ah.bk();
    }

    public static com.xunmeng.pinduoduo.m2.core.ah o(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.m2.core.ah ahVar2) {
        com.xunmeng.pinduoduo.m2.core.ah A = ahVar.A(fVar, ahVar2);
        if (A == null) {
            return com.xunmeng.pinduoduo.m2.core.ah.bk();
        }
        return A;
    }

    private static String w(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (ahVar.D()) {
            return "Array";
        }
        if (ahVar.aF == 8) {
            return "Function";
        }
        if (ahVar.aF != 10 && ah.e(fVar, ahVar)) {
            return "RegExp";
        }
        if (ahVar.aF != 9 || !(ahVar.az instanceof com.xunmeng.el.v8.function.b)) {
            if (ahVar.bC() && ahVar.K(fVar, "[[DateValue]]") != null) {
                return "Date";
            }
            if (ahVar.aF == 6 && ahVar.ar == 16) {
                return "Error";
            }
            return "Object";
        }
        return "Date";
    }

    private static com.xunmeng.pinduoduo.m2.core.ah x(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        com.xunmeng.pinduoduo.m2.core.ah w = TC39.w(fVar, ahVar);
        if (w == null) {
            return null;
        }
        if (w.aF == 3) {
            double d = w.aB;
            if (!Double.isNaN(d) && d != 0.0d) {
                if (d == Double.POSITIVE_INFINITY) {
                    return w;
                }
                if (d == Double.NEGATIVE_INFINITY) {
                    return w;
                }
                long floor = (long) Math.floor(Math.abs(d));
                if (d < 0.0d) {
                    return new com.xunmeng.pinduoduo.m2.core.ah(-floor);
                }
                return new com.xunmeng.pinduoduo.m2.core.ah(floor);
            }
            return new com.xunmeng.pinduoduo.m2.core.ah(0L);
        }
        return w;
    }

    public static void a() {
    }
}
