package com.xunmeng.pinduoduo.sku_checkout.checkout.components.i;

import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;

/* loaded from: classes5.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f21324a = new l();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Long.valueOf(((GoodVO) obj).getGoodsNumber());
    }

    private l() {
    }
}
