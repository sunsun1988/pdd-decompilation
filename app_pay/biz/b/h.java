package com.xunmeng.pinduoduo.app_pay.biz.b;

import android.support.v4.app.FragmentActivity;
import android.view.Window;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionAdditional;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionResp;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h extends a {
    private final boolean r;

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void g(int i, boolean z, PayDecisionAdditional payDecisionAdditional) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007292\u0005\u0007%s", "0", this.e);
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729B", "0");
            q();
            return;
        }
        this.e.setPaymentType(i);
        this.e.addExtra("cycle_query", String.valueOf(true));
        if (this.r) {
            this.e.addExtra("cycle_query_loading", String.valueOf(true));
        }
        payContext.d().e(this.e);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729J", "0");
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, payContext).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void q() {
        if (this.b instanceof com.xunmeng.pinduoduo.app_pay.biz.a.n) {
            if (this.r) {
                ((com.xunmeng.pinduoduo.app_pay.biz.a.n) this.b).z(this.d);
            } else {
                ((com.xunmeng.pinduoduo.app_pay.biz.a.n) this.b).A(this.d);
            }
        } else if (this.b instanceof com.xunmeng.pinduoduo.app_pay.biz.a.m) {
            if (this.r) {
                ((com.xunmeng.pinduoduo.app_pay.biz.a.m) this.b).z(this.d);
            } else {
                ((com.xunmeng.pinduoduo.app_pay.biz.a.m) this.b).f(this.d);
            }
        } else {
            this.b.b(this.d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bH", "0");
        }
    }

    private void t() {
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bI", "0");
            return;
        }
        com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        d.d();
        d.k();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void h() {
        int i;
        final com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ah", "0");
            q();
            return;
        }
        final com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        t();
        Window f = payContext.f();
        if (f() && f != null) {
            FragmentActivity activity = this.f7634a.getActivity();
            if (this.r) {
                i = R.string.app_pay_signed_pay_failed_wx_credit_sign_in_pay_toast;
            } else {
                i = R.string.app_pay_failed_wx_credit_sign_in_pay_toast;
            }
            ActivityToastUtil.showActivityToastWithWindow(activity, f, ImString.getString(i));
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).postDelayed("Pay.SceneDecisionProcessor#wxCreditSignInPay", new Runnable(this, d, payContext) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.i

                /* renamed from: a  reason: collision with root package name */
                private final h f7640a;
                private final com.xunmeng.pinduoduo.pay_core.a.b b;
                private final com.xunmeng.pinduoduo.pay_core.a.a c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7640a.p(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7640a = this;
                    this.b = d;
                    this.c = payContext;
                }
            }, 1500L);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ao", "0");
        q();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void i() {
        if (this.c.getPayContext() == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072b1", "0");
            q();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072b9", "0");
        t();
        if (this.r) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bD", "0");
            m(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.j

                /* renamed from: a  reason: collision with root package name */
                private final h f7641a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7641a.q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7641a = this;
                }
            });
            return;
        }
        q();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void k(int i, boolean z, String str) {
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072b1", "0");
            q();
            return;
        }
        t();
        this.e.setPaymentType(i);
        if (this.r) {
            this.e.addExtra("distribute_to_normal_pay", String.valueOf(true));
        }
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, payContext).h();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void l(PayDecisionResp payDecisionResp) {
        this.e.addExtra("forbid_pappay", String.valueOf(payDecisionResp.forbidPappay));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(com.xunmeng.pinduoduo.pay_core.a.b bVar, com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        this.e.setPaymentType(12);
        this.e.setScoreSignStatus(false);
        this.e.addExtra("sign_scene", "27");
        this.e.addExtra("direct_query_pay_score_sign", String.valueOf(true));
        this.e.addExtra("wx_credit_in_pay", String.valueOf(true));
        this.e.addExtra("cycle_query_loading", String.valueOf(false));
        this.e.addExtra("ddp_fail_guide_other_payment_type", String.valueOf(false));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cb", "0");
        bVar.e(this.e);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cc", "0");
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, aVar).h();
    }

    public h(BaseFragment baseFragment, com.xunmeng.pinduoduo.app_pay.biz.a.i iVar, IPaymentService iPaymentService, PayResult payResult, PayParam payParam, boolean z) {
        super(baseFragment, iVar, iPaymentService, payResult, payParam);
        this.r = z;
    }
}
