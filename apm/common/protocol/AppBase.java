package com.xunmeng.pinduoduo.apm.common.protocol;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppBase implements Serializable {
    public static JSONObject buildAppBase(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("bundleId", str);
            jSONObject2.put("platform", str2);
            jSONObject2.put("version", str3);
            jSONObject2.put("buildNo", str4);
            jSONObject2.put("channel", str5);
            jSONObject2.put("internalNo", str6);
            jSONObject2.put("subType", str7);
            jSONObject2.put("userId", str8);
            jSONObject2.put("appId", str9);
            jSONObject2.put("otherData", jSONObject);
            jSONObject2.put("appKey", com.pushsdk.a.d);
            jSONObject2.put("pullLiveSign", z);
            jSONObject2.put("userActionSign", z2);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm", "buildAppBase fail", e);
        }
        return jSONObject2;
    }
}
