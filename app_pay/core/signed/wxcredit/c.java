package com.xunmeng.pinduoduo.app_pay.core.signed.wxcredit;

import com.xunmeng.pinduoduo.app_pay.biz.e.e;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements e.a {
    private final com.xunmeng.pinduoduo.pay_core.common.d d;
    private final IPaymentService.d e;

    @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
    public void a(String str) {
        this.e.f(true, false, null);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
    public void b(String str, String str2) {
        this.e.f(false, true, str2);
    }

    public void c() {
        new com.xunmeng.pinduoduo.app_pay.biz.e.d(this.d.f18896a, "before_sign", this).h();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
    public void j(String str, String str2) {
        this.e.f(false, false, null);
    }

    public c(com.xunmeng.pinduoduo.pay_core.common.d dVar, IPaymentService.d dVar2) {
        this.d = dVar;
        this.e = dVar2;
    }
}
