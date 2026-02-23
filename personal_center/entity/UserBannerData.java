package com.xunmeng.pinduoduo.personal_center.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UserBannerData extends DynamicViewEntity {
    public int index = -1;
    @SerializedName("app_name")
    public String name;
    @SerializedName("track_info")
    public JsonElement trackInfo;
    @SerializedName("link_url")
    public String url;
}
