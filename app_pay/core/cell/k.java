package com.xunmeng.pinduoduo.app_pay.core.cell;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k extends d implements e.a {
    private final JSONObject j;
    private final com.xunmeng.pinduoduo.app_pay.core.b.e k;
    private int l;

    private void r(int i, int i2, PayResult payResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ed\u0005\u0007%s", "0", String.valueOf(payResult));
        Message0 message0 = new Message0("message_pay_result");
        if (com.xunmeng.pinduoduo.app_pay.a.v()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ee\u0005\u0007%s", "0", this.mPayContext.e());
            message0.put("pay_req_id", this.mPayContext.e());
        }
        message0.put("extra", payResult);
        MessageCenter.getInstance().send(message0);
        if (!(1 == i2)) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_sn", this.mPayParam.getOrderSn());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET, this.mPayParam.getValueFromExtra("payTicket"));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", String.valueOf(i2));
            ErrorInfo errorInfo = payResult.errorInfo;
            if (errorInfo != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_error_msg", errorInfo.getMsg());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_error_code", com.xunmeng.pinduoduo.pay_core.common.a.a.d(errorInfo));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error_code", String.valueOf(errorInfo.getCode()));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "signed_pay_failed", String.valueOf(errorInfo.isSignedPayFailed()));
            }
            com.xunmeng.pinduoduo.app_pay.e.j(this.mPayParam.getPaymentType(), hashMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e.a
    public void b(final HttpError httpError) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dy\u0005\u0007%s", "0", httpError);
        n(new Runnable(this, httpError) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.n

            /* renamed from: a  reason: collision with root package name */
            private final k f7683a;
            private final HttpError b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7683a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7683a = this;
                this.b = httpError;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e.a
    public void c(final JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dK\u0005\u0007%s", "0", jSONObject);
        n(new Runnable(this, jSONObject) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.o

            /* renamed from: a  reason: collision with root package name */
            private final k f7684a;
            private final JSONObject b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7684a.f(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7684a = this;
                this.b = jSONObject;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d, com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        String str;
        int i;
        Object[] objArr = new Object[2];
        objArr[0] = String.valueOf(this.j);
        com.xunmeng.pinduoduo.app_pay.core.b.e eVar = this.k;
        String str2 = "null";
        if (eVar == null) {
            str = "null";
        } else {
            str = eVar.getClass().getName();
        }
        objArr[1] = str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cd\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        com.xunmeng.pinduoduo.app_pay.core.b.e eVar2 = this.k;
        if (eVar2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072cj", "0");
        } else if (this.j == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072ck", "0");
        } else if (!eVar2.d()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072cl", "0");
            this.l = 1;
            super.dispatch();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_param", String.valueOf(this.mPayParam));
            if (this.mPayParam != null) {
                str2 = this.mPayParam.getOrderSn();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_sn", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "signed_request_param", String.valueOf(this.j));
            com.xunmeng.pinduoduo.app_pay.e.l(60041, "当前支付方式不支持免密", hashMap);
        } else if (this.k.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cO\u0005\u0007%s", "0", String.valueOf(this.j));
            this.callback.d(51, this.mPayInfo);
            this.k.f(this.j, this);
        } else {
            e.b g = this.k.g(this.j);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cV\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(this.j), String.valueOf(g));
            if (g != null && 1 == g.f7673a) {
                this.callback.d(53, this.mPayInfo);
                com.xunmeng.pinduoduo.app_pay.f.b("Pay.SignedPayCell#dispatch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.l

                    /* renamed from: a  reason: collision with root package name */
                    private final k f7681a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7681a.i();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7681a = this;
                    }
                }, g.b);
                return;
            }
            if (g != null) {
                i = g.f7673a;
            } else {
                i = -1;
            }
            Logger.logI("Pay.SignedPayCell", "sendMessage: " + i, "0");
            m(53, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, int i2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072el\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        p(i, i2);
    }

    private void m(final int i, final int i2) {
        n(new Runnable(this, i, i2) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.p

            /* renamed from: a  reason: collision with root package name */
            private final k f7685a;
            private final int b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f7685a.e(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7685a = this;
                this.b = i;
                this.c = i2;
            }
        });
    }

    private void n(Runnable runnable) {
        com.xunmeng.pinduoduo.pay_core.a.b bVar;
        if (this.mPayContext != null) {
            bVar = this.mPayContext.d();
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.g(runnable);
        } else {
            runnable.run();
        }
    }

    private void o(PayResult payResult, int i, String str) {
        payResult.code = i;
        payResult.httpError = new HttpError();
        payResult.httpError.setError_code(i);
        payResult.httpError.setError_msg(str);
        payResult.errorInfo = new ErrorInfo();
        payResult.errorInfo.setCode(i);
        payResult.errorInfo.setMsg(str);
    }

    private PayResult q(int i, int i2) {
        PayResult payResult = new PayResult();
        payResult.period = i;
        payResult.setPayResult(i2);
        if (i2 == -1) {
            payResult.setUndefineCode(7);
        }
        payResult.setPaymentType(this.mPayParam.getPaymentType());
        return payResult;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e.a
    public void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dx", "0");
        n(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.m

            /* renamed from: a  reason: collision with root package name */
            private final k f7682a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7682a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7682a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e.a
    public void d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dL", "0");
        m(52, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072eQ", "0");
        PayResult q = q(52, 2);
        if (jSONObject != null) {
            o(q, com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.pay_core.f.e("Pay.SignedPayCell", jSONObject, Consts.ERRPR_CODE)), com.xunmeng.pinduoduo.pay_core.f.e("Pay.SignedPayCell", jSONObject, Consts.ERROR_MSG));
            if (q.errorInfo != null) {
                q.errorInfo.setSignedPayResponse(jSONObject);
                q.errorInfo.setSignedPayFailed(true);
            }
        }
        r(52, 2, q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(HttpError httpError) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072eR", "0");
        PayResult q = q(52, -1);
        if (httpError != null) {
            o(q, httpError.getError_code(), httpError.getError_msg());
        }
        r(52, -1, q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072eS", "0");
        this.callback.d(52, this.mPayInfo);
        p(52, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072eW", "0");
        m(53, 1);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    a next() {
        if (this.l == 1) {
            return new SDKCell(this, String.valueOf(this.j));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(d dVar, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.e eVar) {
        super(dVar);
        this.j = jSONObject;
        this.k = eVar;
    }

    private void p(int i, int i2) {
        r(i, i2, q(i, i2));
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d
    int getPeriod() {
        return 5;
    }
}
