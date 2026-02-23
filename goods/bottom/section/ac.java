package com.xunmeng.pinduoduo.goods.bottom.section;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac extends h {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.goods.k.a.a f15693a;
    private com.xunmeng.pinduoduo.goods.k.a b;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void q() {
        com.xunmeng.pinduoduo.goods.k.a aVar = this.b;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean z(String str) {
        com.xunmeng.pinduoduo.goods.k.a.a aVar = (com.xunmeng.pinduoduo.goods.k.a.a) JSONFormatUtils.fromJson(str, com.xunmeng.pinduoduo.goods.k.a.a.class);
        this.f15693a = aVar;
        if (aVar != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void m(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.k.a aj = mVar.aj();
        this.b = aj;
        aj.d(this.f15693a);
    }

    public ac(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
