package com.xunmeng.pinduoduo.timeline.redenvelope.c;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.r;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static String a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("info");
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(optJSONObject).h(c.f24445a).j(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str) && optJSONObject != null) {
            Uri.Builder buildUpon = r.a(str).buildUpon();
            Iterator<String> it = a.b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                buildUpon.appendQueryParameter(next, optJSONObject.optString(next));
            }
            return buildUpon.toString();
        }
        return str;
    }
}
