package com.xunmeng.pinduoduo.wallet.jsapi.a;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.common.ocr.ad;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends b implements com.xunmeng.pinduoduo.wallet.common.base.a {
    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void e(Fragment fragment, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("scan_type", 2);
        Logger.logI("DDPay.OCRJsApiService", "[doService] with card type = " + optInt, "0");
        ad.d(fragment, this, optInt, c());
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void f(int i, int i2, Intent intent) {
        com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
        if (intent != null) {
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "SCAN_RESULT_KEY");
            String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "CARD_IDENTITY_NAME_KEY");
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(f)) {
                    jSONObject.put("card_number", f);
                }
                if (!TextUtils.isEmpty(f2)) {
                    jSONObject.put("card_name", f2);
                }
            } catch (JSONException e) {
                Logger.e("DDPay.OCRJsApiService", e);
            }
            dVar.b = jSONObject.toString();
            dVar.f25723a = 0;
        } else if (i2 == -1) {
            dVar.f25723a = 60006;
        }
        j(dVar);
    }

    public d(c.a aVar, String str) {
        super(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public int c() {
        return 10003;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.a
    public void a(int i, int i2, Intent intent) {
        f(i, i2, intent);
    }
}
