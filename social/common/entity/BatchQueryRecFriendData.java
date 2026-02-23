package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BatchQueryRecFriendData implements Serializable {
    private static final String TAG = "LittleFriendRecData";
    @SerializedName("rec_user_list")
    private List<FriendInfo> friendInfoList;
    @SerializedName("last_scid")
    private String lastScid;
    @SerializedName("list_id")
    private String listId;

    public List<FriendInfo> getFriendInfoList() {
        if (this.friendInfoList == null) {
            this.friendInfoList = new ArrayList(0);
        }
        return this.friendInfoList;
    }

    public void setFriendInfoList(List<FriendInfo> list) {
        this.friendInfoList = list;
    }

    public void setLastScid(String str) {
        this.lastScid = str;
    }

    public void setListId(String str) {
        this.listId = str;
    }

    public String getLastScid() {
        return this.lastScid;
    }

    public String getListId() {
        return this.listId;
    }
}
