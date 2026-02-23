package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PaneSection;
import com.xunmeng.pinduoduo.goods.util.ay;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa extends a<PaneSection> implements View.OnClickListener, com.xunmeng.pinduoduo.goods.i.a {
    private ImageView o;
    private TextView p;
    private PaneSection q;
    private View r;
    private boolean s;
    private int t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;

    @Override // com.xunmeng.pinduoduo.goods.i.a
    public void C(boolean z) {
        int i;
        View view = this.r;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(PaneSection paneSection) {
        GoodsResponse d;
        this.q = paneSection;
        if (TextUtils.isEmpty(paneSection.getDesc())) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
        this.t = this.q.getLiveCount();
        String str = null;
        if (this.c == null) {
            d = null;
        } else {
            d = this.c.d();
        }
        if (this.c != null) {
            str = this.c.u();
        }
        this.y = str;
        if (d != null) {
            this.u = d.getCat_id_1();
            this.v = d.getCat_id_2();
            this.w = d.getCat_id_3();
            this.x = d.getCat_id_4();
        }
        if (!this.s) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(8057941).h("cate_id_1", this.u).h("cate_id_2", this.v).h("cate_id_3", this.w).h("cate_id_4", this.x).h("goods_id", this.y).h("query", this.q.getDesc()).o().p();
            this.s = true;
        }
        GlideUtils.with(this.d).load(this.q.getIcon()).quality(GlideUtils.ImageQuality.HALF).isWebp(true).build().into(this.o);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, this.q.getDesc());
        ay.j(this.b, paneSection.getDesc());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cx", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (this.q == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073CM", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LiveSection#click", "liveResponse is null");
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(8057941).h("cate_id_1", this.u).h("cate_id_2", this.v).h("cate_id_3", this.w).h("cate_id_4", this.x).h("goods_id", this.y).h("query", this.q.getDesc()).n().p();
        String linkUrl = this.q.getLinkUrl();
        if (TextUtils.isEmpty(linkUrl)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073D3", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LiveSection#click", "linkUrl is null");
            return;
        }
        com.xunmeng.pinduoduo.router.e.a(this.d, RouterService.getInstance().url2ForwardProps(linkUrl), null);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.o = (ImageView) view.findViewById(R.id.pdd_res_0x7f0918fc);
        this.p = (TextView) view.findViewById(R.id.tv_content);
        this.r = view.findViewById(R.id.pdd_res_0x7f09167b);
        view.setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public PaneSection j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        return (PaneSection) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.t()).h(ab.f15916a).j(null);
    }
}
