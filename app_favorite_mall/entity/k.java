package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    @SerializedName("is_show_follow_icon")
    private int e;
    @SerializedName("is_unread")
    private int f;
    @SerializedName("follow_status")
    private int g;
    @SerializedName("p_rec")
    private JsonElement h;

    public JsonElement a() {
        return this.h;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }
}
