package com.xunmeng.pinduoduo.index.d;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.entity.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static Map<String, String> b(Map<String, JsonElement> map) {
        HashMap hashMap = new HashMap(8);
        if (map != null) {
            for (Map.Entry<String, JsonElement> entry : map.entrySet()) {
                l.I(hashMap, entry.getKey(), c(entry.getValue()));
            }
        }
        return hashMap;
    }

    private static String c(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        return jsonElement.toString();
    }

    public static Map<String, String> a(Context context, int i, d dVar, boolean z) {
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(context).pageElSn(2005583).append("tag_goods_idx", i).append("tag_goods_id", dVar.getGoodsId()).append("ranking_list_tag", dVar.rankingListTagTrackInfo);
        if (z) {
            append.click();
        } else {
            append.impr();
        }
        return append.track();
    }
}
