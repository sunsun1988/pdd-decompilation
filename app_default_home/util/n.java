package com.xunmeng.pinduoduo.app_default_home.util;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    public static HashMap<String, String> a(JsonObject jsonObject, String str) {
        JsonObject g;
        HashMap<String, String> b;
        HashMap<String, String> b2;
        HashMap<String, String> hashMap = new HashMap<>();
        JsonObject g2 = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "stat_track");
        if (g2 != null && (b2 = b(g2)) != null) {
            hashMap.putAll(b2);
        }
        JsonObject g3 = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "stat_track_area_list");
        if (!TextUtils.isEmpty(str) && g3 != null && (g = com.xunmeng.pinduoduo.basekit.util.l.g(g3, str)) != null && (b = b(g)) != null) {
            hashMap.putAll(b);
        }
        return hashMap;
    }

    public static HashMap<String, String> b(JsonObject jsonObject) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (jsonObject != null && (entrySet = jsonObject.entrySet()) != null && !entrySet.isEmpty()) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
            return hashMap;
        }
        return null;
    }

    public static HashMap<String, String> c(Map<String, JsonElement> map) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (map != null && (entrySet = map.entrySet()) != null && !entrySet.isEmpty()) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
            return hashMap;
        }
        return null;
    }

    public static Map<String, Object> e(HomeBodyEntity homeBodyEntity, String str) {
        if (homeBodyEntity == null) {
            return null;
        }
        HashMap hashMap = new HashMap(3);
        if (homeBodyEntity.getFeedsId() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "feeds_id", homeBodyEntity.getFeedsId());
        }
        if (str != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", str);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "from_cache", Integer.valueOf(homeBodyEntity.fromCache ? 1 : 0));
        return hashMap;
    }

    public static Map<String, Object> f(boolean z) {
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "from_cache", Integer.valueOf(z ? 1 : 0));
        return hashMap;
    }

    public static void d(Goods goods) {
        Map<String, JsonElement> trackInfo = goods.getTrackInfo();
        if (trackInfo != null && trackInfo.containsKey("ad")) {
            d.c(108, "Detect unexpected ad", "product = " + goods + ", track_info = " + trackInfo);
            trackInfo.remove("ad");
        }
    }
}
