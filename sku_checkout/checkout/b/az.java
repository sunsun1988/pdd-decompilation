package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.couponnew.UsePlatformPromotionRequest;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionVo;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionsVo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class az {
    public static UsePlatformPromotionRequest g(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2;
        if (bVar == null || (aVar = bVar.q) == null || (bVar2 = aVar.f21279a) == null) {
            return null;
        }
        UsePlatformPromotionRequest usePlatformPromotionRequest = new UsePlatformPromotionRequest();
        if (bVar2.c) {
            return null;
        }
        if (bVar2.b) {
            usePlatformPromotionRequest.setNotUse(true);
            usePlatformPromotionRequest.setPromotionIdentityVo(bVar2.f);
        } else {
            usePlatformPromotionRequest.setNotUse(false);
            usePlatformPromotionRequest.setPromotionIdentityVo(bVar2.f);
        }
        return usePlatformPromotionRequest;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a a(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (bVar != null && bVar.m != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a();
            aVar.f21279a = c(bVar, bVar.m);
            return aVar;
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar) {
        if (bVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a a2 = a(bVar);
        if (a2 != null && aVar != null) {
            a2.b = aVar.b;
            a2.d = aVar.d;
            a2.c = aVar.c;
        }
        return a2;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b();
        i(bVar2, aVar);
        j(bVar, aVar, bVar2);
        h(bVar2, aVar);
        bVar2.o(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.U(aVar));
        bVar2.q(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.V(aVar));
        g.M(bVar);
        bVar2.g = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Z(aVar);
        bVar2.A(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aa(aVar));
        bVar2.r(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.X(aVar));
        return bVar2;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q d(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar, boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q qVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q();
        if (z) {
            qVar.b(f(bVar));
            qVar.f21522a = g(bVar);
        }
        k(bVar, qVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074W6\u0005\u0007%s", "0", JSONFormatUtils.toJson(qVar));
        return qVar;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar, boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q qVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q();
        if (z) {
            qVar.b(f(bVar));
            qVar.f21522a = g(bVar);
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ba.f21106a).h(bb.f21107a).j(null);
        if (num != null) {
            qVar.c = num;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wz\u0005\u0007%s", "0", JSONFormatUtils.toJson(qVar));
        return qVar;
    }

    public static List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.r> f(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2;
        ArrayList arrayList = new ArrayList();
        if (bVar != null && (aVar = bVar.q) != null && (bVar2 = aVar.f21279a) != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.r rVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.r();
            if (bVar2.v()) {
                return arrayList;
            }
            rVar.f21527a = bVar2.t();
            if (bVar2.f21288a) {
                rVar.b = true;
            } else {
                rVar.b = false;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar2.l());
                rVar.c(arrayList2);
            }
            arrayList.add(rVar);
        }
        return arrayList;
    }

    private static void h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        boolean z;
        com.xunmeng.pinduoduo.sku_checkout.entity.b bVar2 = new com.xunmeng.pinduoduo.sku_checkout.entity.b();
        bVar2.f21626a = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.T(aVar);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ac()) {
            bVar2.f = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ag(aVar);
        } else {
            PlatformPromotionVo ac = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ac(aVar);
            boolean z2 = false;
            if (ac != null) {
                bVar2.e = ac.getPromotionIdentityVo();
                bVar2.d = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(ac.getPromotionIdentityVo());
                if (ac.getPromotionStatus() == 3) {
                    z = true;
                } else {
                    z = false;
                }
                bVar2.b = z;
                if (ac.getPromotionStatus() == 1) {
                    z2 = true;
                }
                bVar2.c = z2;
            } else {
                bVar2.e = null;
                bVar2.d = null;
                bVar2.c = false;
                bVar2.b = false;
            }
            bVar2.f = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ag(aVar);
        }
        bVar.e = bVar2;
    }

    private static void k(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q qVar) {
        if (bVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = bVar.C;
        if (aVar == null) {
            qVar.c = -1;
        } else {
            qVar.c = Integer.valueOf(aVar.f13210a);
        }
    }

    private static void i(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2;
        boolean z;
        boolean z2;
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k T = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.T(aVar);
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a Y = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Y(aVar);
        if (Y != null) {
            bVar2 = Y.f;
        } else {
            bVar2 = null;
        }
        if (bVar2 != null && bVar2.f != 33) {
            T = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k(Y.f);
        }
        boolean z3 = false;
        bVar.f21288a = false;
        if (T != null) {
            k.a d = T.d();
            bVar.f21288a = T.b;
            if (d != null) {
                bVar.m(d.f21518a);
                bVar.s(T.f21517a);
                bVar.u(d.b());
            } else {
                bVar.m(null);
                bVar.s(null);
                bVar.u(null);
            }
            bVar.w(true);
            if (T.c == 3) {
                z = true;
            } else {
                z = false;
            }
            bVar.x(z);
            if (T.c == 31) {
                z2 = true;
            } else {
                z2 = false;
            }
            bVar.j(z2);
            if (T.c == 1) {
                z3 = true;
            }
            bVar.y(z3);
            return;
        }
        bVar.j(false);
        bVar.w(true);
    }

    private static void j(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2) {
        PlatformPromotionVo ac = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ac(aVar);
        PlatformPromotionsVo ag = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ag(aVar);
        if (ag != null) {
            bVar2.b = ag.getNotUse();
            if (ac != null) {
                ac.setNotUse(ag.getNotUse());
            }
        } else {
            bVar2.b = false;
        }
        if (ac != null) {
            bVar2.b = ac.getNotUse();
            if (ac.getPromotionStatus() == 1) {
                bVar2.f = ac.getPromotionIdentityVo();
            } else {
                ac.getPromotionStatus();
            }
        }
        bVar2.c = true;
        bVar2.i = true;
    }
}
