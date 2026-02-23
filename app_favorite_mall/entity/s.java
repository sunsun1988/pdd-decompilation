package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class s {
    @SerializedName("price_prefix")
    private String f;
    @SerializedName("price")
    private long g;
    @SerializedName("price_info")
    private String h;
    @SerializedName("price_suffix")
    private String i;

    public void d(String str) {
        this.f = str;
    }

    public void e(long j) {
        this.g = j;
    }

    public String a() {
        return this.f;
    }

    public long b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }
}
