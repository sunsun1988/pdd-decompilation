package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.RoundCornerImageView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsImportSection;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.TagsContainer;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al extends a<com.xunmeng.pinduoduo.goods.model.m> implements View.OnClickListener {
    public IconSVGView m;
    private List<GoodsEntity.ServicePromise> q;
    private List<GoodsEntity.ServicePromise> r;
    private JsonElement s;
    private JsonElement t;
    private String v;
    private TagsContainer w;
    private boolean u = false;
    private int x = ScreenUtil.dip2px(16.0f);
    private int y = ScreenUtil.dip2px(12.0f);
    private final int z = 2;
    private final int A = 1;
    private boolean B = true;

    private void C() {
        ViewGroup.LayoutParams c = com.xunmeng.pinduoduo.goods.utils.b.c(this.w);
        if (c instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c;
            marginLayoutParams.rightMargin = com.xunmeng.pinduoduo.goods.utils.a.k + ay.f(this.m);
            this.w.setLayoutParams(marginLayoutParams);
        }
    }

    private void D(LinearLayout linearLayout, String str, int i, boolean z, int i2) {
        TextView textView = new TextView(this.d);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            textView.setTextSize(1, 18.0f);
        } else {
            textView.setTextSize(1, 14.0f);
        }
        if (z) {
            textView.getPaint().setFakeBoldText(true);
        }
        textView.setPadding(i2, 0, i2, 0);
        textView.setTextColor(i);
        textView.setMaxLines(1);
        textView.setGravity(3);
        if (com.xunmeng.pinduoduo.goods.util.j.r()) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        linearLayout.addView(textView);
    }

    private void E(LinearLayout linearLayout, String str) {
        RoundCornerImageView roundCornerImageView = new RoundCornerImageView(this.d);
        roundCornerImageView.setCornerRadius(ScreenUtil.dip2px(1.0f));
        int i = this.x;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.rightMargin = ScreenUtil.dip2px(5.0f);
        layoutParams.gravity = 16;
        roundCornerImageView.setLayoutParams(layoutParams);
        GlideUtils.Builder with = GlideUtils.with(this.d);
        int i2 = this.x;
        with.decodeDesiredSize(i2, i2).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(str).into(roundCornerImageView);
        linearLayout.addView(roundCornerImageView);
    }

    private String G() {
        if (this.v == null) {
            this.v = " " + com.xunmeng.pinduoduo.goods.d.b.b() + " ";
        }
        return this.v;
    }

    private List<GoodsEntity.ServicePromise> H() {
        List<GoodsEntity.ServicePromise> list = this.q;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q); i++) {
                GoodsEntity.ServicePromise servicePromise = (GoodsEntity.ServicePromise) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
                if (servicePromise != null && !TextUtils.isEmpty(servicePromise.getType())) {
                    arrayList.add((GoodsEntity.ServicePromise) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i));
                }
            }
            return arrayList;
        }
        return null;
    }

    private void I() {
        if (this.B && com.xunmeng.pinduoduo.goods.utils.b.l(this.b)) {
            String J = J(H());
            if (!TextUtils.isEmpty(J)) {
                this.B = false;
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(84396).h("service_promise", J).o().p();
            }
        }
    }

    private String J(List<GoodsEntity.ServicePromise> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                sb.append(((GoodsEntity.ServicePromise) V.next()).getId());
                sb.append(",");
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: o */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (!this.u && mVar.d() != null) {
            F(mVar);
            I();
        }
    }

    public void p(LinearLayout linearLayout, float f, float f2, float f3, int i) {
        View view = new View(this.d);
        view.setBackgroundColor(i);
        linearLayout.addView(view);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.rightMargin = ScreenUtil.dip2px(f3);
        layoutParams.leftMargin = ScreenUtil.dip2px(f3);
        layoutParams.width = ScreenUtil.dip2px(f);
        layoutParams.height = ScreenUtil.dip2px(f2);
        view.setLayoutParams(layoutParams);
    }

    private void F(com.xunmeng.pinduoduo.goods.model.m mVar) {
        boolean z;
        List<GoodsEntity.ServicePromise> list;
        IntegrationRenderResponse b = com.xunmeng.pinduoduo.goods.util.ab.b(mVar);
        if (!this.u && b != null) {
            this.u = true;
            try {
                List<GoodsEntity.ServicePromise> servicePromiseList = b.getServicePromiseList();
                this.s = b.getOriginServiceData();
                this.t = b.getServicePromiseExpand();
                CollectionUtils.removeNull(servicePromiseList);
                if (servicePromiseList != null) {
                    this.q = new LinkedList();
                    this.r = new LinkedList();
                    for (GoodsEntity.ServicePromise servicePromise : servicePromiseList) {
                        if (servicePromise != null) {
                            this.r.add(servicePromise);
                            if (servicePromise.getDetailHidden() == 0) {
                                this.q.add(servicePromise);
                            }
                        }
                    }
                }
                List<GoodsEntity.ServicePromise> list2 = this.q;
                if (list2 != null && list2.size() != 0 && this.w != null) {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
                    for (int i = 0; i < this.q.size(); i++) {
                        GoodsEntity.ServicePromise servicePromise2 = this.q.get(i);
                        if (servicePromise2 != null) {
                            LinearLayout linearLayout = new LinearLayout(this.d);
                            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                            linearLayout.setGravity(16);
                            String iconUrl = servicePromise2.getIconUrl();
                            String type = servicePromise2.getType();
                            if (servicePromise2.getMediumFont() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int b2 = com.xunmeng.pinduoduo.util.r.b(servicePromise2.getTypeColor(), -6513508);
                            if (!TextUtils.isEmpty(iconUrl) || !TextUtils.isEmpty(type)) {
                                TagsContainer tagsContainer = this.w;
                                if (tagsContainer != null && tagsContainer.getChildCount() > 0 && i > 0 && (list = this.q) != null) {
                                    if (list.get(i - 1).getSeparatorStyle() != 2) {
                                        D(linearLayout, G(), -6513508, false, com.xunmeng.pinduoduo.goods.utils.a.e);
                                    } else {
                                        p(linearLayout, 0.5f, 10.0f, 7.0f, -6513508);
                                    }
                                }
                                if (!TextUtils.isEmpty(iconUrl)) {
                                    E(linearLayout, iconUrl);
                                }
                                if (!TextUtils.isEmpty(type)) {
                                    D(linearLayout, type, b2, z, 0);
                                    ay.j(linearLayout, type);
                                }
                                this.w.addView(linearLayout);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.SaleServiceRuleSection#setSaleServiceRule", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        TagsContainer tagsContainer;
        this.m = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091379);
        this.w = (TagsContainer) view.findViewById(R.id.pdd_res_0x7f09162d);
        view.setOnClickListener(this);
        C();
        if (com.xunmeng.pinduoduo.goods.util.j.r() && (tagsContainer = this.w) != null) {
            tagsContainer.setLastChildMinWidth(com.xunmeng.pinduoduo.goods.utils.a.V);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        boolean z;
        GoodsImportSection goodsImportSection = (GoodsImportSection) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.t()).h(am.f15926a).j(null);
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.d()).h(an.f15927a).j(null);
        CollectionUtils.removeNull(list);
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (goodsImportSection == null) {
            z2 = true;
        }
        if (z && z2) {
            return null;
        }
        return mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(84396).n().p();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CN", "0");
        com.xunmeng.pinduoduo.goods.util.q.s(com.xunmeng.pinduoduo.goods.util.n.c(view.getContext()), this.s, null, this.t);
    }
}
