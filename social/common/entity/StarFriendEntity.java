package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StarFriendEntity extends FriendInfo {
    @SerializedName("unread_broadcast_sn_set")
    private List<String> unReadBroadcastSnSet;

    public List<String> getUnReadBroadcastSnSet() {
        if (this.unReadBroadcastSnSet == null) {
            this.unReadBroadcastSnSet = new ArrayList(0);
        }
        return this.unReadBroadcastSnSet;
    }

    @Override // com.xunmeng.pinduoduo.social.common.entity.FriendInfo
    public String toString() {
        return "StarFriendEntity{unReadBroadcastSnSet=" + this.unReadBroadcastSnSet + ", scid='" + this.scid + "', avatar='" + this.avatar + "', displayName='" + this.displayName + '}';
    }

    public void setUnReadBroadcastSnSet(List<String> list) {
        this.unReadBroadcastSnSet = list;
    }
}
