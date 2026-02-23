package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.view.View;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah extends av implements com.xunmeng.pinduoduo.goods.holder.c {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.goods.widget.ak f15735a;

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        this.f15735a.i(mVar, null);
    }

    public ah(View view) {
        super(view);
        com.xunmeng.pinduoduo.goods.widget.ak akVar = new com.xunmeng.pinduoduo.goods.widget.ak();
        this.f15735a = akVar;
        akVar.h((ViewStub) view.findViewById(R.id.pdd_res_0x7f0914e2), "goods_detail_preview_cross_goods");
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
