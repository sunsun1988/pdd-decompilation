package com.xunmeng.pinduoduo.app_pay.core.cell;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h extends d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7679a;
    public JSONObject b;
    public int c;
    public int d;
    private com.xunmeng.pinduoduo.app_pay.core.b.a.a k;
    private final Runnable l;

    private a m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7679a, false, 4024);
        if (c.f1422a) {
            return (a) c.b;
        }
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return null;
        }
        return new SDKCell(this, jSONObject.toString());
    }

    private a n() {
        com.xunmeng.pinduoduo.app_pay.core.b.a.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7679a, false, 4026);
        if (c.f1422a) {
            return (a) c.b;
        }
        JSONObject jSONObject = this.b;
        if (jSONObject != null && (aVar = this.k) != null) {
            return new k(this, jSONObject, aVar);
        }
        return null;
    }

    private a o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7679a, false, 4028);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new e(this, this.b);
    }

    private Activity p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7679a, false, 4032);
        if (c.f1422a) {
            return (Activity) c.b;
        }
        if (this.mFragment != null) {
            return this.mFragment.getActivity();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d, com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        com.xunmeng.pinduoduo.app_pay.core.c.a dVar;
        if (com.android.efix.d.c(new Object[0], this, f7679a, false, 4030).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_pay.core.b.a.a b = com.xunmeng.pinduoduo.app_pay.core.b.b.b(this.mFragment, this.mPayParam);
        this.k = b;
        if (b != null && b.j()) {
            com.xunmeng.pinduoduo.app_pay.core.b.c cVar = new com.xunmeng.pinduoduo.app_pay.core.b.c() { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.h.1
                public static com.android.efix.a j;

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void a(JSONObject jSONObject) {
                    if (com.android.efix.d.c(new Object[]{jSONObject}, this, j, false, 4021).f1422a) {
                        return;
                    }
                    String str = "0";
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072cq\u0005\u0007%s", "0", String.valueOf(jSONObject));
                    h.this.mPayParam.setFirstTimePay(false);
                    h.this.b = jSONObject;
                    if (com.xunmeng.pinduoduo.app_pay.a.V()) {
                        h.this.mPayParam.setPrepayInfo(jSONObject);
                    }
                    h.this.c = 2;
                    h.super.dispatch();
                    com.xunmeng.pinduoduo.util.page_time.a a2 = com.xunmeng.pinduoduo.util.page_time.g.e(h.this.mFragment).b("end_render").a(10003);
                    com.xunmeng.pinduoduo.util.page_time.a e = a2.e("paymentType", com.pushsdk.a.d + h.this.mPayInfo.f18894a).e("pageName", "app_pay").e("is_pap_pay", "1");
                    if (h.this.d == 1) {
                        str = "1";
                    }
                    e.e("is_order_and_prepay", str).g();
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void b(JSONObject jSONObject) {
                    if (com.android.efix.d.c(new Object[]{jSONObject}, this, j, false, 4023).f1422a) {
                        return;
                    }
                    String str = "0";
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072cL\u0005\u0007%s", "0", String.valueOf(jSONObject));
                    h.this.mPayParam.setFirstTimePay(false);
                    if (jSONObject != null && h.this.mPayParam != null) {
                        try {
                            jSONObject.put("order_sn", h.this.mPayParam.getOrderSn());
                        } catch (JSONException e) {
                            Logger.e("Pay.PrepayCell", e);
                        }
                    }
                    h.this.f(jSONObject);
                    h.this.b = jSONObject;
                    if (com.xunmeng.pinduoduo.app_pay.a.V()) {
                        h.this.mPayParam.setPrepayInfo(jSONObject);
                    }
                    h.this.c = 1;
                    h.super.dispatch();
                    com.xunmeng.pinduoduo.util.page_time.a a2 = com.xunmeng.pinduoduo.util.page_time.g.e(h.this.mFragment).b("end_render").a(10003);
                    com.xunmeng.pinduoduo.util.page_time.a e2 = a2.e("paymentType", com.pushsdk.a.d + h.this.mPayInfo.f18894a).e("pageName", "app_pay").e("is_pap_pay", "0");
                    if (h.this.d == 1) {
                        str = "1";
                    }
                    e2.e("is_order_and_prepay", str).g();
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void c(JSONObject jSONObject) {
                    if (com.android.efix.d.c(new Object[]{jSONObject}, this, j, false, 4025).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072d1\u0005\u0007%s", "0", String.valueOf(jSONObject));
                    h.this.c = 3;
                    h.this.b = jSONObject;
                    h.super.dispatch();
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void d(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, j, false, 4027).f1422a) {
                        return;
                    }
                    e(i, httpError, null);
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, j, false, 4029).f1422a) {
                        return;
                    }
                    f(i, httpError, errorPayload, 60042, "预支付失败");
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void f(int i, HttpError httpError, ErrorPayload errorPayload, int i2, String str) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload, new Integer(i2), str}, this, j, false, 4031).f1422a) {
                        return;
                    }
                    h.this.e(false);
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072dt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError), String.valueOf(errorPayload));
                    h.this.sendMessage(i, httpError, errorPayload);
                    HashMap hashMap = new HashMap();
                    if (httpError != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.ERRPR_CODE, String.valueOf(httpError.getError_code()));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.ERROR_MSG, httpError.getError_msg());
                    }
                    if (h.this.mPayParam != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "payment_type", String.valueOf(h.this.mPayParam.getPaymentType()));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "order_sn", h.this.mPayParam.getOrderSn());
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET, h.this.mPayParam.getValueFromExtra("payTicket"));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "prepay_url", h.this.mPayParam.getValueFromExtra("real_prepay_url"));
                    }
                    com.xunmeng.pinduoduo.app_pay.e.l(i2, str, hashMap);
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void g() {
                    if (com.android.efix.d.c(new Object[0], this, j, false, 4033).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.util.page_time.g.e(h.this.mFragment).b("end_request");
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void h() {
                    if (com.android.efix.d.c(new Object[0], this, j, false, 4035).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.util.page_time.g.e(h.this.mFragment).b("end_parse_json");
                }

                @Override // com.xunmeng.pinduoduo.app_pay.core.b.c
                public void i() {
                    if (com.android.efix.d.c(new Object[0], this, j, false, 4036).f1422a) {
                        return;
                    }
                    h.this.e(false);
                    com.xunmeng.pinduoduo.util.page_time.g.e(h.this.mFragment).b("start_render");
                }
            };
            this.d = this.mPayParam.getPrepayExecuteStatus();
            if (this.mPayParam.getPrepayExecuteStatus() == 1) {
                this.mPayParam.setPrepayExecuteStatus(0);
                com.xunmeng.pinduoduo.app_pay.core.b.a.a aVar = this.k;
                if (aVar == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072cu\u0005\u0007%s", "0", aVar);
                    return;
                }
                dVar = new com.xunmeng.pinduoduo.app_pay.core.c.c(aVar, this.mPayParam, cVar);
            } else if (this.mPayParam.getPrepayExecuteStatus() == 3) {
                this.mPayParam.setPrepayExecuteStatus(0);
                com.xunmeng.pinduoduo.app_pay.core.b.a.a aVar2 = this.k;
                if (aVar2 == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072cu\u0005\u0007%s", "0", aVar2);
                    return;
                }
                dVar = new com.xunmeng.pinduoduo.app_pay.core.c.b(aVar2, this.mPayParam, cVar);
            } else {
                e(true);
                com.xunmeng.pinduoduo.util.page_time.g.c().f(p());
                com.xunmeng.pinduoduo.util.page_time.g.e(this.mFragment).b("start_request");
                com.xunmeng.pinduoduo.app_pay.core.b.a.a aVar3 = this.k;
                if (aVar3 == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072cu\u0005\u0007%s", "0", aVar3);
                    return;
                }
                dVar = new com.xunmeng.pinduoduo.app_pay.core.c.d(aVar3, this.mPayParam, cVar);
            }
            dVar.d();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072cu\u0005\u0007%s", "0", this.k);
    }

    public void e(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7679a, false, 4034).f1422a && com.xunmeng.pinduoduo.app_pay.a.Q() && this.mPayParam != null && com.xunmeng.pinduoduo.aop_defensor.h.g(this.mPayParam.getValueFromExtra("prepay_delay_loading"))) {
            if (z) {
                com.xunmeng.pinduoduo.app_pay.f.b("Pay.PrepayCell#showDelayPrepayLoading", this.l, 300L);
                return;
            }
            com.xunmeng.pinduoduo.app_pay.f.c(this.l);
            if (this.mPayContext != null) {
                this.mPayContext.d().d();
            }
        }
    }

    public void f(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f7679a, false, 4037).f1422a && this.mPayParam != null && this.mPayParam.getPaymentType() == 10 && (optJSONObject = jSONObject.optJSONObject("params")) != null) {
            this.mPayParam.addExtra("ddpay_prepay_id", com.xunmeng.pinduoduo.pay_core.f.e("Pay.PrepayCell", optJSONObject, "prepay_id"));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    a next() {
        String str;
        String str2;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7679a, false, 4022);
        if (c.f1422a) {
            return (a) c.b;
        }
        String str3 = null;
        if (this.mPayParam != null && this.mPayParam.getPaymentType() == 13) {
            JSONObject jSONObject = this.b;
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(com.xunmeng.pinduoduo.pay_core.f.e("Pay.PrepayCell", jSONObject, "params"));
                    str2 = com.xunmeng.pinduoduo.pay_core.f.e("Pay.PrepayCell", jSONObject2, "prepay_id");
                    try {
                        JSONObject optJSONObject = jSONObject2.optJSONObject("prepay_data");
                        if (optJSONObject != null) {
                            str3 = com.xunmeng.pinduoduo.pay_core.f.e("Pay.PrepayCell", optJSONObject, "acs_url");
                        }
                    } catch (Exception e) {
                        e = e;
                        Logger.e("Pay.PrepayCell", e);
                        String str4 = str3;
                        str3 = str2;
                        str = str4;
                        return new b(this, this.mPayParam.getOrderSn(), str3, str);
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                }
                String str42 = str3;
                str3 = str2;
                str = str42;
            } else {
                str = null;
            }
            return new b(this, this.mPayParam.getOrderSn(), str3, str);
        }
        int i = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return o();
            }
            return n();
        }
        return m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        if (this.mPayContext != null) {
            this.mPayContext.d().f(com.pushsdk.a.d, LoadingType.BLACK);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(d dVar) {
        super(dVar);
        this.l = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.i

            /* renamed from: a  reason: collision with root package name */
            private final h f7680a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7680a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7680a = this;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d
    int getPeriod() {
        return 4;
    }
}
