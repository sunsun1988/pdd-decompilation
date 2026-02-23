package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.mall.view.HorizontalPriceDownGoodsView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.n> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22269a;
    protected static final int b = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(24.0f);
    private final HorizontalPriceDownGoodsView g;
    private Moment.Goods h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void f(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f22269a, false, 14133).f1422a && this.h != null) {
            PLog.logI("Mall.SinglePriceDownGoodsCell", "jumpGoodsPage goodsId = " + this.h.getGoodsId(), "0");
            RouterService.getInstance().builder(this.itemView.getContext(), this.h.getGoodsLinkUrl()).t(com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).append("goods_id", this.h.getGoodsId()).pageElSn(8542271).click().track()).r();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: e */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.n nVar) {
        if (com.android.efix.d.c(new Object[]{nVar}, this, f22269a, false, 14129).f1422a) {
            return;
        }
        super.d(nVar);
        this.h = nVar.f22285a;
        this.g.h(nVar.f22285a, b);
    }

    public e(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        HorizontalPriceDownGoodsView horizontalPriceDownGoodsView = (HorizontalPriceDownGoodsView) view.findViewById(R.id.pdd_res_0x7f090855);
        this.g = horizontalPriceDownGoodsView;
        horizontalPriceDownGoodsView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.f
            private final e b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }
}
