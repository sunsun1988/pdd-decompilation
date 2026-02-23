package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ax {
    @SerializedName("desc")
    private String g;
    @SerializedName("background_color")
    private String h;
    @SerializedName("script_color")
    private String i;
    @SerializedName("type")
    private Integer j;
    @SerializedName("avatars")
    private List<String> k;

    public void d(String str) {
        this.i = str;
    }

    public String a() {
        return this.g;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.i;
    }

    public Integer e() {
        return this.j;
    }

    public List<String> f() {
        return this.k;
    }
}
