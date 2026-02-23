package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r {
    @SerializedName("discount_vo")

    /* renamed from: a  reason: collision with root package name */
    public a f15077a;
    @SerializedName("link_display_vo")
    public a b;
    @SerializedName("prompt_promotion_info_list")
    public JsonElement c;
    @SerializedName("bg_color")
    private String g;
    @SerializedName("click_on_bg_color")
    private String h;

    public String d() {
        return StringUtil.getNonNullString(this.g);
    }

    public String e() {
        return StringUtil.getNonNullString(this.h);
    }

    public boolean f() {
        a aVar;
        a aVar2 = this.f15077a;
        if ((aVar2 != null && !aVar2.a()) || ((aVar = this.b) != null && !aVar.a())) {
            return false;
        }
        return true;
    }
}
