package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    @SerializedName("card_type")
    private int c;
    @SerializedName("card_data")
    private JsonElement d;

    public int a() {
        return this.c;
    }

    public JsonElement b() {
        return this.d;
    }
}
