package com.xunmeng.pinduoduo.lego.v8.d;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static String d;

    public static String a() {
        if (TextUtils.isEmpty(d)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("environment", b());
                jSONObject.put("ua", c());
                d = jSONObject.toString();
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return d;
    }

    public static String b() {
        if (NewAppConfig.d()) {
            return "staging";
        }
        if (NewAppConfig.c()) {
            return "hutaojie";
        }
        return com.pushsdk.a.c;
    }

    public static String c() {
        return com.xunmeng.pinduoduo.user_agent.c.a();
    }
}
