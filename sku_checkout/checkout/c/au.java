package com.xunmeng.pinduoduo.sku_checkout.checkout.c;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class au {
    public static String a(Map<String, String> map, String str) {
        if (map != null && !TextUtils.isEmpty(str)) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "_oc_" + str);
        }
        return null;
    }

    public static String b(JSONObject jSONObject, String str) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            return jSONObject.optString(str);
        }
        return null;
    }
}
