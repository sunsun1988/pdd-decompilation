package com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group;

import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public PayGroupStatus f21443a;
    public com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c b;

    public com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b c() {
        return this.b.b;
    }

    public void d(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        PayMethod payMethod;
        this.b.b = bVar;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = this.b;
        if (bVar != null) {
            payMethod = bVar.b;
        } else {
            payMethod = null;
        }
        cVar.f13215a = payMethod;
    }

    public int e() {
        return this.f21443a.getChannelGroupType();
    }

    public String f() {
        if (this.b.b != null && this.b.b.f13214a != null) {
            return this.b.b.f13214a.getChannel();
        }
        return com.pushsdk.a.d;
    }

    public b(PayGroupStatus payGroupStatus, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        this.f21443a = payGroupStatus;
        this.b = cVar;
    }
}
