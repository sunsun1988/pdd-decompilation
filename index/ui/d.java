package com.xunmeng.pinduoduo.index.ui;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static void a(JsonElement jsonElement, String... strArr) {
        if (jsonElement != null && jsonElement.isJsonObject() && strArr != null) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            for (String str : strArr) {
                JsonElement jsonElement2 = asJsonObject.get(str);
                if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                    asJsonObject.addProperty(str, jsonElement2.getAsString());
                }
            }
        }
    }

    public static void b(List<Goods> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            a(((Goods) V.next()).ad, "match_weight");
        }
    }
}
