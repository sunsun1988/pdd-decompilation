package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.ax) {
            ar.h(bb.e(n, fVar, null), fVar);
        } else if (n.aF == 2) {
            ar.c(com.xunmeng.el.v8.c.g.a(n).length(), fVar);
        } else if (n.aF == 7 && com.xunmeng.pinduoduo.m2.core.a.C()) {
            ar.k(fVar);
        } else {
            ar.h(d(n, fVar), fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ah aM = ah.aM(ar.n(0, fVar));
        ah aM2 = ah.aM(ar.n(1, fVar));
        if (aM.ax) {
            bb.f(aM, aM2, fVar, null);
            ar.h(aM2, fVar);
        } else if (aM.aF == 7 && com.xunmeng.pinduoduo.m2.core.a.C()) {
            ar.h(aM2, fVar);
        } else {
            f(aM, aM2, fVar);
            ar.h(aM2, fVar);
        }
    }

    public static long c(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        int i;
        if (ahVar.aF == 2) {
            i = com.xunmeng.el.v8.c.g.a(ahVar).length();
        } else if (ahVar.aF == 5) {
            if (ahVar.ar == 21) {
                i = ahVar.aJ;
            } else if (ahVar.d()) {
                i = ahVar.aJ;
            } else {
                ah t = ahVar.f().t(ahVar, "length", fVar);
                if (t == null) {
                    return 0L;
                }
                return t.bu();
            }
        } else if (ahVar.aF == 8) {
            if (ahVar.aS()) {
                ah C = ahVar.C("length", null);
                if (C == null) {
                    return 0L;
                }
                return C.bu();
            }
            i = ((ak.a) ahVar.az).f17258a.f - 2;
        } else {
            ah K = ahVar.K(fVar, "length");
            if (K == null) {
                return 0L;
            }
            return K.bu();
        }
        return i;
    }

    public static ah d(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.aF == 2) {
            return new ah(com.xunmeng.el.v8.c.g.a(ahVar).length());
        }
        if (ahVar.aF == 5) {
            if (ahVar.ar == 21) {
                return new ah(ahVar.aJ);
            }
            if (ahVar.d()) {
                return new ah(ahVar.aJ);
            }
            return ahVar.f().t(ahVar, "length", fVar);
        } else if (ahVar.aF == 8) {
            if (ahVar.aS()) {
                return ahVar.C("length", new ah(0L));
            }
            return new ah(((ak.a) ahVar.az).f17258a.f - 2);
        } else {
            return ahVar.K(fVar, "length");
        }
    }

    public static void f(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.aF == 5) {
            long j = a.j(ahVar2, fVar);
            if (!ahVar.P(fVar, false)) {
                return;
            }
            int i = ahVar.aJ;
            long j2 = i;
            if (j < j2) {
                int i2 = i;
                for (int i3 = i - 1; i3 >= j; i3--) {
                    if (ahVar.X(i3 + com.pushsdk.a.d, fVar)) {
                        i2--;
                    } else {
                        ahVar.bO(i2, i);
                        h(ahVar, new ah(i2), fVar);
                        M2Error.f(fVar, 4, "Cannot delete property '" + i3 + "' of [object Array]");
                    }
                }
                ahVar.bO(i2, i);
                h(ahVar, new ah(i2), fVar);
            }
            if (ahVar.d() && j <= a.f17250a) {
                if (j > j2) {
                    ahVar.bK((int) j);
                    while (i < j) {
                        ahVar.bN(ah.aw);
                        i++;
                    }
                    return;
                }
                return;
            }
            ahVar.e(false);
            i(ahVar, new ah(j), fVar);
            return;
        }
        g(ahVar, ah.aM(ahVar2), fVar);
    }

    public static void h(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        ahVar.T("length", ahVar2, null, fVar);
    }

    public static void g(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        h(ahVar, ah.aM(ahVar2), fVar);
    }

    public static void i(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        double doubleValue;
        ahVar.f().p(ahVar, "length", ahVar2, fVar);
        double br = ahVar2.br();
        Iterator<Map.Entry<Object, ah>> it = ahVar.f().m().entrySet().iterator();
        while (it.hasNext()) {
            Object key = it.next().getKey();
            if (key instanceof Number) {
                if (key instanceof Long) {
                    doubleValue = ((Long) key).longValue();
                } else {
                    doubleValue = ((Double) key).doubleValue();
                }
                long f = com.xunmeng.el.v8.c.f.f(doubleValue, -1L);
                if (f >= 0 && f >= br) {
                    it.remove();
                }
            }
            if (key instanceof String) {
                long e = com.xunmeng.el.v8.c.f.e((String) key, -1L);
                if (e >= 0 && e >= br) {
                    it.remove();
                }
            }
        }
    }

    public static void j(ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        long j = a.j(ahVar2, fVar);
        if (!ahVar.P(fVar, true)) {
            return;
        }
        int i = ahVar.aJ;
        long j2 = i;
        if (j < j2) {
            int i2 = i;
            for (long j3 = i - 1; j3 >= j; j3--) {
                if (ahVar.X(Long.valueOf(j3), fVar)) {
                    i2--;
                } else {
                    ahVar.bO(i2, i);
                    h(ahVar, new ah(i2), fVar);
                    M2Error.f(fVar, 4, "Cannot delete property '" + j3 + "' of [object Array]");
                }
            }
            ahVar.bO(i2, i);
            h(ahVar, new ah(i2), fVar);
        }
        if (ahVar.d() && j <= a.f17250a) {
            if (j > j2) {
                ahVar.bK((int) j);
                while (i < j) {
                    ahVar.bN(ah.aw);
                    i++;
                }
                return;
            }
            return;
        }
        ahVar.e(false);
        i(ahVar, new ah(j), fVar);
    }

    public static void a() {
    }
}
