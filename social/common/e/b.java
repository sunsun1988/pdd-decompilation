package com.xunmeng.pinduoduo.social.common.e;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.config.Configuration;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static JSONObject b;

    private static JSONObject c() {
        JSONObject jSONObject = b;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            String configuration = Configuration.getInstance().getConfiguration("timeline.pxq_error_msg_map", "{\"moment_delete\":{\"80019\":\"今日删除动态超上限，请明日再试\"}}");
            if (TextUtils.isEmpty(configuration)) {
                b = new JSONObject();
            } else {
                b = new JSONObject(configuration);
            }
        } catch (Exception e) {
            b = new JSONObject();
            ThrowableExtension.printStackTrace(e);
        }
        return b;
    }

    public static JSONObject a() {
        return c().optJSONObject("moment_delete");
    }
}
