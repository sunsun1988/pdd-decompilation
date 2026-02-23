package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.view.View;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak extends av implements com.xunmeng.pinduoduo.goods.holder.c {

    /* renamed from: a  reason: collision with root package name */
    private final com.xunmeng.pinduoduo.goods.holder.g f15738a;
    private final com.xunmeng.pinduoduo.goods.holder.al b;

    public ak(View view) {
        super(view);
        this.f15738a = new com.xunmeng.pinduoduo.goods.holder.g(view.findViewById(R.id.pdd_res_0x7f090825));
        this.b = new com.xunmeng.pinduoduo.goods.holder.al(view.findViewById(R.id.pdd_res_0x7f090824));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        GoodsDynamicSection v = com.xunmeng.pinduoduo.goods.model.n.v(mVar);
        View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090826);
        if (v != null && v.getData() != null && findViewById != null) {
            boolean z = true;
            if (com.xunmeng.pinduoduo.basekit.util.l.q(com.xunmeng.pinduoduo.basekit.util.l.g(v.getData(), "control"), "top_line") != 1) {
                z = false;
            }
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
            }
        }
        this.f15738a.onBind(mVar, productDetailFragment);
        this.b.onBind(mVar, productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        com.xunmeng.pinduoduo.goods.holder.d.a(this, mVar, productDetailFragment, i);
    }
}
