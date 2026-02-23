package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommonFriendInfo {
    public static final int DISPLAY_TYPE_SHOW_COMMON_NUMBER = 1;
    public static final int DISPLAY_TYPE_SHOW_HIGHEST = 2;
    @SerializedName("common_friend_cnt")
    private int commonFriendCnt;
    @SerializedName("display_friend")
    private User displayFriend;
    @SerializedName("display_type")
    private int displayType;

    public void setCommonFriendCnt(int i) {
        this.commonFriendCnt = i;
    }

    public void setDisplayFriend(User user) {
        this.displayFriend = user;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public int getCommonFriendCnt() {
        return this.commonFriendCnt;
    }

    public User getDisplayFriend() {
        return this.displayFriend;
    }

    public int getDisplayType() {
        return this.displayType;
    }
}
