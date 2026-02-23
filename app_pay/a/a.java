package com.xunmeng.pinduoduo.app_pay.a;

import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.a.c;
import com.xunmeng.pinduoduo.app_pay.biz.a.m;
import com.xunmeng.pinduoduo.app_pay.biz.a.n;
import com.xunmeng.pinduoduo.app_pay.biz.a.o;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.pay_core.a.b;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static com.xunmeng.pinduoduo.pay_core.a.a b(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007282\u0005\u0007%s", "0", payParam);
        b d = d(baseFragment, view, payParam);
        IPaymentService.a f = f(baseFragment, view, payParam, aVar, iPaymentService, d);
        String str = StringUtil.get32UUID();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728D\u0005\u0007%s", "0", str);
        return e(f, d, str, null);
    }

    public static com.xunmeng.pinduoduo.pay_core.a.a c(BaseFragment baseFragment, Window window, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService) {
        IPaymentService.a f;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729l\u0005\u0007%s", "0", payParam);
        String str = StringUtil.get32UUID();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728D\u0005\u0007%s", "0", str);
        b d = d(baseFragment, view, payParam);
        if (payParam.getPayBiz() == PayBiz.SKU_CHECKOUT) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000729m", "0");
            f = new c(baseFragment, view, payParam, new n(baseFragment, window, view, payParam, aVar, iPaymentService), d);
        } else {
            f = f(baseFragment, view, payParam, aVar, iPaymentService, d);
        }
        return e(f, d, str, window);
    }

    private static com.xunmeng.pinduoduo.pay_core.a.a e(final IPaymentService.a aVar, final b bVar, final String str, final Window window) {
        return new com.xunmeng.pinduoduo.pay_core.a.a() { // from class: com.xunmeng.pinduoduo.app_pay.a.a.2
            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public IPaymentService.a c() {
                return IPaymentService.a.this;
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public b d() {
                return bVar;
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public String e() {
                return str;
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public Window f() {
                return window;
            }
        };
    }

    public static com.xunmeng.pinduoduo.pay_core.a.a a(final IPaymentService.a aVar) {
        final String str = StringUtil.get32UUID();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727u\u0005\u0007%s", "0", str);
        return new com.xunmeng.pinduoduo.pay_core.a.a() { // from class: com.xunmeng.pinduoduo.app_pay.a.a.1
            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public IPaymentService.a c() {
                IPaymentService.a aVar2 = IPaymentService.a.this;
                if (aVar2 == null) {
                    return new IPaymentService.a();
                }
                return aVar2;
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public b d() {
                return new b() { // from class: com.xunmeng.pinduoduo.app_pay.a.a.1.1
                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void b() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000727r", "0");
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void c() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000727s", "0");
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void d() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000727t", "0");
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void i(String str2, String str3, String str4) {
                        com.xunmeng.pinduoduo.pay_core.a.c.e(this, str2, str3, str4);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void f(String str2, LoadingType loadingType) {
                        com.xunmeng.pinduoduo.pay_core.a.c.b(this, str2, loadingType);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void h(String str2, String str3) {
                        com.xunmeng.pinduoduo.pay_core.a.c.d(this, str2, str3);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void e(PayParam payParam) {
                        com.xunmeng.pinduoduo.pay_core.a.c.a(this, payParam);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void g(Runnable runnable) {
                        com.xunmeng.pinduoduo.pay_core.a.c.c(this, runnable);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void j(String str2) {
                        com.xunmeng.pinduoduo.pay_core.a.c.f(this, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.a.b
                    public void k() {
                        com.xunmeng.pinduoduo.pay_core.a.c.g(this);
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public String e() {
                return str;
            }

            @Override // com.xunmeng.pinduoduo.pay_core.a.a
            public Window f() {
                return null;
            }
        };
    }

    public static b d(BaseFragment baseFragment, View view, PayParam payParam) {
        if (TextUtils.equals(payParam.getPayDecisionStrategyScene(), "amountLimitForbidPapDecision")) {
            payParam.addExtra("cycle_query", String.valueOf(true));
            return new com.xunmeng.pinduoduo.app_pay.biz.c.c(baseFragment, view, payParam);
        }
        return new com.xunmeng.pinduoduo.app_pay.biz.c.b(baseFragment, view, payParam);
    }

    private static IPaymentService.a f(BaseFragment baseFragment, View view, PayParam payParam, IPaymentService.a aVar, IPaymentService iPaymentService, b bVar) {
        PayBiz payBiz = payParam.getPayBiz();
        if (payBiz == PayBiz.SKU_CHECKOUT) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072a1", "0");
            return new c(baseFragment, view, payParam, new n(baseFragment, view, payParam, aVar, iPaymentService), bVar);
        } else if ((TextUtils.equals("normalOrderPagePapDecision", payParam.getPayDecisionStrategyScene()) || TextUtils.equals("normalOrderPageAfterDistributePapFail", payParam.getPayDecisionStrategyScene()) || payParam.getPayCancelDecisionFlag() == 1) && payBiz == PayBiz.ORDER) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aK", "0");
            return new c(baseFragment, view, payParam, new m(baseFragment, view, payParam, aVar, iPaymentService), bVar);
        } else if (com.xunmeng.pinduoduo.app_pay.c.e(payBiz)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bo", "0");
            return new c(baseFragment, view, payParam, new o(baseFragment, view, payParam, aVar, iPaymentService), bVar);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bp", "0");
            return new c(baseFragment, view, payParam, aVar, bVar);
        }
    }
}
