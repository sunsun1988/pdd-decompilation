package com.xunmeng.pinduoduo.secure.c;

import android.content.Context;
import android.os.Build;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public JSONObject a(Context context, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!map.containsKey("version")) {
                jSONObject.put("version", 1);
            }
            for (String str : map.keySet()) {
                jSONObject.put(str, l.h(map, str));
            }
            jSONObject.put("acc_server_list", b.a().h(context));
            jSONObject.put("running_process", b.a().g(context));
            jSONObject.put("fingerprint", Build.FINGERPRINT);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
