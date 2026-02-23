package com.xunmeng.pinduoduo.profile;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class HistoryProfilePhotoData {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("avatar_hd")
    private String avatar_hd;

    public String getHdAvatar() {
        if (!TextUtils.isEmpty(this.avatar_hd)) {
            return this.avatar_hd;
        }
        return this.avatar;
    }

    public String getAvatar() {
        return this.avatar;
    }
}
