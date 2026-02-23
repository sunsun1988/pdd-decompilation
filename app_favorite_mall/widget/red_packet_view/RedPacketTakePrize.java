package com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RedPacketTakePrize {
    @SerializedName(Consts.ERRPR_CODE)
    private long errorCode = -1;
    @SerializedName("error_toast")
    private String errorMsg;
    @SerializedName("server_time")
    private long serverTime;

    public boolean errorCodeToLink() {
        long j = this.errorCode;
        if (j != 220001 && j != 220002) {
            return false;
        }
        return true;
    }

    public void setErrorCode(long j) {
        this.errorCode = j;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setServerTime(long j) {
        this.serverTime = j;
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getServerTime() {
        return this.serverTime;
    }
}
