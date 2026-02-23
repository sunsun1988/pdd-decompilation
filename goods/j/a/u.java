package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends a<JsonElement> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public void c(Context context, JsonElement jsonElement, LegoSection legoSection) {
        if (legoSection != null && !jsonElement.isJsonNull() && jsonElement.isJsonObject()) {
            legoSection.setData((JsonObject) jsonElement);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: g */
    public JsonElement b(JsonElement jsonElement) {
        return jsonElement;
    }
}
