package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GuideCommonResponse {
    @SerializedName("is_success")
    private int isSuccess;

    public boolean isSuccess() {
        if (this.isSuccess == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "GuideCommonResponse{isSuccess=" + this.isSuccess + '}';
    }

    public GuideCommonResponse(int i) {
        this.isSuccess = i;
    }

    public void setSuccess(int i) {
        this.isSuccess = i;
    }
}
