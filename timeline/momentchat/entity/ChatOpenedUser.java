package com.xunmeng.pinduoduo.timeline.momentchat.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChatOpenedUser {
    @SerializedName("opened_amount")
    private long amount;
    private String avatar;
    @SerializedName("display_name")
    private String displayName;
    @SerializedName("is_lucky")
    private boolean isLucky;
    @SerializedName("user_info_url")
    private String jumpUrl;
    private String scid;
    @SerializedName("opened_time")
    private long timestamp;

    public void setAmount(long j) {
        this.amount = j;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setLucky(boolean z) {
        this.isLucky = z;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public long getAmount() {
        return this.amount;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getScid() {
        return this.scid;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isLucky() {
        return this.isLucky;
    }
}
