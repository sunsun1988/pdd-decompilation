package com.xunmeng.pinduoduo.app_pay.core.b.a.j;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends com.xunmeng.pinduoduo.app_pay.core.b.a.a<com.xunmeng.pinduoduo.app_pay.core.b.a.c> {
    private void o(JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072c5", "0");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", this.h.f);
            jSONObject2.put("params", jSONObject);
            if (cVar != null) {
                cVar.b(jSONObject2);
            }
        } catch (JSONException e) {
            Logger.e("WechatPrepayCallback", e);
            com.xunmeng.pinduoduo.app_pay.e.l(60043, "微信支付参数异常", null);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public void b(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        if (jSONObject == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072bP", "0");
            if (cVar != null) {
                cVar.d(0, null);
                return;
            }
            return;
        }
        Logger.logI("WechatPaymentTask", "[parsePrepayResponse] response: " + jSONObject, "0");
        if (!m(jSONObject, cVar)) {
            o(jSONObject, cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public void f(JSONObject jSONObject, e.a aVar) {
        long optLong = jSONObject.optLong("wait_time", 0L);
        if (com.xunmeng.pinduoduo.app_pay.a.K()) {
            new com.xunmeng.pinduoduo.app_pay.core.signed.a().b(this.i, this.h.c, com.xunmeng.pinduoduo.pay_core.f.c("WechatPaymentTask", jSONObject, "transaction_id", com.pushsdk.a.d, true), com.xunmeng.pinduoduo.pay_core.b.f(this.h.f), optLong * 1000, aVar);
            return;
        }
        new a().b(this.i, this.h.c, 1000 * optLong, aVar);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public JSONObject a() {
        JSONObject k = k();
        try {
            k.put("pap_pay", 1);
            l(k, "paid_times", String.valueOf(this.h.g));
            if (this.h.i) {
                l(k, "forbid_pappay", "1");
            }
        } catch (JSONException e) {
            Logger.e("WechatPaymentTask", e);
        }
        return k;
    }

    public d(com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar, BaseFragment baseFragment) {
        super(cVar, baseFragment);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean d() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean e() {
        return true;
    }
}
