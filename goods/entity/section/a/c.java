package com.xunmeng.pinduoduo.goods.entity.section.a;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.goods.entity.h;
import com.xunmeng.pinduoduo.goods.entity.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    @SerializedName("has_yellow_tips")

    /* renamed from: a  reason: collision with root package name */
    public boolean f15833a;
    @SerializedName("jump_url")
    public String b;
    @SerializedName("click_track")
    public h c;
    @SerializedName("merge_order_layer_info")
    public JsonObject d;
    @SerializedName("yellow_tips_copywriting")
    private List<l> h;
    @SerializedName("merge_order_goods_image_url_list")
    private List<String> i;
    @SerializedName("imp_tracks")
    private List<h> j;

    public List<l> e() {
        return this.h;
    }

    public List<String> f() {
        return this.i;
    }

    public List<h> g() {
        return this.j;
    }
}
