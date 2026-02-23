package com.xunmeng.pinduoduo.personal_center.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    @SerializedName("target_app_name")

    /* renamed from: a  reason: collision with root package name */
    public String f19179a;
    @SerializedName("link_url")
    public String b;
    @SerializedName("track_info")
    public JsonElement c;
    @SerializedName("type")
    public int d;
    @SerializedName("dy_data")
    private JsonElement g;
    @SerializedName("dy_template")
    private JsonElement h;

    public UserBannerData e() {
        UserBannerData userBannerData = new UserBannerData();
        userBannerData.name = this.f19179a;
        userBannerData.trackInfo = this.c;
        userBannerData.url = this.b;
        userBannerData.setData(this.g);
        userBannerData.setDyTemplate(this.h);
        return userBannerData;
    }

    public DynamicViewEntity f() {
        DynamicViewEntity dynamicViewEntity = new DynamicViewEntity();
        dynamicViewEntity.setData(this.g);
        dynamicViewEntity.setDyTemplate(this.h);
        return dynamicViewEntity;
    }
}
