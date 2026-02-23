package com.xunmeng.pinduoduo.goods.s;

import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends av implements com.xunmeng.pinduoduo.goods.holder.c {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.goods.widget.c f16152a;
    private com.xunmeng.pinduoduo.goods.widget.c b;
    private View c;
    private com.xunmeng.pinduoduo.goods.widget.c d;
    private View e;
    private boolean f;
    private final long g;
    private final long h;

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment) {
        boolean z;
        if (!this.f && productDetailFragment != null) {
            com.xunmeng.pinduoduo.goods.m.b ai = productDetailFragment.ai();
            productDetailFragment.ai().t();
            this.f = ai.c();
            GoodsViewModel fromContext = GoodsViewModel.fromContext(this.itemView.getContext());
            if (this.f && fromContext != null) {
                fromContext.onSceneEvent(13);
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cw() && System.currentTimeMillis() - this.g < 3000) {
            z = true;
        } else {
            z = false;
        }
        if (mVar != null) {
            UnifyPriceResponse b = n.b(mVar);
            if (b != null && com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                if (this.f16152a == null) {
                    c cVar = new c();
                    this.f16152a = cVar;
                    cVar.g(this.itemView, R.id.pdd_res_0x7f09082c, R.id.pdd_res_0x7f090828, "goods_detail_section_price_elder");
                }
                this.f16152a.i(mVar, null);
            } else if (b != null && b.getIsNormal() == 0) {
                if (this.b == null) {
                    h hVar = new h();
                    this.b = hVar;
                    hVar.g(this.itemView, R.id.pdd_res_0x7f09082d, R.id.pdd_res_0x7f09082a, "goods_detail_section_price_special");
                }
                this.b.x = z;
                this.b.i(mVar, null);
                if (this.c == null) {
                    this.c = this.b.b;
                }
                com.xunmeng.pinduoduo.goods.utils.b.j(this.c, 0);
                View view = this.e;
                if (view != null) {
                    l.T(view, 8);
                }
            } else if (b != null) {
                if (this.d == null) {
                    a aVar = new a();
                    this.d = aVar;
                    aVar.g(this.itemView, R.id.pdd_res_0x7f09082e, R.id.pdd_res_0x7f090829, "goods_detail_section_price_normal");
                }
                this.d.x = z;
                this.d.i(mVar, null);
                if (this.e == null) {
                    this.e = this.d.b;
                }
                com.xunmeng.pinduoduo.goods.utils.b.j(this.e, 0);
                View view2 = this.c;
                if (view2 != null) {
                    l.T(view2, 8);
                }
            }
        }
    }

    public g(View view) {
        super(view);
        this.f = false;
        this.h = 3000L;
        this.c = view.findViewById(R.id.pdd_res_0x7f09082d);
        this.e = view.findViewById(R.id.pdd_res_0x7f09082e);
        this.g = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment, int i) {
        com.xunmeng.pinduoduo.goods.holder.d.a(this, mVar, productDetailFragment, i);
    }
}
