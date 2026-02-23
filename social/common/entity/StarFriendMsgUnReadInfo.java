package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StarFriendMsgUnReadInfo {
    @SerializedName("broadcast_scid")
    private String broadcastScid;
    @SerializedName("broadcast_sn")
    private String broadcastSn;

    public void setBroadcastScid(String str) {
        this.broadcastScid = str;
    }

    public void setBroadcastSn(String str) {
        this.broadcastSn = str;
    }

    public String getBroadcastScid() {
        return this.broadcastScid;
    }

    public String getBroadcastSn() {
        return this.broadcastSn;
    }
}
