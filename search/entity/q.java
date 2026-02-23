package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends Goods {
    @SerializedName("log_map")
    private JsonElement b;

    public JsonElement a() {
        return this.b;
    }
}
