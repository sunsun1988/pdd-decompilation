package com.xunmeng.pinduoduo.timeline.momentchat.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChatShareFriendsResp {
    @SerializedName("friend_list")
    private List<User> friendList;

    public List<User> getFriendList() {
        if (this.friendList == null) {
            this.friendList = new ArrayList();
        }
        return this.friendList;
    }

    public void setFriendList(List<User> list) {
        this.friendList = list;
    }
}
