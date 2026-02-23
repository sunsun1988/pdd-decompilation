package com.xunmeng.pinduoduo.social.common.badge;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.UserBrief;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ComHint {
    @SerializedName(User.ROLE_USER)
    protected UserBrief user;

    public void setUser(UserBrief userBrief) {
        this.user = userBrief;
    }

    public UserBrief getUser() {
        return this.user;
    }
}
