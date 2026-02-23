package com.xunmeng.pinduoduo.search.s;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.f;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GoodsSpecialText;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y {
    private static final String e = "y";

    public static void a(Context context, com.xunmeng.pinduoduo.app_search_common.filter.e eVar) {
        f(context, eVar, true);
    }

    public static void c(Context context, com.xunmeng.pinduoduo.app_search_common.filter.e eVar) {
        f(context, eVar, false);
    }

    public static void b(Context context, com.xunmeng.pinduoduo.app_search_common.filter.e eVar, boolean z) {
        if (context != null && eVar != null && eVar.d() != null) {
            i(true, eVar, z);
            f(context, eVar, true);
        }
    }

    private static void f(Context context, com.xunmeng.pinduoduo.app_search_common.filter.e eVar, boolean z) {
        f.a aVar;
        if (context != null && eVar != null && eVar.d() != null) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.f d = eVar.d();
            if (z) {
                aVar = d.f7797a;
            } else {
                aVar = d.b;
            }
            if (aVar == null) {
                return;
            }
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).pageElSn(aVar.f7798a);
            g(pageElSn, aVar.b());
            if (z) {
                pageElSn.click().track();
            } else {
                pageElSn.impr().track();
            }
        }
    }

    private static void g(EventTrackSafetyUtils.Builder builder, Map<String, JsonElement> map) {
        if (builder != null && map != null) {
            h(builder, map.entrySet());
        }
    }

    private static void i(boolean z, com.xunmeng.pinduoduo.app_search_common.filter.e eVar, boolean z2) {
        f.a aVar;
        String str;
        if (eVar != null && eVar.d() != null) {
            if (z) {
                aVar = eVar.d().f7797a;
            } else {
                aVar = eVar.d().b;
            }
            if (aVar != null && aVar.b() != null) {
                if (z2) {
                    str = "1";
                } else {
                    str = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(aVar.b(), "is_selected", new com.google.gson.l(str));
            }
        }
    }

    public static void d(Map<String, String> map, Goods goods) {
        JsonElement trackInfo;
        GoodsSpecialText goodsSpecialText = goods.getGoodsSpecialText();
        if (goodsSpecialText != null && (trackInfo = goodsSpecialText.getTrackInfo()) != null && trackInfo.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : trackInfo.getAsJsonObject().entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null) {
                    if (value.isJsonPrimitive()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, value.getAsString());
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, value.toString());
                    }
                }
            }
        }
    }

    private static void h(EventTrackSafetyUtils.Builder builder, Set<Map.Entry<String, JsonElement>> set) {
        for (Map.Entry<String, JsonElement> entry : set) {
            try {
                JsonElement value = entry.getValue();
                if (value instanceof com.google.gson.l) {
                    com.google.gson.l lVar = (com.google.gson.l) value;
                    if (lVar.e()) {
                        value = lVar.getAsString();
                    }
                }
                builder.append(entry.getKey(), value);
            } catch (Exception e2) {
                PLog.logE(e, com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
            }
        }
    }
}
