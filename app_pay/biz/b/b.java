package com.xunmeng.pinduoduo.app_pay.biz.b;

import android.text.TextUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionAdditional;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_ui.a.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends a {
    private final boolean t;

    private void u(com.xunmeng.pinduoduo.pay_core.a.b bVar) {
        if (this.t) {
            bVar.d();
        } else {
            bVar.k();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void g(int i, boolean z, PayDecisionAdditional payDecisionAdditional) {
        final com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728E", "0");
            s();
            return;
        }
        this.e.setPaymentType(i);
        this.e.addExtra("cycle_query", String.valueOf(true));
        final com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        d.e(this.e);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729j", "0");
        if (this.t) {
            new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, payContext).h();
            return;
        }
        String payResultString = this.d.getPayResultString();
        if (!TextUtils.isEmpty(payResultString)) {
            d.j(payResultString);
        }
        com.xunmeng.pinduoduo.app_pay.f.b("SKUCheckoutPaymentCallback#execPaymentNextAppId", new Runnable(this, d, payContext) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.c

            /* renamed from: a  reason: collision with root package name */
            private final b f7636a;
            private final com.xunmeng.pinduoduo.pay_core.a.b b;
            private final com.xunmeng.pinduoduo.pay_core.a.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f7636a.r(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7636a = this;
                this.b = d;
                this.c = payContext;
            }
        }, 600L);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void h() {
        final com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729k", "0");
            s();
            return;
        }
        final com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        u(d);
        com.xunmeng.pinduoduo.pay_ui.a.a aVar = new com.xunmeng.pinduoduo.pay_ui.a.a();
        aVar.f18918a = this.d.getPayResultString();
        new com.xunmeng.pinduoduo.pay_ui.a.b(aVar, new b.a() { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.b.1
            @Override // com.xunmeng.pinduoduo.pay_ui.a.b.a
            public void d() {
                b.this.e.setPaymentType(12);
                b.this.e.setScoreSignStatus(false);
                b.this.e.addExtra("sign_scene", "55");
                b.this.e.addExtra("direct_query_pay_score_sign", String.valueOf(true));
                b.this.e.addExtra("wx_credit_in_pay", String.valueOf(true));
                b.this.e.addExtra("cycle_query_loading", String.valueOf(false));
                b.this.e.addExtra("ddp_fail_guide_other_payment_type", String.valueOf(false));
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007299", "0");
                d.e(b.this.e);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000729a", "0");
                new com.xunmeng.pinduoduo.app_pay.core.f(b.this.f7634a, b.this.e, payContext).h();
            }

            @Override // com.xunmeng.pinduoduo.pay_ui.a.b.a
            public void e() {
                b.this.d.errorAction = -32;
                b.this.s();
            }
        }, 1).b(this.f7634a);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void i() {
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729k", "0");
            s();
            return;
        }
        u(payContext.d());
        if (this.t) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729Z", "0");
            s();
            return;
        }
        m(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.e

            /* renamed from: a  reason: collision with root package name */
            private final b f7638a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7638a.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7638a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void k(final int i, final boolean z, String str) {
        final com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729n", "0");
            s();
            return;
        }
        u(payContext.d());
        ActivityToastUtil.showCustomActivityToastWithWindow(this.f7634a.getActivity(), payContext.f(), str, 1100);
        com.xunmeng.pinduoduo.app_pay.f.b("Pay.SKUNormalPayDecisionProcessor#distributePapToNormalPay", new Runnable(this, i, z, payContext) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.d

            /* renamed from: a  reason: collision with root package name */
            private final b f7637a;
            private final int b;
            private final boolean c;
            private final com.xunmeng.pinduoduo.pay_core.a.a d;

            @Override // java.lang.Runnable
            public void run() {
                this.f7637a.q(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7637a = this;
                this.b = i;
                this.c = z;
                this.d = payContext;
            }
        }, 1100L);
    }

    /* renamed from: p */
    public void s() {
        if (this.b instanceof com.xunmeng.pinduoduo.app_pay.biz.a.n) {
            ((com.xunmeng.pinduoduo.app_pay.biz.a.n) this.b).A(this.d);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072a0", "0");
        this.b.b(this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(int i, boolean z, com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        this.e.addExtra("prepay_delay_loading", String.valueOf(true));
        this.e.setPaymentType(i);
        this.e.addExtra("distribute_to_normal_pay", String.valueOf(true));
        this.e.addExtra("forbid_pappay", String.valueOf(z));
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, aVar).h();
    }

    public b(BaseFragment baseFragment, com.xunmeng.pinduoduo.app_pay.biz.a.i iVar, IPaymentService iPaymentService, PayResult payResult, PayParam payParam) {
        super(baseFragment, iVar, iPaymentService, payResult, payParam);
        this.t = com.xunmeng.pinduoduo.aop_defensor.h.g(payParam.getValueFromExtra("ddp_cancel_guide_other_payment_type"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(com.xunmeng.pinduoduo.pay_core.a.b bVar, com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        u(bVar);
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, aVar).h();
    }
}
