package com.xunmeng.pinduoduo.app_pay.core;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.biz.d.b;
import com.xunmeng.pinduoduo.app_pay.core.f;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public IPaymentService.a f7689a;
    public final BaseFragment b;
    public final com.xunmeng.pinduoduo.pay_core.a.a c;
    public final MessageReceiver d;
    public com.xunmeng.pinduoduo.interfaces.h f;
    private final PayParam i;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_pay.core.f$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 extends IPaymentService.a {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(PayResult payResult) {
            f.this.f7689a.b(payResult);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(int i, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
            f.this.f7689a.d(i, bVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(PayParam payParam, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
            f.this.f7689a.c(payParam, bVar);
        }

        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
        public void b(final PayResult payResult) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f.this.f7689a.b(payResult);
            } else {
                ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).post("Pay.PaymentPresenter#result", new Runnable(this, payResult) { // from class: com.xunmeng.pinduoduo.app_pay.core.i

                    /* renamed from: a  reason: collision with root package name */
                    private final f.AnonymousClass3 f7694a;
                    private final PayResult b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7694a.f(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7694a = this;
                        this.b = payResult;
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
        public void c(final PayParam payParam, final com.xunmeng.pinduoduo.pay_core.common.b bVar) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f.this.f7689a.c(payParam, bVar);
            } else {
                ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).post("Pay.PaymentPresenter#beforePay", new Runnable(this, payParam, bVar) { // from class: com.xunmeng.pinduoduo.app_pay.core.g

                    /* renamed from: a  reason: collision with root package name */
                    private final f.AnonymousClass3 f7692a;
                    private final PayParam b;
                    private final com.xunmeng.pinduoduo.pay_core.common.b c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7692a.h(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7692a = this;
                        this.b = payParam;
                        this.c = bVar;
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
        public void d(final int i, final com.xunmeng.pinduoduo.pay_core.common.b bVar) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f.this.f7689a.d(i, bVar);
            } else {
                ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet).post("Pay.PaymentPresenter#updatePay", new Runnable(this, i, bVar) { // from class: com.xunmeng.pinduoduo.app_pay.core.h

                    /* renamed from: a  reason: collision with root package name */
                    private final f.AnonymousClass3 f7693a;
                    private final int b;
                    private final com.xunmeng.pinduoduo.pay_core.common.b c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7693a.g(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7693a = this;
                        this.b = i;
                        this.c = bVar;
                    }
                });
            }
        }
    }

    private boolean j(PayResult payResult) {
        if (com.xunmeng.pinduoduo.app_pay.c.f(this.i, payResult) > 1) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.app_pay.a.B() && k(payResult)) {
            return false;
        }
        int i = payResult.period;
        if (i == 6) {
            return true;
        }
        if (i != 10) {
            if (i != 52) {
                if (i == 53) {
                    return true;
                }
                return false;
            } else if (payResult.getPayResult() == -1) {
                return true;
            } else {
                return false;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.h.g(this.i.getValueFromExtra("wx_credit_in_pay")) || com.xunmeng.pinduoduo.app_pay.a.P()) {
            return true;
        } else {
            return false;
        }
    }

    private void l(PayResult payResult) {
        int i;
        this.f7689a.b(payResult);
        if (com.xunmeng.pinduoduo.app_pay.a.x()) {
            com.xunmeng.pinduoduo.app_pay.c.d(this.i, payResult);
            return;
        }
        Message0 message0 = new Message0(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION);
        message0.put("order_sn", this.i.getOrderSn());
        if (1 == payResult.getPayResult()) {
            i = 2;
        } else {
            i = 0;
        }
        message0.put("pay_status", Integer.valueOf(i));
        MessageCenter.getInstance().send(message0);
        AMNotification.get().broadcast(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, message0.payload);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.biz.d.b.a
    public void e(PayResult payResult, boolean z) {
        if (z) {
            payResult.setPayResult(1);
            com.xunmeng.pinduoduo.app_pay.c.c(this.b, this.i);
        }
        payResult.orderPaid = z;
        l(payResult);
    }

    public void g(PayResult payResult) {
        boolean z;
        if (this.i.needPaycheck() && j(payResult)) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ci\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(payResult), Boolean.valueOf(z));
        if (z) {
            payResult.period = 7;
            new com.xunmeng.pinduoduo.app_pay.biz.d.b(this.b, this).a(this.i.getOrderSn(), payResult, this.i);
            return;
        }
        l(payResult);
    }

    public void h() {
        boolean z;
        boolean z2;
        BaseFragment baseFragment;
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cP", "0");
        if (this.f7689a == null) {
            this.f7689a = new IPaymentService.a();
        }
        if (this.i != null && (baseFragment = this.b) != null && baseFragment.isAdded()) {
            com.xunmeng.pinduoduo.pay_core.common.b n = n(this.i);
            if (!this.f7689a.a(n)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072dz", "0");
                HashMap hashMap = new HashMap();
                l.I(hashMap, "pay_param", String.valueOf(this.i));
                PayParam payParam = this.i;
                if (payParam != null) {
                    str = payParam.getOrderSn();
                } else {
                    str = "null";
                }
                l.I(hashMap, "order_sn", str);
                com.xunmeng.pinduoduo.app_pay.e.l(60048, "业务方主动停止支付", hashMap);
                return;
            }
            new com.xunmeng.pinduoduo.app_pay.core.cell.j(n, this.i, new AnonymousClass3(), this.b, this.c).dispatch();
            return;
        }
        boolean z3 = true;
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072cU\u0005\u0007%s", "0", String.valueOf(this.i));
        Object[] objArr = new Object[2];
        if (this.b == null) {
            z = true;
        } else {
            z = false;
        }
        objArr[0] = String.valueOf(z);
        BaseFragment baseFragment2 = this.b;
        if (baseFragment2 != null && baseFragment2.isAdded()) {
            z2 = true;
        } else {
            z2 = false;
        }
        objArr[1] = Boolean.valueOf(z2);
        Logger.logW("Pay.PaymentPresenter", "fragment is null: %s, is added: %s", "0", objArr);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "pay_param", String.valueOf(this.i));
        BaseFragment baseFragment3 = this.b;
        l.I(hashMap2, "fragment_valid", String.valueOf((baseFragment3 == null || !baseFragment3.isAdded()) ? false : false));
        com.xunmeng.pinduoduo.app_pay.e.l(60047, "fragment异常", hashMap2);
    }

    public f(BaseFragment baseFragment, PayParam payParam, com.xunmeng.pinduoduo.pay_core.a.a aVar) {
        MessageReceiver messageReceiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_pay.core.f.1
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                PayResult payResult;
                if (!f.this.b.isAdded()) {
                    return;
                }
                String e = com.xunmeng.pinduoduo.pay_core.f.e("Pay.PaymentPresenter", message0.payload, "pay_req_id");
                String e2 = f.this.c.e();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ch\u0005\u0007%s\u0005\u0007%s", "0", e, e2);
                if (com.xunmeng.pinduoduo.app_pay.a.v() && !l.R(e2, e)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072cQ", "0");
                    return;
                }
                if (l.R("message_pay_result", message0.name)) {
                    Object opt = message0.payload.opt("extra");
                    if (opt instanceof PayResult) {
                        payResult = (PayResult) opt;
                    } else if (opt instanceof PayResultInfo) {
                        PayResult payResult2 = new PayResult((PayResultInfo) opt);
                        payResult2.period = 6;
                        payResult = payResult2;
                    } else {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072cR", "0");
                        payResult = new PayResult();
                        payResult.setPayResult(-1);
                        payResult.setUndefineCode(4);
                    }
                    if (com.xunmeng.pinduoduo.app_pay.a.z()) {
                        payResult.payActivityInPageStack = message0.payload.optBoolean("pay_activity_in_page_stack");
                    }
                    f.this.g(payResult);
                }
                f.this.b.removeLifecycle(f.this.f);
                MessageCenter.getInstance().unregister(this);
            }
        };
        this.d = messageReceiver;
        this.f = new com.xunmeng.pinduoduo.interfaces.h() { // from class: com.xunmeng.pinduoduo.app_pay.core.f.2
            @Override // com.xunmeng.pinduoduo.interfaces.h
            public void e() {
                MessageCenter.getInstance().unregister(f.this.d);
            }

            @Override // com.xunmeng.pinduoduo.interfaces.h
            public void c(View view, Bundle bundle) {
            }

            @Override // com.xunmeng.pinduoduo.interfaces.h
            public void b(Bundle bundle) {
            }

            @Override // com.xunmeng.pinduoduo.interfaces.h
            public void d() {
            }
        };
        this.b = baseFragment;
        this.i = m(payParam);
        this.c = aVar;
        this.f7689a = aVar.c();
        MessageCenter.getInstance().register(messageReceiver, "message_pay_result");
        baseFragment.addLifecycle(this.f);
    }

    private boolean k(PayResult payResult) {
        if (payResult.getPayResult() == 3 && (payResult.getPaymentType() == 10 || payResult.getPaymentType() == 14)) {
            return true;
        }
        return false;
    }

    private static PayParam m(PayParam payParam) {
        Map<String, String> extra = payParam.getExtra();
        if (extra != null) {
            extra.remove("sign_confirm_check");
            extra.remove("sign_confirm_failed");
        }
        return payParam;
    }

    private com.xunmeng.pinduoduo.pay_core.common.b n(PayParam payParam) {
        com.xunmeng.pinduoduo.pay_core.common.b f = com.xunmeng.pinduoduo.pay_core.common.b.f(payParam.getPaymentType());
        int paymentType = payParam.getPaymentType();
        if (paymentType != 5) {
            if (paymentType == 7) {
                f.c("term", payParam.getTerm());
            }
        } else {
            String encode = Uri.encode("pinduoduoalipays://");
            f.c("return_url", encode);
            f.c("request_from_url", encode);
        }
        return f;
    }
}
