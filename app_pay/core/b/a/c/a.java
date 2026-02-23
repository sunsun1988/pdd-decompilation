package com.xunmeng.pinduoduo.app_pay.core.b.a.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.c;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.b;
import com.xunmeng.pinduoduo.pay_core.f;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_pay.core.b.a.a {
    private boolean o;
    private final int p;

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public void b(int i, JSONObject jSONObject, c cVar) {
        boolean z;
        if (cVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072aW", "0");
            return;
        }
        boolean z2 = false;
        if (jSONObject == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072aX", "0");
            cVar.d(0, null);
            return;
        }
        if (jSONObject.optInt("is_pap_pay", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
        if (this.p == 17 && jSONObject.optInt("is_pay_sign") == 1) {
            z2 = true;
        }
        if (z2) {
            cVar.b(n(17, jSONObject));
        } else if (!m(jSONObject, cVar)) {
            cVar.a(jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public void f(JSONObject jSONObject, e.a aVar) {
        long optLong = jSONObject.optLong("wait_time", 0L);
        new com.xunmeng.pinduoduo.app_pay.core.signed.a().b(this.i, this.h.c, f.c("CreditPayPaymentRequest", jSONObject, "pay_transaction_id", com.pushsdk.a.d, true), b.f(this.p), optLong * 1000, aVar);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public e.b g(JSONObject jSONObject) {
        long optLong = jSONObject.optLong("wait_time", 1L);
        e.b bVar = new e.b();
        if (optLong > 0 && optLong <= 10) {
            bVar.b = optLong * 1000;
        }
        bVar.f7673a = 1;
        return bVar;
    }

    public a(com.xunmeng.pinduoduo.app_pay.core.b.a.c cVar, BaseFragment baseFragment, int i) {
        super(cVar, baseFragment);
        this.p = i;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public JSONObject a() {
        return k();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean d() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.a, com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean e() {
        return this.o;
    }
}
