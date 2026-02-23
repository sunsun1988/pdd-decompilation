package com.xunmeng.pinduoduo.timeline.jsapi.b;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(JSONObject jSONObject, boolean z) {
        try {
            jSONObject.put("success", z);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public static void b(JSONObject jSONObject, JSONArray jSONArray) {
        try {
            jSONObject.put("friend_list", jSONArray);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public static void c(JSONObject jSONObject, JSONArray jSONArray) {
        try {
            jSONObject.put("conv_list", jSONArray);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
