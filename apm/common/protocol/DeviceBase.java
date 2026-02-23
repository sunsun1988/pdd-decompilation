package com.xunmeng.pinduoduo.apm.common.protocol;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class DeviceBase implements Serializable {
    public static JSONObject buildDeviceBase(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, Float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", str);
            jSONObject.put("androidId", str2);
            jSONObject.put("brand", str3);
            jSONObject.put("model", str4);
            jSONObject.put("rom", str5);
            jSONObject.put("cpuArch", str6);
            jSONObject.put("osVer", str7);
            jSONObject.put("rootFlag", z);
            jSONObject.put("locale", str8);
            jSONObject.put("sdCardFreeSize", f);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm", "buildDeviceBase fail.", e);
        }
        return jSONObject;
    }
}
