package com.xunmeng.pinduoduo.app_pay.biz.a;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionAdditional;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionResp;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m extends o {
    private void A(final com.xunmeng.pinduoduo.app_pay.biz.b.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728j", "0");
        new com.xunmeng.pinduoduo.app_pay.biz.e.a(new com.xunmeng.pinduoduo.app_pay.biz.e.b() { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.m.1
            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void c(int i, boolean z, PayDecisionAdditional payDecisionAdditional) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728d\u0005\u0007%s", "0", Integer.valueOf(i));
                aVar.g(i, z, payDecisionAdditional);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void d() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728e", "0");
                aVar.i();
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void f(int i, boolean z, String str) {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.c(this, i, z, str);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void g(int i, boolean z, String str) {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.d(this, i, z, str);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void h(int i, boolean z, String str) {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.e(this, i, z, str);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void i(PayDecisionResp payDecisionResp) {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.f(this, payDecisionResp);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void e() {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.b(this);
            }
        }).a(this.i, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.o
    public void e(PayResult payResult) {
        boolean z;
        ErrorInfo errorInfo = payResult.errorInfo;
        if (errorInfo != null && errorInfo.isSignedPayFailed()) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727N\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (com.xunmeng.pinduoduo.app_pay.biz.b.g.a(payResult, this.i, this)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728i", "0");
            D(payResult, z);
        } else if (TextUtils.isEmpty(this.i.getValueFromExtra("poll_scene"))) {
            super.e(payResult);
        } else {
            B(payResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.j
    public void c(PayResult payResult) {
        boolean z = true;
        if ((payResult.getPayResult() == 3 && this.i.getPayCancelDecisionFlag() == 1) ? false : false) {
            com.xunmeng.pinduoduo.app_pay.biz.b.f fVar = new com.xunmeng.pinduoduo.app_pay.biz.b.f(this.g, this, this.k, payResult, this.i);
            fVar.n();
            A(fVar);
            return;
        }
        super.c(payResult);
    }

    public m(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        super(baseFragment, view, payParam, aVar, iPaymentService);
    }

    public void f(PayResult payResult) {
        super.c(payResult);
    }

    public void z(PayResult payResult) {
        super.m(payResult);
    }
}
