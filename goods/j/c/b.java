package com.xunmeng.pinduoduo.goods.j.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.goods.holder.c;
import com.xunmeng.pinduoduo.goods.j.a.y;
import com.xunmeng.pinduoduo.goods.j.c;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.lego.service.m;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends RecyclerView.ViewHolder implements c, c.a, com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> {
    public static com.android.efix.a d;
    protected ItemFlex e;
    protected m f;
    protected String g;
    protected final String h;

    public boolean i(String str, com.xunmeng.pinduoduo.goods.helper.b bVar, String str2) {
        e c = d.c(new Object[]{str, bVar, str2}, this, d, false, 7772);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.f != null && TextUtils.equals(str, this.g)) {
            return true;
        }
        if (this.f != null && TextUtils.equals("default", this.g)) {
            if (bVar != null && !TextUtils.isEmpty(bVar.b)) {
                com.xunmeng.pinduoduo.goods.j.c.c(this.f, bVar.b, bVar.f15883a, str2);
            }
            this.g = str;
            return true;
        }
        Context context = this.itemView.getContext();
        this.f = com.xunmeng.pinduoduo.goods.j.c.b(context, "TemplateSectionHolder#" + str);
        if (!(this.itemView instanceof ViewGroup)) {
            return false;
        }
        ((ViewGroup) this.itemView).removeAllViews();
        if (this.f != null) {
            if (j.i()) {
                ((ViewGroup) this.itemView).addView((View) this.f, -1, -1);
            } else {
                ((ViewGroup) this.itemView).addView((View) this.f, ScreenUtil.getDisplayWidth(this.itemView.getContext()), -1);
            }
            if (bVar != null && !TextUtils.isEmpty(bVar.b)) {
                com.xunmeng.pinduoduo.goods.j.c.c(this.f, bVar.b, bVar.f15883a, str2);
            }
            this.g = str;
            Logger.logI("TemplateSectionHolder", "bindLegoView, sectionId:" + this.g, "0");
            return true;
        }
        Logger.logI("TemplateSectionHolder", "bindLegoView error, sectionId:" + this.g, "0");
        com.xunmeng.pinduoduo.goods.m.a.c.a(com.xunmeng.pinduoduo.goods.m.a.a.f16041a, "TemplateSectionHolder", com.xunmeng.pinduoduo.goods.m.a.a.b);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: j */
    public void update(com.xunmeng.pinduoduo.goods.o.a aVar) {
        if (!d.c(new Object[]{aVar}, this, d, false, 7783).f1422a && this.f != null && aVar != null && aVar.f16111a == 4) {
            this.f.n();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        if (d.c(new Object[]{mVar, productDetailFragment}, this, d, false, 7786).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
    }

    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        GoodsDynamicSection a2;
        String str;
        if (d.c(new Object[]{mVar, productDetailFragment, new Integer(i)}, this, d, false, 7775).f1422a) {
            return;
        }
        ItemFlex.d extra = this.e.getExtra(i);
        if (!(extra instanceof com.xunmeng.pinduoduo.goods.dynamic.c.a) || mVar == null || (a2 = ((com.xunmeng.pinduoduo.goods.dynamic.c.a) extra).a()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.helper.b template = a2.getTemplate();
        String str2 = com.pushsdk.a.d;
        if (template == null) {
            str = com.pushsdk.a.d;
        } else {
            str = template.c;
        }
        Map<String, GoodsDynamicSection> T = mVar.T();
        GoodsDynamicSection goodsDynamicSection = null;
        if (T != null) {
            if (T.containsKey(a2.getSectionId() + str)) {
                goodsDynamicSection = (GoodsDynamicSection) l.h(T, a2.getSectionId() + str);
            }
        }
        if (goodsDynamicSection == null) {
            goodsDynamicSection = a2;
        }
        if (j.aN()) {
            String sectionId = a2.getSectionId();
            com.xunmeng.pinduoduo.goods.helper.b template2 = goodsDynamicSection.getTemplate();
            if (!i(sectionId, template2, "goods_debug_template_section#" + goodsDynamicSection.getSectionId())) {
                return;
            }
        }
        LegoSection legoSection2 = goodsDynamicSection.getLegoSection2();
        if (j.cA()) {
            onLegoBindSuccess(this.f, goodsDynamicSection, legoSection2);
            try {
                this.f.l(legoSection2.getData());
            } catch (Exception e) {
                Logger.logE("TemplateSectionHolder", "[lego render error]" + e + ", data:" + legoSection2, "0");
                StringBuilder sb = new StringBuilder();
                sb.append(legoSection2);
                sb.append(", Exception:");
                sb.append(e);
                com.xunmeng.pinduoduo.goods.m.a.c.a(50700, "error_render_lego", sb.toString());
            }
        } else {
            m mVar2 = this.f;
            com.xunmeng.pinduoduo.goods.j.c.d(mVar2, goodsDynamicSection, legoSection2, this, "goods_debug_template_section#" + goodsDynamicSection.getSectionId());
        }
        if (T != null && com.xunmeng.pinduoduo.goods.a.b.g()) {
            com.xunmeng.pinduoduo.goods.helper.b template3 = goodsDynamicSection.getTemplate();
            if (template3 != null) {
                str2 = template3.c;
            }
            if (a2.getAutoRefreshDisable()) {
                l.I(T, goodsDynamicSection.getSectionId() + str2, goodsDynamicSection);
                return;
            }
            T.remove(goodsDynamicSection.getSectionId() + str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoBindFail(String str) {
        if (d.c(new Object[]{str}, this, d, false, 7781).f1422a) {
            return;
        }
        Logger.logI("TemplateSectionHolder", "onLegoBindFail, errorMsg=" + str, "0");
        com.xunmeng.pinduoduo.goods.m.a.c.a(com.xunmeng.pinduoduo.goods.m.a.a.f16041a, "TemplateSectionHolder", str);
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoBindSuccess(m mVar, GoodsDynamicSection goodsDynamicSection, LegoSection legoSection) {
        if (d.c(new Object[]{mVar, goodsDynamicSection, legoSection}, this, d, false, 7779).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dp", "0");
        mVar.k(2055, new y(goodsDynamicSection, legoSection));
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoRenderWithDataEnd(GoodsDynamicSection goodsDynamicSection) {
        if (d.c(new Object[]{goodsDynamicSection}, this, d, false, 7787).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.j.d.a(this, goodsDynamicSection);
    }

    public b(View view) {
        super(view);
        this.g = com.pushsdk.a.d;
        this.h = "default";
        GoodsViewModel fromContext = GoodsViewModel.fromContext(view.getContext());
        if (fromContext != null) {
            fromContext.observeSceneEvent(this);
        }
        i("default", null, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        this.e = itemFlex;
    }
}
