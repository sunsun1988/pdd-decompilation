package com.xunmeng.pinduoduo.goods.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.BrowsePriceResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.entity.group.YellowBarGroup;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.entity.section.sub.DiscountPopSection;
import com.xunmeng.pinduoduo.goods.entity.section.sub.SubSection;
import com.xunmeng.pinduoduo.goods.navigation.a.a;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16070a;

    public static void A(com.xunmeng.pinduoduo.goods.entity.e eVar, String str) {
        List<com.xunmeng.pinduoduo.goods.entity.c> d;
        if (!com.android.efix.d.c(new Object[]{eVar, str}, null, f16070a, true, 7865).f1422a && eVar != null && (d = eVar.d()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(d) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
            while (V.hasNext()) {
                c.a aVar = ((com.xunmeng.pinduoduo.goods.entity.c) V.next()).b;
                if (aVar != null) {
                    com.xunmeng.pinduoduo.goods.dynamic.b.b.c(aVar.b, str);
                }
            }
        }
    }

    public static com.xunmeng.pinduoduo.goods.entity.section.sub.a B(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7871);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.section.sub.a) c.b;
        }
        SubSection w = com.xunmeng.pinduoduo.goods.util.ab.w(aaVar);
        if (w == null) {
            return null;
        }
        return w.getBannerPopupSection();
    }

    public static UnifyPriceResponse b(aa aaVar) {
        GoodsUIResponse t;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7795);
        if (c.f1422a) {
            return (UnifyPriceResponse) c.b;
        }
        if (aaVar == null) {
            t = null;
        } else {
            t = aaVar.t();
        }
        if (t == null) {
            return null;
        }
        return t.getUnifyPriceResponse(f(aaVar));
    }

    public static BrowsePriceResponse c(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7796);
        if (c.f1422a) {
            return (BrowsePriceResponse) c.b;
        }
        return (BrowsePriceResponse) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(o.f16071a).h(p.f16072a).j(null);
    }

    public static com.xunmeng.pinduoduo.goods.share.a d(aa aaVar, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f16070a, true, 7797);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.share.a) c.b;
        }
        BrowsePriceResponse c2 = c(aaVar);
        if (c2 == null) {
            return null;
        }
        if (z) {
            return c2.parsePgc();
        }
        return c2.parseSelf();
    }

    public static boolean e(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7798);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(q.f16073a).h(r.f16074a).j(false));
    }

    public static boolean f(aa aaVar) {
        GoodsResponse goodsResponse = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7800);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aaVar != null) {
            goodsResponse = aaVar.d();
        }
        return goodsResponse != null && goodsResponse.getStatus() == 1;
    }

    public static GoodsDynamicSection g(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7801);
        if (c.f1422a) {
            return (GoodsDynamicSection) c.b;
        }
        GoodsUIResponse goodsUIResponse = (GoodsUIResponse) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(s.f16075a).j(null);
        if (goodsUIResponse == null || !goodsUIResponse.isNewBottomLego()) {
            return null;
        }
        return (GoodsDynamicSection) goodsUIResponse.getNewBottomSection(GoodsDynamicSection.class, f(aaVar));
    }

    public static boolean h(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7803);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i(aaVar) != null;
    }

    public static com.xunmeng.pinduoduo.goods.navigation.a.a i(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7805);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.navigation.a.a) c.b;
        }
        GoodsUIResponse goodsUIResponse = (GoodsUIResponse) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(t.f16076a).j(null);
        if (goodsUIResponse == null || goodsUIResponse.isNewBottomLego()) {
            return null;
        }
        return (com.xunmeng.pinduoduo.goods.navigation.a.a) goodsUIResponse.getNewBottomSection(com.xunmeng.pinduoduo.goods.navigation.a.a.class, f(aaVar));
    }

    public static a.C0670a j(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7808);
        if (c.f1422a) {
            return (a.C0670a) c.b;
        }
        com.xunmeng.pinduoduo.goods.navigation.a.a i = i(aaVar);
        if (i == null) {
            return null;
        }
        return i.f16095a;
    }

    public static a.C0670a k(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7810);
        if (c.f1422a) {
            return (a.C0670a) c.b;
        }
        com.xunmeng.pinduoduo.goods.navigation.a.a i = i(aaVar);
        if (i == null) {
            return null;
        }
        return i.b;
    }

    public static boolean l(aa aaVar, boolean z) {
        a.C0670a k;
        GoodsControl v;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f16070a, true, 7815);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if ((z && ((v = com.xunmeng.pinduoduo.goods.util.ab.v(aaVar)) == null || !v.enableDirectConfirmGroup())) || (k = k(aaVar)) == null) {
            return false;
        }
        return TextUtils.equals(com.xunmeng.pinduoduo.basekit.util.l.i(k.i, "order_extra_type"), "1");
    }

    public static boolean m(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7820);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l(aaVar, true);
    }

    public static DiscountPopSection n(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7831);
        if (c.f1422a) {
            return (DiscountPopSection) c.b;
        }
        SubSection w = com.xunmeng.pinduoduo.goods.util.ab.w(aaVar);
        if (w == null) {
            return null;
        }
        return w.getDiscountPopSection();
    }

    public static com.xunmeng.pinduoduo.goods.entity.section.sub.c o(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7833);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.section.sub.c) c.b;
        }
        SubSection w = com.xunmeng.pinduoduo.goods.util.ab.w(aaVar);
        if (w == null) {
            return null;
        }
        return w.getQuitPopSection();
    }

    public static com.xunmeng.pinduoduo.goods.entity.n p(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7837);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.n) c.b;
        }
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(aaVar);
        if (f == null) {
            return null;
        }
        return f.getGroupTransportTip();
    }

    public static com.xunmeng.pinduoduo.goods.entity.e q(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7840);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.e) c.b;
        }
        GoodsUIResponse c2 = com.xunmeng.pinduoduo.goods.util.ab.c(aaVar);
        if (c2 == null) {
            return null;
        }
        return c2.getCarouselSection();
    }

    public static com.xunmeng.pinduoduo.goods.entity.n r(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7843);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.n) c.b;
        }
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(aaVar);
        if (f == null) {
            return null;
        }
        return f.getMallDiscountTip();
    }

    public static com.xunmeng.pinduoduo.goods.entity.n s(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7846);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.n) c.b;
        }
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(aaVar);
        if (f == null) {
            return null;
        }
        return f.getSharedMultiGroupTip();
    }

    public static List<GoodsDynamicSection> t(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7848);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.goods.util.ab.b(aaVar)).h(u.f16077a).j(null);
    }

    public static GoodsDynamicSection u(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7851);
        if (c.f1422a) {
            return (GoodsDynamicSection) c.b;
        }
        List<GoodsDynamicSection> t = t(aaVar);
        if (t == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(t);
        while (V.hasNext()) {
            GoodsDynamicSection goodsDynamicSection = (GoodsDynamicSection) V.next();
            if (goodsDynamicSection != null && TextUtils.equals(goodsDynamicSection.getSectionId(), "clothes_cross_section")) {
                return goodsDynamicSection;
            }
        }
        return null;
    }

    public static GoodsDynamicSection v(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7853);
        if (c.f1422a) {
            return (GoodsDynamicSection) c.b;
        }
        List<GoodsDynamicSection> t = t(aaVar);
        if (t == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(t);
        while (V.hasNext()) {
            GoodsDynamicSection goodsDynamicSection = (GoodsDynamicSection) V.next();
            if (goodsDynamicSection != null && TextUtils.equals(goodsDynamicSection.getSectionId(), "usage_price_desc_section")) {
                return goodsDynamicSection;
            }
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.goods.entity.g w(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7856);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.entity.g) c.b;
        }
        IntegrationRenderResponse b = com.xunmeng.pinduoduo.goods.util.ab.b(aaVar);
        if (b == null) {
            return null;
        }
        return b.getSecondaryApi();
    }

    public static List<com.xunmeng.pinduoduo.goods.entity.section.a.b> x(aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f16070a, true, 7859);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.goods.util.ab.b(aaVar)).h(v.f16078a).j(null);
    }

    public static YellowBarGroup y(m mVar) {
        ad adVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, f16070a, true, 7861);
        if (c.f1422a) {
            return (YellowBarGroup) c.b;
        }
        if (mVar == null || (adVar = mVar.M) == null) {
            return null;
        }
        return adVar.q();
    }

    public static YellowBarGroup z(m mVar) {
        ad adVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, f16070a, true, 7863);
        if (c.f1422a) {
            return (YellowBarGroup) c.b;
        }
        if (mVar == null || (adVar = mVar.M) == null) {
            return null;
        }
        return adVar.r();
    }
}
