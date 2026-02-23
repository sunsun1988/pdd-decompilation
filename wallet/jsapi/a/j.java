package com.xunmeng.pinduoduo.wallet.jsapi.a;

import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends b {
    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void d(FragmentActivity fragmentActivity, JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075K1", "0");
        try {
            jSONObject.put("activity_style_", 1);
        } catch (JSONException e) {
            Logger.e("DDPay.SelectPayTypeService", e);
        }
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(fragmentActivity, "wallet_select_card.html").s(jSONObject).C(0, 0).w(c()));
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void f(int i, int i2, Intent intent) {
        String str;
        com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
        if (intent != null) {
            str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "selected_pay_type");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075K5", "0");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("selected_card", com.xunmeng.pinduoduo.aop_defensor.k.a(str));
            } catch (JSONException e) {
                Logger.e("DDPay.SelectPayTypeService", e);
            }
            dVar.d(true);
            dVar.b = jSONObject.toString();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ky", "0");
            dVar.d(false);
        }
        j(dVar);
    }

    public j(c.a aVar, String str) {
        super(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public int c() {
        return 10006;
    }
}
