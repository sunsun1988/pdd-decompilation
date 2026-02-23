package com.xunmeng.pinduoduo.sku_checkout.d;

import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;

/* loaded from: classes5.dex */
public final /* synthetic */ class v implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f21616a = new v();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((ErrorPayload.ErrorView) obj).getOnConfirm();
    }

    private v() {
    }
}
