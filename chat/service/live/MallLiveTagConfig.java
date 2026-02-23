package com.xunmeng.pinduoduo.chat.service.live;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallLiveTagConfig {
    @SerializedName("live_tag_url")
    private String liveTagUrl;
    @SerializedName("tag_width")
    private int tagWidth;

    public String getLiveTagUrl() {
        return this.liveTagUrl;
    }

    public int getTagWidth() {
        return this.tagWidth;
    }
}
