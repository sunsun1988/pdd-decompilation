package com.xunmeng.pinduoduo.app_pay.biz.a;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionAdditional;
import com.xunmeng.pinduoduo.app_pay.biz.entity.PayDecisionResp;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o extends j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(PayResult payResult, View view) {
        r(payResult, -2);
    }

    private void A(PayResult payResult, Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aa", "0");
        Map<String, String> extra = this.i.getExtra();
        if (map != null && !map.isEmpty()) {
            if (extra == null) {
                this.i.setExtra(map);
            } else {
                extra.putAll(map);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ax\u0005\u0007%s", "0", this.i);
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.k.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ay", "0");
            r(payResult, -2);
            return;
        }
        new com.xunmeng.pinduoduo.app_pay.core.f(this.g, this.i, payContext).h();
    }

    private Map<String, String> z(PayResult payResult) {
        String str = "0";
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729R", "0");
        HashMap hashMap = new HashMap();
        ErrorInfo errorInfo = payResult.errorInfo;
        if (errorInfo == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729S", "0");
            return hashMap;
        }
        if (com.xunmeng.pinduoduo.pay_core.common.a.a.a(errorInfo)) {
            str = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "change_card_pay", str);
        JSONObject c = com.xunmeng.pinduoduo.pay_core.common.a.a.c(errorInfo);
        if (c != null) {
            Iterator<String> keys = c.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = c.opt(next);
                if (opt != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, next, opt.toString());
                }
            }
        }
        if (com.xunmeng.pinduoduo.pay_core.common.a.a.b(errorInfo)) {
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "skip_pappay_fail_popup", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "front_extra_params", JSONFormatUtils.toJson(hashMap2));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pap_pay_fail_code", com.xunmeng.pinduoduo.pay_core.common.a.a.d(errorInfo));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void B(final PayResult payResult) {
        String string;
        if (q(payResult, "signed_pay_error")) {
            return;
        }
        if (this.i.getPaymentType() != 10 && !com.xunmeng.pinduoduo.pay_core.c.a(this.i.getPaymentType())) {
            if (this.i.getPaymentType() == 2) {
                string = ImString.getString((int) R.string.app_pay_wx_signed_pay_error_default_content);
            } else {
                r(payResult, -2);
                return;
            }
        } else if (payResult.errorInfo != null && !TextUtils.isEmpty(payResult.errorInfo.getMsg())) {
            string = payResult.errorInfo.getMsg();
        } else {
            string = ImString.getString((int) R.string.app_pay_signed_pay_failed);
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.p

            /* renamed from: a  reason: collision with root package name */
            private final o f7630a;
            private final PayResult b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f7630a.H(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7630a = this;
                this.b = payResult;
            }
        };
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728u", "0");
        AlertDialogHelper.build(this.g.getContext()).title(string).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_pay_wx_signed_pay_error_cancel)).onConfirm(onClickListener).setOnCloseBtnClickListener(onClickListener).cancelable(false).canceledOnTouchOutside(false).show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void C(final com.xunmeng.pinduoduo.app_pay.biz.b.a aVar, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aS", "0");
        new com.xunmeng.pinduoduo.app_pay.biz.e.a(new com.xunmeng.pinduoduo.app_pay.biz.e.b() { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.o.1
            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void c(int i2, boolean z, PayDecisionAdditional payDecisionAdditional) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728p\u0005\u0007%s", "0", Integer.valueOf(i2));
                aVar.g(i2, z, payDecisionAdditional);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void g(int i2, boolean z, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728Q\u0005\u0007%s", "0", Integer.valueOf(i2));
                aVar.j(i2, z, str);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void h(int i2, boolean z, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728R\u0005\u0007%s", "0", Integer.valueOf(i2));
                aVar.k(i2, z, str);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void d() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000728S", "0");
                aVar.i();
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void e() {
                aVar.h();
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void i(PayDecisionResp payDecisionResp) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007294", "0");
                aVar.l(payDecisionResp);
            }

            @Override // com.xunmeng.pinduoduo.app_pay.biz.e.b
            public void f(int i2, boolean z, String str) {
                com.xunmeng.pinduoduo.app_pay.biz.e.c.c(this, i2, z, str);
            }
        }).a(this.i, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D(PayResult payResult, boolean z) {
        String payDecisionStrategyScene = this.i.getPayDecisionStrategyScene();
        Logger.logI("Pay.SignedPayPaymentCallback", "[sceneDecisionGuide] scene: " + payDecisionStrategyScene + " is sign pay failed: " + z, "0");
        this.i.addExtra("poll_scene", payDecisionStrategyScene);
        C(new com.xunmeng.pinduoduo.app_pay.biz.b.h(this.g, this, this.k, payResult, this.i, z), -99);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(PayResult payResult, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aT", "0");
        r(payResult, -2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(PayResult payResult, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aU", "0");
        r(payResult, -2);
        NewEventTrackerUtils.with(this.g).click().pageElSn(4552041).track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(PayResult payResult, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aV", "0");
        A(payResult, z(payResult));
        NewEventTrackerUtils.with(this.g).click().pageElSn(4552042).track();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.a.j, com.xunmeng.pinduoduo.app_pay.biz.a.i, com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void b(PayResult payResult) {
        if (payResult.period == 52 && payResult.getPayResult() != 1) {
            e(payResult);
        } else {
            super.b(payResult);
        }
    }

    private boolean f(final PayResult payResult) {
        if (payResult.getPaymentType() != 10) {
            return false;
        }
        ErrorInfo errorInfo = payResult.errorInfo;
        if (errorInfo == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728K", "0");
            return false;
        } else if (!com.xunmeng.pinduoduo.pay_core.common.a.a.a(errorInfo)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728L", "0");
            return false;
        } else if (!l()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007298", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dialog_scene", "change_card_pay");
            com.xunmeng.pinduoduo.app_pay.e.l(60073, "上下文不可用导致业务弹窗失败", hashMap);
            return false;
        } else if (com.xunmeng.pinduoduo.pay_core.common.a.a.b(errorInfo)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729u", "0");
            this.i.addExtra("skip_pappay_fail_popup", String.valueOf(true));
            A(payResult, z(payResult));
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729v", "0");
            NewEventTrackerUtils.with(this.g).pageElSn(4552040).impr().track();
            AlertDialogHelper.build(this.g.getContext()).title(errorInfo.getMsg()).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_pay_signed_pay_failed_change_card_pay)).cancel().onConfirm(new View.OnClickListener(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.q

                /* renamed from: a  reason: collision with root package name */
                private final o f7631a;
                private final PayResult b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7631a.G(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7631a = this;
                    this.b = payResult;
                }
            }).onCancel(new View.OnClickListener(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.r

                /* renamed from: a  reason: collision with root package name */
                private final o f7632a;
                private final PayResult b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7632a.F(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7632a = this;
                    this.b = payResult;
                }
            }).setOnCloseBtnClickListener(new View.OnClickListener(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.s

                /* renamed from: a  reason: collision with root package name */
                private final o f7633a;
                private final PayResult b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7633a.E(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7633a = this;
                    this.b = payResult;
                }
            }).cancelable(false).canceledOnTouchOutside(false).show();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(PayResult payResult) {
        if (f(payResult)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728a", "0");
        } else if (com.xunmeng.pinduoduo.aop_defensor.h.g(this.i.getValueFromExtra("only_show_ddp_change_card_dialog"))) {
            r(payResult, -4);
        } else {
            B(payResult);
        }
    }

    public o(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        super(baseFragment, view, payParam, aVar, iPaymentService);
    }
}
