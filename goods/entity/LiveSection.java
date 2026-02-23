package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LiveSection {
    @SerializedName("float_from_type")
    private int floatFromType;
    @SerializedName("float_info")
    private JsonElement floatInfo;
    @SerializedName("live_mark_list")
    private int[] liveMarkList;
    @SerializedName("on_live")
    private int onLive;

    public int getFloatFromType() {
        return this.floatFromType;
    }

    public JsonElement getFloatInfo() {
        return this.floatInfo;
    }

    public int[] getLiveMarkList() {
        return this.liveMarkList;
    }

    public int getOnLive() {
        return this.onLive;
    }
}
