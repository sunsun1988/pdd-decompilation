package com.xunmeng.pinduoduo.app_pay.biz.b;

import android.text.TextUtils;
import android.view.Window;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionAdditional;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k extends a {
    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void g(int i, boolean z, PayDecisionAdditional payDecisionAdditional) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007290\u0005\u0007%s", "0", this.e);
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729D", "0");
            r();
            return;
        }
        this.e.setPaymentType(i);
        this.e.addExtra("cycle_query", String.valueOf(true));
        this.e.addExtra("cycle_query_loading", String.valueOf(true));
        payContext.d().e(this.e);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729E", "0");
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, payContext).h();
    }

    private void t(com.xunmeng.pinduoduo.pay_core.a.a aVar, int i, boolean z) {
        this.e.setPaymentType(i);
        this.e.addExtra("distribute_to_normal_pay", String.valueOf(true));
        this.e.addExtra("forbid_pappay", String.valueOf(z));
        if (i == 10 && this.e.getDistributePapToNormalPayExpFlag() == 2) {
            this.e.addExtra("skip_pappay_fail_popup", String.valueOf(true));
            Map<String, String> extra = this.e.getExtra();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "skip_pappay_fail_popup", "1");
            if (extra != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(extra, "front_extra_params", JSONFormatUtils.toJson(hashMap));
            } else {
                this.e.addExtra("front_extra_params", JSONFormatUtils.toJson(hashMap));
            }
        }
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, aVar).h();
    }

    private void u() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072b4", "0");
        m(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.n

            /* renamed from: a  reason: collision with root package name */
            private final k f7644a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7644a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7644a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void r() {
        if (this.b instanceof com.xunmeng.pinduoduo.app_pay.biz.a.n) {
            ((com.xunmeng.pinduoduo.app_pay.biz.a.n) this.b).z(this.d);
            return;
        }
        this.b.b(this.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072b5", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void h() {
        final com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729F", "0");
            r();
            return;
        }
        final com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        d.d();
        Window f = payContext.f();
        if (f() && f != null) {
            ActivityToastUtil.showActivityToastWithWindow(this.f7634a.getActivity(), f, ImString.getString((int) R.string.app_pay_signed_pay_failed_wx_credit_sign_in_pay_toast));
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).postDelayed("Pay.SKUSignedPayDecisionProcessor#wxCreditSignInPay", new Runnable(this, d, payContext) { // from class: com.xunmeng.pinduoduo.app_pay.biz.b.l

                /* renamed from: a  reason: collision with root package name */
                private final k f7642a;
                private final com.xunmeng.pinduoduo.pay_core.a.b b;
                private final com.xunmeng.pinduoduo.pay_core.a.a c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7642a.q(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7642a = this;
                    this.b = d;
                    this.c = payContext;
                }
            }, 1500L);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729H", "0");
        r();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    public void i() {
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.c.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aj", "0");
            r();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ak", "0");
        payContext.d().d();
        if (com.xunmeng.pinduoduo.aop_defensor.h.g(this.e.getValueFromExtra("ddp_cancel_guide_other_payment_type"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072am", "0");
            r();
            return;
        }
        u();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    @Override // com.xunmeng.pinduoduo.app_pay.biz.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(final int r8, final boolean r9, java.lang.String r10) {
        /*
            r7 = this;
            com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService r0 = r7.c
            com.xunmeng.pinduoduo.pay_core.a.a r3 = r0.getPayContext()
            java.lang.String r0 = ""
            if (r3 != 0) goto L15
            java.lang.String r8 = "\u0005\u00072aj"
            java.lang.String r9 = "0"
            com.xunmeng.core.log.Logger.logI(r0, r8, r9)
            r7.r()
            return
        L15:
            com.xunmeng.pinduoduo.pay_core.a.b r1 = r3.d()
            r1.d()
            com.xunmeng.pinduoduo.pay_core.common.PayParam r1 = r7.e
            int r1 = r1.getDistributePapToNormalPayExpFlag()
            r2 = 2
            r4 = 0
            r5 = 1
            if (r1 != r2) goto L2a
            r1 = 0
            r4 = 1
            goto L34
        L2a:
            r6 = 3
            if (r1 != r6) goto L33
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            r1 = r1 ^ r5
            goto L34
        L33:
            r1 = 0
        L34:
            if (r8 == r5) goto L58
            if (r8 == r2) goto L50
            r2 = 5
            if (r8 == r2) goto L58
            switch(r8) {
                case 8: goto L58;
                case 9: goto L48;
                case 10: goto L40;
                default: goto L3e;
            }
        L3e:
            r2 = r0
            goto L5f
        L40:
            r2 = 2131758785(0x7f100ec1, float:1.9148544E38)
            java.lang.String r2 = com.xunmeng.pinduoduo.util.ImString.getString(r2)
            goto L5f
        L48:
            r2 = 2131758789(0x7f100ec5, float:1.9148552E38)
            java.lang.String r2 = com.xunmeng.pinduoduo.util.ImString.getString(r2)
            goto L5f
        L50:
            r2 = 2131758786(0x7f100ec2, float:1.9148546E38)
            java.lang.String r2 = com.xunmeng.pinduoduo.util.ImString.getString(r2)
            goto L5f
        L58:
            r2 = 2131758784(0x7f100ec0, float:1.9148542E38)
            java.lang.String r2 = com.xunmeng.pinduoduo.util.ImString.getString(r2)
        L5f:
            if (r4 == 0) goto L63
            r4 = r2
            goto L64
        L63:
            r4 = r0
        L64:
            if (r1 == 0) goto L86
            com.xunmeng.pinduoduo.base.fragment.BaseFragment r0 = r7.f7634a
            android.support.v4.app.FragmentActivity r0 = r0.getActivity()
            android.view.Window r1 = r3.f()
            r2 = 1100(0x44c, float:1.541E-42)
            com.aimi.android.common.util.ActivityToastUtil.showCustomActivityToastWithWindow(r0, r1, r10, r2)
            com.xunmeng.pinduoduo.app_pay.biz.b.m r10 = new com.xunmeng.pinduoduo.app_pay.biz.b.m
            r1 = r10
            r2 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = 1100(0x44c, double:5.435E-321)
            java.lang.String r0 = "Pay.SKUSignedPayDecisionProcessor#distributePapToNormalPay"
            com.xunmeng.pinduoduo.app_pay.f.b(r0, r10, r8)
            goto L89
        L86:
            r7.s(r3, r4, r8, r9)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_pay.biz.b.k.j(int, boolean, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(com.xunmeng.pinduoduo.pay_core.a.a aVar, String str, int i, boolean z) {
        this.e.addExtra("prepay_delay_loading", String.valueOf(true));
        s(aVar, str, i, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(com.xunmeng.pinduoduo.pay_core.a.b bVar, com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        this.e.setPaymentType(12);
        this.e.setScoreSignStatus(false);
        this.e.addExtra("sign_scene", "27");
        this.e.addExtra("direct_query_pay_score_sign", String.valueOf(true));
        this.e.addExtra("wx_credit_in_pay", String.valueOf(true));
        this.e.addExtra("cycle_query_loading", String.valueOf(false));
        this.e.addExtra("ddp_fail_guide_other_payment_type", String.valueOf(false));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072b7", "0");
        bVar.e(this.e);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bF", "0");
        new com.xunmeng.pinduoduo.app_pay.core.f(this.f7634a, this.e, aVar).h();
    }

    private void s(com.xunmeng.pinduoduo.pay_core.a.a aVar, String str, int i, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            aVar.d().h(str, "e9e6");
        }
        t(aVar, i, z);
    }

    public k(BaseFragment baseFragment, com.xunmeng.pinduoduo.app_pay.biz.a.i iVar, IPaymentService iPaymentService, PayResult payResult, PayParam payParam) {
        super(baseFragment, iVar, iPaymentService, payResult, payParam);
    }
}
