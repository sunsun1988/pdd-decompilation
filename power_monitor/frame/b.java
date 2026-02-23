package com.xunmeng.pinduoduo.power_monitor.frame;

import com.xunmeng.core.log.Logger;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String a(Map<String, String> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            Logger.e("PDD.PowerFrameStore", th);
            return com.pushsdk.a.d;
        }
    }
}
