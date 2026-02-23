package com.xunmeng.pinduoduo.app_default_home.util;

import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    public static Map<String, String> a(Map<String, String> map, JsonElement jsonElement) {
        if (map != null) {
            return map;
        }
        if (jsonElement == null) {
            return null;
        }
        try {
            return (Map) new com.google.gson.e().b().i().fromJson(jsonElement, new TypeToken<HashMap<String, String>>() { // from class: com.xunmeng.pinduoduo.app_default_home.util.e_2$1
            }.getType());
        } catch (Exception e) {
            PLog.e("PddHome.ExpTrackUtil", e);
            return null;
        }
    }

    public static void b(EventTrackSafetyUtils.Builder builder, Map<String, String> map) {
        if (builder != null && map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.append(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void c(Map<String, String> map, Map<String, String> map2) {
        if (map != null && map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.remove(entry.getKey());
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_" + entry.getKey(), entry.getValue());
            }
        }
    }
}
