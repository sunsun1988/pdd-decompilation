package com.xunmeng.pinduoduo.notificationbox.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ThemeTag {
    @SerializedName("client_description")
    private String clientDescription;
    @SerializedName("icon_url")
    private String iconUrl;
    @SerializedName("is_closed")
    private boolean isClosed;
    @SerializedName("tag_id")
    private long tagId;
    @SerializedName("tag_name")
    private String tagName;

    public void setClosed(boolean z) {
        this.isClosed = z;
    }

    public String getClientDescription() {
        return this.clientDescription;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public long getTagId() {
        return this.tagId;
    }

    public String getTagName() {
        return this.tagName;
    }

    public boolean isClosed() {
        return this.isClosed;
    }
}
