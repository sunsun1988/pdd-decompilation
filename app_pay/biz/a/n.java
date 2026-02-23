package com.xunmeng.pinduoduo.app_pay.biz.a;

import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n extends a {
    private boolean I;

    private void J(com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        if (!this.I) {
            this.I = true;
            aVar.d().i(ImString.getString((int) R.string.pay_core_pap_pay_ddp), "ea04", "#FFFFFF");
        }
    }

    public void A(PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728N", "0");
        super.d(payResult);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.a
    public void d(PayResult payResult) {
        boolean z;
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.k.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728t", "0");
            super.d(payResult);
            return;
        }
        int f = com.xunmeng.pinduoduo.app_pay.c.f(this.i, payResult);
        if (payResult.getPayResult() == 3 && this.i.getPayCancelDecisionFlag() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (f == 4) {
            this.i.addExtra("ddp_fail_guide_other_payment_type", String.valueOf(true));
            J(payContext);
            C(new com.xunmeng.pinduoduo.app_pay.biz.b.b(this.g, this, this.k, payResult, this.i), 1);
        } else if (f == 3) {
            this.i.addExtra("ddp_cancel_guide_other_payment_type", String.valueOf(true));
            com.xunmeng.pinduoduo.app_pay.biz.b.b bVar = new com.xunmeng.pinduoduo.app_pay.biz.b.b(this.g, this, this.k, payResult, this.i);
            bVar.n();
            C(bVar, 5);
        } else if (f == 2) {
            this.i.addExtra("ddp_cancel_guide_other_payment_type", String.valueOf(true));
            com.xunmeng.pinduoduo.app_pay.biz.b.b bVar2 = new com.xunmeng.pinduoduo.app_pay.biz.b.b(this.g, this, this.k, payResult, this.i);
            bVar2.n();
            C(bVar2, 6);
        } else if (z) {
            com.xunmeng.pinduoduo.app_pay.biz.b.f fVar = new com.xunmeng.pinduoduo.app_pay.biz.b.f(this.g, this, this.k, payResult, this.i);
            fVar.n();
            C(fVar, 4);
        } else {
            super.d(payResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.a, com.xunmeng.pinduoduo.app_pay.biz.a.o
    public void e(PayResult payResult) {
        boolean z;
        boolean z2;
        ErrorInfo errorInfo = payResult.errorInfo;
        if (errorInfo != null && errorInfo.isSignedPayFailed()) {
            z = true;
        } else {
            z = false;
        }
        if (this.i.getDistributePapToNormalPayExpFlag() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (com.xunmeng.pinduoduo.app_pay.biz.b.g.a(payResult, this.i, this)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728b", "0");
            D(payResult, z);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728s\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z2 && z) {
            C(new com.xunmeng.pinduoduo.app_pay.biz.b.k(this.g, this, this.k, payResult, this.i), 3);
        } else {
            z(payResult);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.i
    protected void t(Message0 message0) {
        com.xunmeng.pinduoduo.pay_core.a.a payContext;
        boolean equals = TextUtils.equals("ddpay_fail_guide_other_payment_type", message0.name);
        boolean equals2 = TextUtils.equals(com.xunmeng.pinduoduo.pay_core.f.e("Pay.SKUCheckoutPaymentCallback", message0.payload, "prepay_id"), this.i.getValueFromExtra("ddpay_prepay_id"));
        if (equals && equals2 && (payContext = this.k.getPayContext()) != null) {
            J(payContext);
        }
    }

    public void z(PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728M", "0");
        super.e(payResult);
    }

    public n(BaseFragment baseFragment, Window window, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        super(baseFragment, window, view, payParam, aVar, iPaymentService);
        if (payParam.getPaymentType() == 10) {
            s("ddpay_fail_guide_other_payment_type");
        }
    }

    public n(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        super(baseFragment, view, payParam, aVar, iPaymentService);
    }
}
