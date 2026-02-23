package com.xunmeng.pinduoduo.popup.entity.ext;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DowngradeExt {
    @SerializedName("downgrade")
    int downgrade = 0;

    public boolean isDowngrade() {
        if (this.downgrade == 1) {
            return true;
        }
        return false;
    }
}
