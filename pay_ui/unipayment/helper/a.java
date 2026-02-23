package com.xunmeng.pinduoduo.pay_ui.unipayment.helper;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.channel.OrderPayChannelsResp;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.common.PayUIParam;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.InstallmentInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_ui.unipayment.entity.PayChannelRequest;
import com.xunmeng.pinduoduo.pay_ui.unipayment.entity.PayExtendMap;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.pay_core.g<OrderPayChannelsResp> {

    /* renamed from: a  reason: collision with root package name */
    public final PayUIParam f18944a;
    public final IPaymentService.a b;
    private final BaseFragment l;
    private final IPaymentService m;
    private Dialog n;
    private final PayBiz o;
    private final LoadingViewHolder p = new LoadingViewHolder();
    private boolean q;

    private void z(int i, HttpError httpError, String str) {
        A(i, httpError, 0, str);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void c(int i, HttpError httpError) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074iP\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
        this.p.hideLoading();
        z(i, httpError, "response error");
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void d(Exception exc) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074j8\u0005\u0007%s", "0", Log.getStackTraceString(exc));
        this.p.hideLoading();
        z(0, null, "network exception");
    }

    public void f() {
        this.q = true;
        t(r());
    }

    private void A(int i, HttpError httpError, int i2, String str) {
        String string;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "reason", str);
        l.I(hashMap, "pay_biz", String.valueOf(this.o));
        l.I(hashMap, "order_sn", this.f18944a.getOrderSn());
        if (this.q) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074k1", "0");
            PayResult payResult = new PayResult();
            payResult.setPayResult(2);
            payResult.period = 8;
            payResult.code = i;
            payResult.httpError = httpError;
            if (httpError != null) {
                payResult.errorInfo = new ErrorInfo();
                payResult.errorInfo.setCode(httpError.getError_code());
                payResult.errorInfo.setMsg(httpError.getError_msg());
            }
            payResult.errorAction = i2;
            this.b.b(payResult);
            com.xunmeng.pinduoduo.app_pay.e.l(60071, "查询订单支付列表失败", hashMap);
            return;
        }
        Dialog dialog = this.n;
        if (dialog != null && dialog.isShowing() && this.n.getWindow() != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ki", "0");
            if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                string = httpError.getError_msg();
            } else {
                string = ImString.getString((int) R.string.app_pay_query_pay_channels_network_error);
            }
            ActivityToastUtil.showActivityToastWithWindow(this.l.getContext(), this.n.getWindow(), string);
        }
        com.xunmeng.pinduoduo.app_pay.e.l(60072, "刷新信用卡分期支付列表失败", hashMap);
    }

    private PayChannelRequest r() {
        String str;
        String str2;
        String str3;
        String str4;
        PayChannelRequest payChannelRequest = new PayChannelRequest();
        payChannelRequest.orderSn = this.f18944a.getOrderSn();
        payChannelRequest.payFrontSupports = PayChannelRequest.DEFAULT_PAY_FRONT_SUPPORTS;
        PayExtendMap payExtendMap = new PayExtendMap();
        payExtendMap.ddpayBindCardTag = "dzfPay";
        Context context = NewBaseApplication.getContext();
        String str5 = "1";
        if (com.xunmeng.pinduoduo.app_pay.g.g(context, "com.tencent.mobileqq")) {
            str = "1";
        } else {
            str = "0";
        }
        payExtendMap.isInstallQQ = str;
        if (com.xunmeng.pinduoduo.app_pay.g.g(context, "com.unionpay")) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        payExtendMap.isInstallUnionPay = str2;
        if (com.xunmeng.pinduoduo.app_pay.g.g(context, "com.eg.android.AlipayGphone")) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        payExtendMap.isInstallAlipay = str3;
        if (com.xunmeng.pinduoduo.app_pay.g.g(context, "com.tencent.mm")) {
            str4 = "1";
        } else {
            str4 = "0";
        }
        payExtendMap.isInstallWeChat = str4;
        if (this.f18944a.getPayBiz() == PayBiz.ORDER_CONFIRM_RECEIPT) {
            payChannelRequest.frontEnv = "44";
            payExtendMap.directPayScene = "credit_repayment";
        }
        if (!this.m.isSupportPaymentType(15)) {
            str5 = "0";
        }
        payExtendMap.isInstallHeyTap = str5;
        payExtendMap.phoneBrandInfo = DeviceUtil.getVendor();
        payChannelRequest.payExtendMap = payExtendMap;
        return payChannelRequest;
    }

    private void t(PayChannelRequest payChannelRequest) {
        if (this.q && !this.l.isAdded()) {
            z(0, null, "fragment is invalid");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074id", "0");
            return;
        }
        u();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ie\u0005\u0007%s", "0", JSONFormatUtils.toJson(payChannelRequest));
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.app_pay.core.j.h()).header(com.xunmeng.pinduoduo.aj.c.b()).params(JSONFormatUtils.toJson(payChannelRequest)).callback(this).build().execute();
    }

    private void u() {
        if (this.q) {
            View view = this.l.getView();
            if (this.l.isAdded() && view != null) {
                this.p.showLoading(view, com.pushsdk.a.d, LoadingType.BLACK);
                return;
            }
            return;
        }
        Dialog dialog = this.n;
        if (dialog != null && dialog.isShowing() && this.n.getWindow() != null) {
            this.p.showLoading(this.n.getWindow().getDecorView(), com.pushsdk.a.d, LoadingType.BLACK);
        }
    }

    private void v(OrderPayChannelsResp orderPayChannelsResp) {
        PayMethodInfo payMethodInfo = orderPayChannelsResp.payMethodInfo;
        if (payMethodInfo == null) {
            z(0, null, "PayMethodInfo empty");
            return;
        }
        List<PayChannel> list = payMethodInfo.payChannelList;
        if (list != null && l.u(list) != 0) {
            View view = this.l.getView();
            com.xunmeng.pinduoduo.pay_core.unipayment.item.d w = w(payMethodInfo.getDirectPayChannel(), list, orderPayChannelsResp.installmentInfo);
            if (this.q && view != null && w != null && w.w()) {
                x(view, payMethodInfo.getPayTicket(), w, payMethodInfo, orderPayChannelsResp.installmentInfo);
                return;
            } else {
                h(this.q, payMethodInfo, orderPayChannelsResp.installmentInfo);
                return;
            }
        }
        A(0, null, -8, "PayChannels empty");
    }

    private void x(View view, String str, com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar, final PayMethodInfo payMethodInfo, final InstallmentInfo installmentInfo) {
        PayParam payParam = new PayParam();
        payParam.setOrderSn(this.f18944a.getOrderSn());
        payParam.setPaycheck(true);
        payParam.addExtra("payTicket", str);
        payParam.setPayBiz(this.f18944a.getPayBiz());
        dVar.v(payParam);
        payParam.addExtra("only_show_ddp_change_card_dialog", String.valueOf(true));
        this.m.pay(this.l, view, payParam, new IPaymentService.a() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.a.1
            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
            public void b(PayResult payResult) {
                if (!payResult.actualPayCheckFailed && payResult.period != 4) {
                    a.this.b.b(payResult);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ia", "0");
                a.this.h(true, payMethodInfo, installmentInfo);
            }
        });
    }

    private com.xunmeng.pinduoduo.pay_core.unipayment.a.a y() {
        final com.xunmeng.pinduoduo.pay_core.unipayment.item.a aVar = new com.xunmeng.pinduoduo.pay_core.unipayment.item.a(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.a
            public void a(boolean z, String str, String str2) {
                this.b.j(z, str, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        return new com.xunmeng.pinduoduo.pay_core.unipayment.a.a() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.a.2
            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.a.a
            public long c() {
                return a.this.f18944a.getAmount();
            }

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.a.a
            public boolean a() {
                return com.xunmeng.pinduoduo.pay_core.unipayment.a.b.a(this);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.a.a
            public com.xunmeng.pinduoduo.pay_core.entity.creditcard.a b() {
                return com.xunmeng.pinduoduo.pay_core.unipayment.a.b.b(this);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.a.a
            public com.xunmeng.pinduoduo.pay_core.unipayment.item.a d() {
                return aVar;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    /* renamed from: g */
    public void e(int i, OrderPayChannelsResp orderPayChannelsResp) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iA", "0");
        if (orderPayChannelsResp == null) {
            c(0, null);
            return;
        }
        this.p.hideLoading();
        v(orderPayChannelsResp);
    }

    public a(BaseFragment baseFragment, PayUIParam payUIParam, IPaymentService iPaymentService, IPaymentService.a aVar) {
        this.l = baseFragment;
        this.f18944a = payUIParam;
        this.m = iPaymentService;
        this.b = aVar;
        this.o = payUIParam.getPayBiz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void j(boolean z, String str, String str2) {
        PayChannelRequest r = r();
        PayExtendMap payExtendMap = r.payExtendMap;
        if (payExtendMap == null) {
            payExtendMap = new PayExtendMap();
        }
        if (z) {
            payExtendMap.selectedBindId = str2;
            payExtendMap.newCardBindId = str;
        } else {
            payExtendMap.selectedBindId = str;
        }
        r.payExtendMap = payExtendMap;
        this.q = false;
        t(r);
    }

    private com.xunmeng.pinduoduo.pay_core.unipayment.item.d w(String str, List<PayChannel> list, InstallmentInfo installmentInfo) {
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d d;
        List<HuabeiInstallment> list2;
        if (!com.xunmeng.pinduoduo.app_pay.a.D()) {
            return null;
        }
        if (str != null && l.m(str) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                PayChannel payChannel = (PayChannel) V.next();
                if (payChannel != null && l.R(str, payChannel.channel)) {
                    int a2 = com.xunmeng.pinduoduo.pay_core.common.a.a(payChannel.appId);
                    PayMethod a3 = com.xunmeng.pinduoduo.pay_core.common.e.a(a2);
                    if (a3 == null) {
                        return null;
                    }
                    if (a2 == 7) {
                        if (installmentInfo != null) {
                            list2 = installmentInfo.alipay;
                        } else {
                            list2 = null;
                        }
                        d = com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.e.e(payChannel, a3, list2);
                        if ((d instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.d) && ((com.xunmeng.pinduoduo.pay_ui.unipayment.item.d) d).M == null) {
                            return null;
                        }
                    } else if (a2 == 14) {
                        d = com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.e.f(payChannel, a3, y());
                        if (!(d instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.a)) {
                            return null;
                        }
                        com.xunmeng.pinduoduo.pay_ui.unipayment.item.a aVar = (com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) d;
                        if (TextUtils.isEmpty(aVar.I()) || aVar.M == null) {
                            return null;
                        }
                    } else if (a2 == 15) {
                        d = com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.e.d(payChannel, a3);
                        if ((d instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.c) && ((com.xunmeng.pinduoduo.pay_ui.unipayment.item.c) d).M == null) {
                            return null;
                        }
                    } else if (a2 == 10) {
                        return new com.xunmeng.pinduoduo.pay_ui.unipayment.item.b(a2, a3.method, new Runnable(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.b

                            /* renamed from: a  reason: collision with root package name */
                            private final a f18945a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f18945a.f();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f18945a = this;
                            }
                        }, payChannel.channelExtraDataVO);
                    } else {
                        return new com.xunmeng.pinduoduo.pay_core.unipayment.item.d(a2, a3.method);
                    }
                    return d;
                }
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074jo", "0");
        return null;
    }

    public void h(boolean z, PayMethodInfo payMethodInfo, InstallmentInfo installmentInfo) {
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b(payMethodInfo, installmentInfo).r(this.f18944a.getOrderSn()).p(y()).C(new Runnable(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.d

            /* renamed from: a  reason: collision with root package name */
            private final a f18946a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18946a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18946a = this;
            }
        }).u(new com.xunmeng.pinduoduo.pay_core.unipayment.a(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.helper.e
            private final a b;

            @Override // com.xunmeng.pinduoduo.pay_core.unipayment.a
            public void a(Dialog dialog) {
                this.b.i(dialog);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).t(new f(this.l, this.o)).v(this.b).w(this.f18944a.getPayBiz()).s(this.f18944a.getValueFromExtra("track_info")).m(this.l, this.m);
        if (!z) {
            List<String> toastContents = payMethodInfo.getToastContents();
            Dialog dialog = this.n;
            if (dialog != null && dialog.isShowing() && this.n.getWindow() != null && toastContents != null && l.u(toastContents) > 0 && !TextUtils.isEmpty((CharSequence) l.y(toastContents, 0))) {
                String str = (String) l.y(toastContents, 0);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074jK\u0005\u0007%s", "0", str);
                ActivityToastUtil.showActivityToastWithWindow(this.l.getContext(), this.n.getWindow(), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Dialog dialog) {
        this.n = dialog;
    }
}
