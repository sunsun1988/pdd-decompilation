package com.xunmeng.pinduoduo.lego.v8.d;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.k;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private JSONObject c;

    public void a(String str, String str2) {
        JSONObject jSONObject = this.c;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public String b() {
        JSONObject jSONObject = this.c;
        if (jSONObject == null) {
            return com.pushsdk.a.d;
        }
        return jSONObject.toString();
    }

    public c() {
        try {
            this.c = k.a(d.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
