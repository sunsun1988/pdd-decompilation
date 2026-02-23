package com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay;

import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;

/* loaded from: classes5.dex */
public final /* synthetic */ class b implements c {

    /* renamed from: a  reason: collision with root package name */
    static final c f21460a = new b();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((PayChannel) obj).getChannel();
    }

    private b() {
    }
}
