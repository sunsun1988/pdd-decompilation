package com.xunmeng.pinduoduo.comment.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13670a;
    @SerializedName("sticker_url")
    private String f;
    @SerializedName("sticker_name")
    private String g;

    public void c(String str) {
        this.f = str;
    }

    public void e(String str) {
        this.g = str;
    }

    public String b() {
        return this.f;
    }

    public String d() {
        return this.g;
    }
}
