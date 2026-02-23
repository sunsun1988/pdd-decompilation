package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallHeadActGood {
    @SerializedName("hd_thumb_url")
    private String hdThumbUrl;
    @SerializedName("goods_id")
    private String id;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("goods_name")
    private String name;
    @SerializedName("thumb_url")
    private String thumbUrl;

    public void setHdThumbUrl(String str) {
        this.hdThumbUrl = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public String getHdThumbUrl() {
        return this.hdThumbUrl;
    }

    public String getId() {
        return this.id;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }
}
