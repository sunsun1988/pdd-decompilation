package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static HashMap<String, Object> a(JsonElement jsonElement) {
        HashMap<String, Object> hashMap = new HashMap<>(8);
        if (jsonElement != null) {
            try {
                JSONObject jSONObject = new JSONObject(jsonElement.toString());
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if (!TextUtils.isEmpty(next) && opt != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, next, opt);
                    }
                }
            } catch (Exception e) {
                Logger.logE("DetailDataHelper", com.pushsdk.a.d + e, "0");
                int i = com.xunmeng.pinduoduo.goods.m.a.a.e;
                String str = com.xunmeng.pinduoduo.goods.m.a.a.f;
                com.xunmeng.pinduoduo.goods.m.a.c.a(i, str, com.pushsdk.a.d + e);
            }
        }
        return hashMap;
    }

    public static String b(JsonElement jsonElement) {
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            if (jsonElement.isJsonPrimitive()) {
                return jsonElement.getAsString();
            }
            return jsonElement.toString();
        }
        return null;
    }

    public static void c(Map<String, String> map, String str, String str2) {
        if (map != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, str2);
        }
    }
}
