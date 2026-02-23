package com.xunmeng.pinduoduo.social.common.star_friend;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StarFriendLatestData implements Serializable {
    @SerializedName("max_star_limit")
    private int maxStarLimit;
    @SerializedName("star_friend_list")
    private List<StarFriendEntity> starFriendList;

    public List<StarFriendEntity> getStarFriendList() {
        if (this.starFriendList == null) {
            this.starFriendList = new ArrayList(0);
        }
        return this.starFriendList;
    }

    public String toString() {
        return "StarFriendLatestData{maxStarLimit=" + this.maxStarLimit + ", starFriendList=" + this.starFriendList + '}';
    }

    public void setMaxStarLimit(int i) {
        this.maxStarLimit = i;
    }

    public void setStarFriendList(List<StarFriendEntity> list) {
        this.starFriendList = list;
    }

    public int getMaxStarLimit() {
        return this.maxStarLimit;
    }
}
