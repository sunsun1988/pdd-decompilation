package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class co {
    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a a(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (bVar != null && bVar.m != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a();
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a Y = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Y(bVar.m);
            if (Y != null && !TextUtils.isEmpty(Y.c)) {
                aVar.c = Y.c;
                aVar.f21334a = Y.f21494a;
                aVar.b = Y.b;
                aVar.e = Y.f;
                aVar.f = Y.g;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar2 = Y.e;
                if (bVar2 != null) {
                    aVar.h(bVar2.b());
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar3 = Y.d;
                if (bVar3 != null) {
                    aVar.j(bVar3.b());
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar4 = Y.i;
                if (bVar4 != null) {
                    aVar.l(bVar4.b());
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar5 = Y.p;
                if (bVar5 != null) {
                    aVar.p(bVar5.b());
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar6 = Y.n;
                if (bVar6 != null) {
                    aVar.r(bVar6.b());
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar7 = Y.o;
                if (bVar7 != null) {
                    aVar.t(bVar7.b());
                }
                aVar.d = Y.h;
            }
            return aVar;
        }
        return null;
    }

    public static void b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar2 = bVar.r;
        if (aVar2 == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a Y = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Y(aVar);
        if (Y != null && !TextUtils.isEmpty(Y.c)) {
            aVar2.c = Y.c;
            aVar2.f21334a = Y.f21494a;
            aVar2.b = Y.b;
            aVar2.e = Y.f;
            aVar2.f = Y.g;
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar2 = Y.e;
            if (bVar2 != null) {
                aVar2.h(bVar2.b());
            } else {
                aVar2.h(null);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar3 = Y.d;
            if (bVar3 != null) {
                aVar2.j(bVar3.b());
            } else {
                aVar2.j(null);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074WM", "0");
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar4 = Y.i;
            if (bVar4 != null) {
                aVar2.l(bVar4.b());
            } else {
                aVar2.l(null);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar5 = Y.p;
            if (bVar5 != null) {
                aVar2.p(bVar5.b());
            } else {
                aVar2.p(null);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar6 = Y.n;
            if (bVar6 != null) {
                aVar2.r(bVar6.b());
            } else {
                aVar2.r(null);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar7 = Y.o;
            if (bVar7 != null) {
                aVar2.t(bVar7.b());
            } else {
                aVar2.t(null);
            }
            aVar2.d = Y.h;
            return;
        }
        aVar2.h(null);
        aVar2.j(null);
        aVar2.l(null);
        aVar2.d = null;
        aVar2.e = null;
        aVar2.f = null;
        aVar2.f21334a = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wu", "0");
    }

    public static void c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar2 = bVar.B;
        if (aVar2 == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.c ap = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ap(aVar);
        if (ap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074WN", "0");
            return;
        }
        aVar2.d = ap.b;
        aVar2.e = ap.c;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a d(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (bVar != null && bVar.m != null) {
            com.xunmeng.pinduoduo.checkout_core.data.c aq = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aq(bVar.m);
            SkuSection.HaiTaoAntiepidemic as = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.as(dVar.h);
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = bVar.D;
            if (aVar == null) {
                aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a();
            }
            aVar.c = aq;
            aVar.d = as;
            return aVar;
        }
        return null;
    }

    public static List<DisplayItem> e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ct.f21152a).h(cu.f21153a).h(cv.f21154a).h(cw.f21155a).h(cx.f21156a).j(null);
    }

    public static boolean f(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(cp.f21148a).h(cq.f21149a).h(cr.f21150a).h(cs.f21151a).j(false));
    }
}
