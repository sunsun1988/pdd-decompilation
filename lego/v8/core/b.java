package com.xunmeng.pinduoduo.lego.v8.core;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static Map<String, String> a(Map<String, String> map, c cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "lego_ssr_api_domain", com.xunmeng.pinduoduo.lego.dependency.a.g().aw());
        if (cVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "stackType", "Lego");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ldsApi", cVar.cK());
                jSONObject.put("bundleVersion", cVar.at());
            } catch (JSONException e) {
                cVar.bw().e("ILegoErrorTracker", "addLegoExtraInfoToPayload: stackExt JSONException: ", e);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "stackExt", jSONObject.toString());
            if (cVar.da()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "stack", cVar.cN());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "stack", cVar.cM());
            }
        }
        return map;
    }
}
