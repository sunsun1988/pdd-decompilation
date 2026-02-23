package com.xunmeng.pinduoduo.app_pay.biz.a;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.d.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class i extends IPaymentService.a implements b.a {
    private final MessageReceiver f = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_pay.biz.a.i.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            i.this.t(message0);
        }
    };
    protected final BaseFragment g;
    protected final View h;
    protected final PayParam i;
    protected final IPaymentService.a j;
    protected final IPaymentService k;

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void c(PayParam payParam, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007281\u0005\u0007%s", "0", payParam.toString());
        this.j.c(payParam, bVar);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.d.b.a
    public void e(PayResult payResult, boolean z) {
        n(false);
        payResult.period = 7;
        payResult.orderPaid = z;
        m(payResult);
    }

    protected void o(PayResult payResult) {
        p(payResult, true);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public boolean a(com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727v", "0");
        return this.j.a(bVar);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void b(PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007283", "0");
        this.j.b(payResult);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void d(int i, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        Logger.logI("Pay.DecoratorPaymentCallback", "[updatePay] period: " + i, "0");
        this.j.d(i, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean l() {
        FragmentActivity activity = this.g.getActivity();
        if (this.g.isAdded() && activity != null && !activity.isFinishing()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007284", "0");
        u();
        this.j.b(payResult);
    }

    protected void n(boolean z) {
        com.xunmeng.pinduoduo.pay_core.a.a payContext = this.k.getPayContext();
        if (payContext == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007285", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007286\u0005\u0007%s", "0", Boolean.valueOf(z));
        com.xunmeng.pinduoduo.pay_core.a.b d = payContext.d();
        if (z) {
            d.f(com.pushsdk.a.d, LoadingType.BLACK);
        } else {
            d.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(PayResult payResult, boolean z) {
        if (z) {
            n(true);
        }
        new com.xunmeng.pinduoduo.app_pay.biz.d.b(this.g, this).a(this.i.getOrderSn(), payResult, this.i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(PayResult payResult, int i) {
        payResult.errorAction = i;
        if (com.xunmeng.pinduoduo.app_pay.a.F() && payResult.period == 52) {
            o(payResult);
        } else {
            m(payResult);
        }
    }

    protected void t(Message0 message0) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728C", "0");
    }

    public i(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        this.g = baseFragment;
        this.h = view;
        this.i = payParam;
        this.j = aVar;
        this.k = iPaymentService;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q(PayResult payResult, String str) {
        if (!l()) {
            Logger.logI("Pay.DecoratorPaymentCallback", "[notShowDialogWhenContextNotAvailable] dialog scene: " + str, "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dialog_scene", str);
            com.xunmeng.pinduoduo.app_pay.e.l(60073, "上下文不可用导致业务弹窗失败", hashMap);
            r(payResult, -4);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s(String str) {
        MessageCenter.getInstance().register(this.f, str);
    }

    protected void u() {
        MessageCenter.getInstance().unregister(this.f);
    }
}
