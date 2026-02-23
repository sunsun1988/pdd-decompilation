package com.xunmeng.pinduoduo.app_pay.core.b.a.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.a.c;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_pay.core.b.a.a<C0410a> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_pay.core.b.a.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0410a extends c {

        /* renamed from: a  reason: collision with root package name */
        public String f7660a;
        public String b;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public void b(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        if (jSONObject == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072bf", "0");
            if (cVar != null) {
                cVar.d(0, null);
                return;
            }
            return;
        }
        Logger.logI("Pay.DDWalletPaymentRequest", "[parsePrepayResponse] response: " + jSONObject, "0");
        if (!m(jSONObject, cVar)) {
            c(i, jSONObject, cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public void f(JSONObject jSONObject, e.a aVar) {
        String str;
        long optLong = jSONObject.optLong("wait_time", 0L);
        String str2 = ((C0410a) this.h).c;
        if (com.xunmeng.pinduoduo.app_pay.a.N()) {
            str = f.c("Pay.DDWalletPaymentRequest", jSONObject, "transaction_id", com.pushsdk.a.d, true);
        } else {
            str = com.pushsdk.a.d;
        }
        new com.xunmeng.pinduoduo.app_pay.core.signed.a().b(this.i, str2, str, com.xunmeng.pinduoduo.pay_core.b.f(((C0410a) this.h).f), 1000 * optLong, aVar);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public JSONObject a() {
        JSONObject k = k();
        try {
            k.put("pap_pay", 1);
            if (((C0410a) this.h).i) {
                l(k, "forbid_pappay", "1");
            }
            if (!TextUtils.isEmpty(((C0410a) this.h).f7660a)) {
                k.put("term", ((C0410a) this.h).f7660a);
            }
            if (!TextUtils.isEmpty(((C0410a) this.h).b)) {
                k.put("bind_id", ((C0410a) this.h).b);
            }
        } catch (JSONException e) {
            Logger.e("Pay.DDWalletPaymentRequest", e);
        }
        return k;
    }

    public a(C0410a c0410a, BaseFragment baseFragment) {
        super(c0410a, baseFragment);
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
