package com.xunmeng.pinduoduo.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DislikeEntity {
    private transient String imageUrl;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("tips")
    private String tips;
    @SerializedName("type")
    private int type;

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getTips() {
        return this.tips;
    }

    public int getType() {
        return this.type;
    }
}
