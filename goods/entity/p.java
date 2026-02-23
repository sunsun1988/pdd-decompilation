package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {
    @SerializedName("bg_color")

    /* renamed from: a  reason: collision with root package name */
    public String f15825a;
    @SerializedName("bg_pic_url")
    public String b;
    @SerializedName("bg_icon")
    public l c;
    @SerializedName("bg_icon_right")
    public int d;
    @SerializedName("bg_icon_bottom")
    public int e;
    @SerializedName("first_line_rich_list")
    private List<l> h;
    @SerializedName("second_line_rich_list")
    private List<l> i;

    public List<l> f() {
        return this.h;
    }

    public List<l> g() {
        return this.i;
    }
}
