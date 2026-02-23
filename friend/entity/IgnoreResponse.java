package com.xunmeng.pinduoduo.friend.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class IgnoreResponse {
    @SerializedName("is_success")
    private int success;

    public boolean isSuccess() {
        if (this.success == 1) {
            return true;
        }
        return false;
    }
}
