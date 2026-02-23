package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.widget.TagsContainer;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ao extends a<com.xunmeng.pinduoduo.goods.model.m> implements View.OnClickListener {
    private List<GoodsEntity.ServicePromise> o;
    private List<GoodsEntity.ServicePromise> p;
    private JsonElement q;
    private JsonElement r;
    private JsonElement s;
    private GoodsEntity.a t;
    private String v;
    private TagsContainer w;
    private IconSVGView x;
    private TextView y;
    private boolean u = false;
    private boolean z = true;

    private void A(com.xunmeng.pinduoduo.goods.model.m mVar) {
        IntegrationRenderResponse b;
        if (this.u || mVar == null || (b = com.xunmeng.pinduoduo.goods.util.ab.b(mVar)) == null) {
            return;
        }
        GoodsResponse d = mVar.d();
        this.o = new LinkedList();
        this.p = new LinkedList();
        this.r = b.getOriginServiceData();
        this.q = b.getOriginVipServiceData();
        this.s = b.getServicePromiseExpand();
        this.u = true;
        try {
            GoodsEntity.a vipServicePromise = b.getVipServicePromise();
            this.t = vipServicePromise;
            if (vipServicePromise == null) {
                return;
            }
            this.x.setSVG(com.xunmeng.pinduoduo.basekit.commonutil.b.a(vipServicePromise.a()), ScreenUtil.dip2px(17.0f), -2085340);
            this.y.setText(this.t.b());
            this.y.getPaint().setFakeBoldText(true);
            List<GoodsEntity.ServicePromise> c = this.t.c();
            CollectionUtils.removeNull(c);
            if (c != null) {
                for (GoodsEntity.ServicePromise servicePromise : c) {
                    if (servicePromise != null && servicePromise.getDetailHidden() == 0) {
                        this.o.add(servicePromise);
                    }
                }
            }
            List<GoodsEntity.ServicePromise> list = null;
            if (d != null) {
                list = d.getService_promise();
            }
            CollectionUtils.removeNull(list);
            if (list != null) {
                for (GoodsEntity.ServicePromise servicePromise2 : list) {
                    if (servicePromise2 != null) {
                        this.p.add(servicePromise2);
                    }
                }
            }
            List<GoodsEntity.ServicePromise> list2 = this.o;
            if (list2 != null && list2.size() != 0) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
                for (int i = 0; i < this.o.size(); i++) {
                    String type = this.o.get(i).getType();
                    if (!TextUtils.isEmpty(type)) {
                        if (this.w.getChildCount() > 0) {
                            C(B() + type);
                        } else {
                            C(type);
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.VipSaleServiceRuleSection#setSaleServiceRule", e);
        }
    }

    private String B() {
        if (this.v == null) {
            this.v = " " + com.xunmeng.pinduoduo.goods.d.b.b() + " ";
        }
        return this.v;
    }

    private void C(String str) {
        TextView textView = new TextView(this.d);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(this.d.getResources().getColor(R.color.pdd_res_0x7f06035c));
        textView.setMaxLines(1);
        textView.setGravity(17);
        this.w.addView(textView);
    }

    private void D() {
        if (this.z && com.xunmeng.pinduoduo.goods.utils.b.l(this.b)) {
            this.z = false;
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(634090).f("newbee_priority", 0).o().p();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (!this.u && mVar.d() != null) {
            A(mVar);
            D();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.x = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c7b);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091c58);
        this.w = (TagsContainer) view.findViewById(R.id.pdd_res_0x7f09162d);
        view.setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        if (com.xunmeng.pinduoduo.goods.util.ab.i(mVar) == null) {
            return null;
        }
        return mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(634090).f("newbee_priority", 0).n().p();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CL", "0");
        com.xunmeng.pinduoduo.goods.util.q.s(com.xunmeng.pinduoduo.goods.util.n.c(view.getContext()), this.r, this.q, this.s);
    }
}
