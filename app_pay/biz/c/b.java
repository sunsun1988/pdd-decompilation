package com.xunmeng.pinduoduo.app_pay.biz.c;

import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.interfaces.c;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends a {
    public static com.android.efix.a m;
    private final com.xunmeng.pinduoduo.pay_core.interfaces.c n;
    private final LoadingViewHolder o;
    private int p;
    private boolean q;
    private int r;
    private boolean s;
    private final boolean t;
    private boolean u;
    private boolean v;

    @Override // com.xunmeng.pinduoduo.pay_core.a.b
    public void b() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, m, false, 20744).f1422a) {
            return;
        }
        boolean z2 = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729z\u0005\u0007%s", "0", Boolean.valueOf(this.s));
        if (this.s) {
            f(ImString.getString((int) R.string.app_pay_guide_other_payment_type_signed_loading), LoadingType.MULTILINE_MESSAGE);
            return;
        }
        z2 = (!this.t || this.q) ? false : false;
        if (com.xunmeng.pinduoduo.pay_core.c.a(this.p)) {
            if (this.q) {
                if (this.r == 0) {
                    this.n.b(this.p);
                }
            } else if (this.p != 17 || this.v) {
                this.o.hideLoading();
                this.n.a(new c.a(this.f7645a, (ViewGroup) this.l).g(ImString.getString((int) R.string.app_pay_payment_credit_pay_result)).h(this.p));
                if (!z && !this.u) {
                    this.o.hideLoading();
                    this.o.showLoading(this.l, com.pushsdk.a.d, LoadingType.BLACK);
                    return;
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729M", "0");
        }
        z = z2;
        if (!z) {
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.a.b
    public void c() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 20746).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072af\u0005\u0007%s", "0", Boolean.valueOf(this.s));
        if (this.s) {
            return;
        }
        if (!com.xunmeng.pinduoduo.pay_core.c.a(this.p)) {
            if (this.q) {
                if (this.r == 0) {
                    this.n.b(this.p);
                    return;
                }
                return;
            }
            c.a h = new c.a(this.f7645a, (ViewGroup) this.l).h(this.p);
            if (this.r != 0) {
                h.g(com.xunmeng.pinduoduo.app_pay.biz.d.a.d(this.p));
            }
            if (this.p == 13) {
                h.g(ImString.getString((int) R.string.app_pay_bank_transfer_tip));
            }
            this.o.hideLoading();
            this.n.a(h);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072as", "0");
    }

    @Override // com.xunmeng.pinduoduo.pay_core.a.b
    public void d() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 20752).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072at", "0");
        this.n.d();
        this.o.hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.c.a, com.xunmeng.pinduoduo.pay_core.a.b
    public void e(PayParam payParam) {
        if (com.android.efix.d.c(new Object[]{payParam}, this, m, false, 20743).f1422a) {
            return;
        }
        this.p = payParam.getPaymentType();
        this.q = h.g(payParam.getValueFromExtra("cycle_query_loading"));
        this.r = payParam.getToastStressOnFreePayType();
        this.v = payParam.isAlipayCreditSignStatus();
        this.s = h.g(payParam.getValueFromExtra("ddp_fail_guide_other_payment_type"));
        this.u = h.g(payParam.getValueFromExtra("skip_pappay_fail_popup"));
        Logger.logI("Pay.QuickPayCycleQueryLoadingAdapter", "[setPayParam] paymentType: %s, cycleQuery: %s, toastStressOnFreePayType: %s, isAliCreditOpen: %s, isUniDialog: %s", "0", Integer.valueOf(this.p), Boolean.valueOf(this.q), Integer.valueOf(this.r), Boolean.valueOf(this.v), Boolean.valueOf(this.t));
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.c.a, com.xunmeng.pinduoduo.pay_core.a.b
    public void f(String str, LoadingType loadingType) {
        if (com.android.efix.d.c(new Object[]{str, loadingType}, this, m, false, 20754).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aZ", "0");
        this.o.showLoading(this.l, str, loadingType);
    }

    public b(Fragment fragment, View view, PayParam payParam) {
        super(fragment, view);
        this.n = new com.xunmeng.pinduoduo.pay_ui.b.a();
        this.o = new LoadingViewHolder();
        e(payParam);
        this.t = com.xunmeng.pinduoduo.app_pay.c.e(payParam.getPayBiz());
    }
}
