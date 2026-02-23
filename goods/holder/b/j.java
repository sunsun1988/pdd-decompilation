package com.xunmeng.pinduoduo.goods.holder.b;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.GoodsDrugExplainSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.util.ay;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends a<GoodsDrugExplainSection> implements View.OnClickListener {
    private TextView o;
    private TextView p;
    private View q;
    private GoodsDrugExplainSection r;
    private boolean s = false;

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(GoodsDrugExplainSection goodsDrugExplainSection) {
        CharSequence charSequence;
        if (goodsDrugExplainSection.getType() != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 8);
            return;
        }
        this.r = goodsDrugExplainSection;
        List<GoodsDrugExplainSection.DrugExplain> drugExplainList = goodsDrugExplainSection.getDrugExplainList();
        CollectionUtils.removeNull(drugExplainList);
        if (drugExplainList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(drugExplainList) >= 2) {
            String key = ((GoodsDrugExplainSection.DrugExplain) com.xunmeng.pinduoduo.aop_defensor.l.y(drugExplainList, 0)).getKey();
            String value = ((GoodsDrugExplainSection.DrugExplain) com.xunmeng.pinduoduo.aop_defensor.l.y(drugExplainList, 0)).getValue();
            String key2 = ((GoodsDrugExplainSection.DrugExplain) com.xunmeng.pinduoduo.aop_defensor.l.y(drugExplainList, 1)).getKey();
            String value2 = ((GoodsDrugExplainSection.DrugExplain) com.xunmeng.pinduoduo.aop_defensor.l.y(drugExplainList, 1)).getValue();
            int dip2px = ScreenUtil.dip2px(0.5f);
            int dip2px2 = ScreenUtil.dip2px(8.0f);
            int dip2px3 = ScreenUtil.dip2px(9.0f);
            if (key == null) {
                charSequence = " ";
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                charSequence = " ";
                spannableStringBuilder.append((CharSequence) key).append((CharSequence) " ").append((CharSequence) value).setSpan(new com.xunmeng.pinduoduo.goods.v.d(dip2px2, dip2px2, dip2px, dip2px3, -868600259), com.xunmeng.pinduoduo.aop_defensor.l.m(key), com.xunmeng.pinduoduo.aop_defensor.l.m(key) + 1, 33);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, spannableStringBuilder);
            }
            if (key2 != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) key2).append(charSequence).append((CharSequence) value2).setSpan(new com.xunmeng.pinduoduo.goods.v.d(dip2px2, dip2px2, dip2px, dip2px3, -868600259), com.xunmeng.pinduoduo.aop_defensor.l.m(key2), com.xunmeng.pinduoduo.aop_defensor.l.m(key2) + 1, 33);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, spannableStringBuilder2);
            }
            this.q.setOnClickListener(this);
            if (!this.s) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(3668361).o().p();
                this.s = true;
            }
            ay.j(this.q, goodsDrugExplainSection.getContentDescription());
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cb", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        GoodsDrugExplainSection goodsDrugExplainSection = this.r;
        if (goodsDrugExplainSection != null && !TextUtils.isEmpty(goodsDrugExplainSection.getUrl())) {
            com.xunmeng.pinduoduo.goods.util.q.n(null, this.r.getUrl(), null, (Activity) view.getContext(), "goods_detail_spec_popup", true);
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(3668361).n().p();
            return;
        }
        Logger.logE("GoodsDetail.DrugExplainSection", "click, drugExplainSection is null or drugExplainSection.getUrl is null, drugExplainSection = " + this.r, "0");
        Context context = view.getContext();
        com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.DrugExplainSection#click", "drugExplainSection = " + this.r);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.q = view.findViewById(R.id.pdd_res_0x7f0905ea);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09182c);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f09182d);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 52.0f, this.q);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 26.0f, this.o);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.o);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 26.0f, this.p);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.p);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public GoodsDrugExplainSection j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        return (GoodsDrugExplainSection) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(k.f15933a).h(l.f15934a).h(m.f15935a).h(n.f15936a).j(null);
    }
}
