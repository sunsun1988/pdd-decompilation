package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static JSONObject buildContractInfo(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("id", str);
            jSONObject5.put("appBase", jSONObject);
            jSONObject5.put("deviceInfo", jSONObject2);
            jSONObject5.put("crashInfoBase", jSONObject3);
            jSONObject5.put("catonInfoBase", jSONObject4);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject5;
    }
}
