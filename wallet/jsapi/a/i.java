package com.xunmeng.pinduoduo.wallet.jsapi.a;

import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends b {
    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void f(int i, int i2, Intent intent) {
        boolean z;
        boolean z2;
        int i3 = 0;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075K2\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        dVar.d(z);
        JSONObject jSONObject = new JSONObject();
        if (intent != null && com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_is_added_card", false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i3 = 1;
        }
        try {
            jSONObject.put("result_type", i3);
            JSONObject jSONObject2 = new JSONObject();
            if (intent != null) {
                jSONObject2.put("bind_id", com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_selected_card_id"));
            }
            jSONObject.put("selected_card", jSONObject2);
        } catch (JSONException e) {
            Logger.e("DDPay.SelectInstallmentCardService", e);
        }
        dVar.b = jSONObject.toString();
        j(dVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void d(FragmentActivity fragmentActivity, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("amount", jSONObject.optLong("amount"));
            if (!jSONObject.isNull("selected_bind_id")) {
                jSONObject2.put("selected_bind_id", jSONObject.optString("selected_bind_id"));
            }
            if (!jSONObject.isNull("extra")) {
                jSONObject2.put("extra", jSONObject.optJSONObject("extra"));
            }
            jSONObject2.put("activity_style_", 1);
        } catch (JSONException e) {
            Logger.e("DDPay.SelectInstallmentCardService", e);
        }
        RouterService.getInstance().builder(fragmentActivity, "wallet_select_installment_card.html").w(c()).s(jSONObject2).r();
    }

    public i(c.a aVar, String str) {
        super(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public int c() {
        return 10005;
    }
}
