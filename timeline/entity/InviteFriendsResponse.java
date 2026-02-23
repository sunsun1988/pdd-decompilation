package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InviteFriendsResponse {
    @SerializedName("at_info")
    private Moment.AtInfo atInfo;
    @SerializedName("executed")
    private boolean executed;
    @SerializedName(ErrorPayload.STYLE_TOAST)
    private String toast;

    public String toString() {
        return "InviteFriendsResponse{executed=" + this.executed + ", atInfo=" + this.atInfo + ", toast='" + this.toast + "'}";
    }

    public void setAtInfo(Moment.AtInfo atInfo) {
        this.atInfo = atInfo;
    }

    public void setExecuted(boolean z) {
        this.executed = z;
    }

    public void setToast(String str) {
        this.toast = str;
    }

    public Moment.AtInfo getAtInfo() {
        return this.atInfo;
    }

    public String getToast() {
        return this.toast;
    }

    public boolean isExecuted() {
        return this.executed;
    }
}
