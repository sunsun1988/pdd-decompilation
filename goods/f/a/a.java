package com.xunmeng.pinduoduo.goods.f.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends b {
    public a() {
        super("goods_detail_layout_product_detail_slider");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.f.a.b
    public ViewGroup.LayoutParams c() {
        return new ViewGroup.LayoutParams(-1, -2);
    }

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View a(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c07b6, (ViewGroup) null, false);
    }

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c07b6, viewGroup, false);
    }
}
