package com.xunmeng.pinduoduo.friend.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RecommendFriendResponse {
    @SerializedName("friend_avatar_list")
    private List<String> friendAvatarList;
    @SerializedName("has_more")
    private boolean hasMore;
    private boolean hasSendRequest;
    @SerializedName("last_scid")
    private String lastScid;
    @SerializedName(alternate = {"neighbor_rec_list", "neighbor_frd_list", "recommend_user_list"}, value = "rec_user_list")
    private List<FriendInfo> list;
    @SerializedName("list_id")
    private String listId;
    @SerializedName("style_type")
    private int styleType;
    @SerializedName("title")
    private String title;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return getList().equals(((RecommendFriendResponse) obj).getList());
        }
        return false;
    }

    public List<String> getFriendAvatarList() {
        List<String> list = this.friendAvatarList;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public List<FriendInfo> getList() {
        if (this.list == null) {
            this.list = new ArrayList(0);
        }
        return this.list;
    }

    public int hashCode() {
        return getList().hashCode();
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setHasSendRequest(boolean z) {
        this.hasSendRequest = z;
    }

    public void setLastScid(String str) {
        this.lastScid = str;
    }

    public void setList(List<FriendInfo> list) {
        this.list = list;
    }

    public void setListId(String str) {
        this.listId = str;
    }

    public void setStyleType(int i) {
        this.styleType = i;
    }

    public String getLastScid() {
        return this.lastScid;
    }

    public String getListId() {
        return this.listId;
    }

    public int getStyleType() {
        return this.styleType;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isHasSendRequest() {
        return this.hasSendRequest;
    }
}
