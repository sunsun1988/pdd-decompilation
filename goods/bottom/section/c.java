package com.xunmeng.pinduoduo.goods.bottom.section;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends aa {
    protected TextView b;
    protected ImageView w;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        double d;
        Double.isNaN(com.xunmeng.pinduoduo.goods.utils.a.o);
        com.xunmeng.pinduoduo.goods.utils.b.d(this.w, (int) (d - (C(mVar) / 2.0d)));
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07c5, viewGroup, false);
        this.b = (TextView) inflate.findViewById(R.id.tv_content);
        this.w = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c5a);
        return inflate;
    }

    public c(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.Y;
    }
}
