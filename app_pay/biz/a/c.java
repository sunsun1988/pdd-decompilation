package com.xunmeng.pinduoduo.app_pay.biz.a;

import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.d.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends IPaymentService.a implements b.a {
    private final BaseFragment i;
    private final View j;
    private final PayParam k;
    private final IPaymentService.a l;
    private final com.xunmeng.pinduoduo.pay_core.a.b m;

    private void q(PayResult payResult) {
        r(payResult, false);
    }

    private boolean s(final PayResult payResult, boolean z) {
        boolean z2 = false;
        if (!z && com.xunmeng.pinduoduo.pay_core.c.a(payResult.getPaymentType())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072c2", "0");
            com.xunmeng.pinduoduo.pay_core.widget.a.a(this.i.getContext(), this.j, payResult.getPaymentType(), (com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("cycle_query")) || com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("wx_credit_in_pay"))) ? true : true, new ICommonCallBack(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.g

                /* renamed from: a  reason: collision with root package name */
                private final c f7623a;
                private final PayResult b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f7623a.g(this.b, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7623a = this;
                    this.b = payResult;
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void d(int i, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007288\u0005\u0007%s", "0", Integer.valueOf(i));
        IPaymentService.a aVar = this.l;
        if (aVar != null) {
            aVar.d(i, bVar);
        }
        if (i != 6) {
            if (i != 51) {
                if (i != 53) {
                    if (i != 91) {
                        if (i == 92) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u000729r", "0");
                            this.m.d();
                            return;
                        }
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000729q", "0");
                    this.m.c();
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728x", "0");
                this.m.c();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728I", "0");
            this.m.c();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729b", "0");
        if (com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("skip_pappay_fail_popup"))) {
            PddHandler newMainHandler = ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet);
            com.xunmeng.pinduoduo.pay_core.a.b bVar2 = this.m;
            bVar2.getClass();
            newMainHandler.postDelayed("Pay.CommonPaymentCallback#skipPappayFailPopup", d.a(bVar2), 500L);
        } else {
            this.m.d();
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("wx_credit_sign_failed_to_pay"));
        boolean g2 = com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("distribute_to_normal_pay"));
        if (g2 || g) {
            if (com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("skip_pappay_fail_popup"))) {
                PddHandler newMainHandler2 = ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet);
                com.xunmeng.pinduoduo.pay_core.a.b bVar3 = this.m;
                bVar3.getClass();
                newMainHandler2.postDelayed("Pay.CommonPaymentCallback#skipPappayFailPopupDistributePapToNormalPay", e.a(bVar3), 500L);
            } else {
                this.m.k();
            }
        }
        if ((g || g2) && this.k.getPaymentType() != 10) {
            this.m.f(com.pushsdk.a.d, LoadingType.BLACK);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.d.b.a
    public void e(PayResult payResult, boolean z) {
        boolean z2 = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aP\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(payResult.period), Boolean.valueOf(z));
        payResult.orderPaid = z;
        if (z && payResult.period == 52) {
            com.xunmeng.pinduoduo.app_pay.c.c(this.i, this.k);
            com.xunmeng.pinduoduo.app_pay.c.d(this.k, payResult);
            z2 = true;
        }
        payResult.period = 7;
        r(payResult, z2);
    }

    private void n(PayResult payResult) {
        boolean z;
        boolean z2;
        boolean z3;
        ErrorInfo errorInfo = payResult.errorInfo;
        if (errorInfo != null && errorInfo.isSignedPayFailed()) {
            z = true;
        } else {
            z = false;
        }
        if (z && payResult.period == 52 && com.xunmeng.pinduoduo.pay_core.common.a.a.b(errorInfo) && this.k.getPaymentType() == 10) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && payResult.getPayResult() == 2 && payResult.period == 52 && this.k.getDistributePapToNormalPayExpFlag() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean a2 = com.xunmeng.pinduoduo.app_pay.biz.b.g.a(payResult, this.k, this.l);
        if (!z2 && !z3 && !a2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072a8", "0");
            this.m.d();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072a7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(a2));
    }

    private void o(final PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aB", "0");
        com.xunmeng.pinduoduo.pay_core.widget.a.a(this.i.getContext(), this.j, payResult.getPaymentType(), com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("cycle_query")), new ICommonCallBack(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.f

            /* renamed from: a  reason: collision with root package name */
            private final c f7622a;
            private final PayResult b;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f7622a.h(this.b, i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7622a = this;
                this.b = payResult;
            }
        });
    }

    private void p(PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aO", "0");
        new com.xunmeng.pinduoduo.app_pay.biz.d.b(this.i, this).a(this.k.getOrderSn(), payResult, this.k);
    }

    private void r(PayResult payResult, boolean z) {
        boolean z2 = payResult.orderPaid;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bi\u0005\u0007%s", "0", Boolean.valueOf(z2));
        if (z2) {
            com.xunmeng.pinduoduo.app_pay.c.b();
            if (s(payResult, z)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072bt", "0");
                IPaymentService.a aVar = this.l;
                if (aVar != null) {
                    aVar.d(7, com.xunmeng.pinduoduo.pay_core.common.b.f(this.k.getPaymentType()));
                    return;
                }
                return;
            } else if (!z && t(payResult)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072bR", "0");
                IPaymentService.a aVar2 = this.l;
                if (aVar2 != null) {
                    aVar2.d(7, com.xunmeng.pinduoduo.pay_core.common.b.f(this.k.getPaymentType()));
                    return;
                }
                return;
            }
        }
        IPaymentService.a aVar3 = this.l;
        if (aVar3 != null) {
            aVar3.b(payResult);
        }
    }

    private boolean t(final PayResult payResult) {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(this.k.getValueFromExtra("cycle_query"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cw\u0005\u0007%s", "0", Boolean.valueOf(g));
        if (!g || payResult.getPaymentType() != 5) {
            return false;
        }
        com.xunmeng.pinduoduo.pay_core.widget.a.a(this.i.getContext(), this.j, payResult.getPaymentType(), true, new ICommonCallBack(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.h

            /* renamed from: a  reason: collision with root package name */
            private final c f7624a;
            private final PayResult b;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f7624a.f(this.b, i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7624a = this;
                this.b = payResult;
            }
        });
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cG", "0");
        return true;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public boolean a(com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727y", "0");
        IPaymentService.a aVar = this.l;
        if (aVar != null && !aVar.a(bVar)) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void b(PayResult payResult) {
        int i = payResult.period;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729V\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", payResult, Integer.valueOf(i), Boolean.valueOf(payResult.orderPaid));
        n(payResult);
        if (i == 52) {
            if (payResult.getPayResult() == 1) {
                o(payResult);
                return;
            } else {
                q(payResult);
                return;
            }
        }
        int f = com.xunmeng.pinduoduo.app_pay.c.f(this.k, payResult);
        if (com.xunmeng.pinduoduo.app_pay.c.a(payResult.period) && f <= 1) {
            p(payResult);
        } else {
            q(payResult);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void c(PayParam payParam, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727X", "0");
        IPaymentService.a aVar = this.l;
        if (aVar != null) {
            aVar.c(payParam, bVar);
        }
        this.m.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(PayResult payResult, int i, Object obj) {
        IPaymentService.a aVar = this.l;
        if (aVar != null) {
            aVar.b(payResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(PayResult payResult, int i, Object obj) {
        IPaymentService.a aVar = this.l;
        if (aVar != null) {
            aVar.b(payResult);
        }
    }

    public c(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, com.xunmeng.pinduoduo.pay_core.a.b bVar) {
        this.i = baseFragment;
        this.j = view;
        this.k = payParam;
        this.l = aVar;
        this.m = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(PayResult payResult, int i, Object obj) {
        p(payResult);
    }
}
