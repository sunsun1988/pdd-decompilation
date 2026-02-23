package com.xunmeng.pinduoduo.web.j;

import com.tencent.mars.xlog.PLog;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class q {
    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("biz_params")) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("biz_params");
                if (optJSONObject == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075SU", "0");
                    return null;
                }
                int b = b();
                if (com.xunmeng.pinduoduo.aop_defensor.l.m(optJSONObject.toString()) > b) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00075SV\u0005\u0007%s\u0005\u0007%d", "0", optJSONObject, Integer.valueOf(b));
                    return null;
                }
                return optJSONObject;
            } catch (Throwable th) {
                PLog.e("Uno.StartParamsParser", "biz_params must be JSONObject", th);
                return null;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Sy", "0");
        return null;
    }

    private static int b() {
        try {
            return Integer.parseInt(com.xunmeng.pinduoduo.apollo.a.l().y("uno.biz_params_length", "100"));
        } catch (NumberFormatException e) {
            PLog.e("Uno.StartParamsParser", "getBizParamsLengthConfig, exception", e);
            return 100;
        }
    }
}
