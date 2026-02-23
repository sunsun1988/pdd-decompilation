package com.xunmeng.pinduoduo.app_pay.biz.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.d;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckResp;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements com.xunmeng.pinduoduo.pay_core.paycheck.a {
    private final BaseFragment g;
    private final a h;
    private PayResult i = new PayResult();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void e(PayResult payResult, boolean z);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
    public void d(PayCheckResp payCheckResp, boolean z) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729o\u0005\u0007%s\u0005\u0007%s", "0", payCheckResp, Boolean.valueOf(z));
        if (payCheckResp != null) {
            this.i.paySuccessExtra = payCheckResp.getPaySuccessExtra();
        }
        this.h.e(this.i, z);
        if (z) {
            str = "paid";
        } else {
            str = "unpaid";
        }
        j(str);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
    public void e(int i, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729Y\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        this.h.e(this.i, false);
        j("error");
    }

    public void a(String str, PayResult payResult, PayParam payParam) {
        this.i = payResult;
        com.xunmeng.pinduoduo.app_pay.core.a.a.a(new com.xunmeng.pinduoduo.pay_core.paycheck.b(str, payResult, payParam), this);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
    public boolean b() {
        BaseFragment baseFragment = this.g;
        if (baseFragment != null && baseFragment.isAdded()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
    public Object c() {
        BaseFragment baseFragment = this.g;
        if (baseFragment != null) {
            return baseFragment.getTag();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
    public void f(Exception exc) {
        String str;
        if (exc != null) {
            str = l.s(exc);
        } else {
            str = "exception null";
        }
        Logger.logI("Pay.OrderPayCheckUtil", "[payCheck] exception: " + str, "0");
        this.h.e(this.i, false);
        j("fail");
    }

    public b(BaseFragment baseFragment, a aVar) {
        this.g = baseFragment;
        this.h = aVar;
    }

    private void j(String str) {
        if (com.xunmeng.pinduoduo.app_pay.a.u() && this.i.isSdkPay()) {
            d.c(this.i.getPaymentType(), this.i, str);
        }
    }
}
