package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.mall.view.HorizontalGoodsView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.m> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22268a;
    protected static final int b = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(24.0f);
    private final HorizontalGoodsView g;
    private Moment.Goods h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void f(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f22268a, false, 14193).f1422a && this.h != null) {
            PLog.logI("Mall.SingleGoodsCell", "jumpGoodsPage goodsId = " + this.h.getGoodsId(), "0");
            RouterService.getInstance().builder(this.itemView.getContext(), this.h.getGoodsLinkUrl()).t(com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).append("goods_id", this.h.getGoodsId()).pageElSn(8542271).click().track()).r();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: e */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, f22268a, false, 14192).f1422a) {
            return;
        }
        super.d(mVar);
        this.h = mVar.f22284a;
        this.g.h(mVar.f22284a, b);
    }

    public at(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        HorizontalGoodsView horizontalGoodsView = (HorizontalGoodsView) view.findViewById(R.id.pdd_res_0x7f090855);
        this.g = horizontalGoodsView;
        horizontalGoodsView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.au
            private final at b;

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
