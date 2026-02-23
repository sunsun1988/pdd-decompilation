package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    @SerializedName("title_icon")

    /* renamed from: a  reason: collision with root package name */
    public q f15810a;
    @SerializedName("sub_title_icon")
    public q b;
    @SerializedName("sub_title_bg_url")
    public String c;
    @SerializedName("bg_url")
    public String d;
    @SerializedName("title")
    private List<l> h;
    @SerializedName("title_tag")
    private List<l> i;
    @SerializedName("sub_title")
    private List<l> j;

    public List<l> e() {
        return this.h;
    }

    public List<l> f() {
        return this.j;
    }

    public List<l> g() {
        return this.i;
    }
}
