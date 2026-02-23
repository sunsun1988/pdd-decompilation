package com.xunmeng.pinduoduo.timeline.big_imge;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BigPageExtraReq {
    @SerializedName("broadcast_scid")
    private String broadcastScid;
    @SerializedName("broadcast_sn")
    private String broadcastSn;

    public String toString() {
        return "BigPageExtraReq{broadcastUid=" + this.broadcastScid + ", broadcastSn=" + this.broadcastSn + '}';
    }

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
