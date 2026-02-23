package com.xunmeng.pinduoduo.timeline.moment_list.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentFriendsOrderResp {
    @SerializedName("broadcast_key_list")
    private List<JsonObject> broadcastKeyList;
    @SerializedName("cate_title")
    private String cateTitle;
    @SerializedName("cursor")
    private String cursor;
    @SerializedName("friend_info")
    private User friendInfo;
    @SerializedName("has_more")
    private boolean hasMore;
    @SerializedName("detail_timelines")
    private List<Moment> moments;
    private int period;
    @SerializedName("ranking_list_id")
    private String rankingListId;
    private String title;

    public List<JsonObject> getBroadcastKeyList() {
        if (this.broadcastKeyList == null) {
            this.broadcastKeyList = new ArrayList(0);
        }
        return this.broadcastKeyList;
    }

    public List<Moment> getMoments() {
        if (this.moments == null) {
            this.moments = new ArrayList(0);
        }
        return this.moments;
    }

    public void setBroadcastKeyList(List<JsonObject> list) {
        this.broadcastKeyList = list;
    }

    public void setCateTitle(String str) {
        this.cateTitle = str;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setFriendInfo(User user) {
        this.friendInfo = user;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setMoments(List<Moment> list) {
        this.moments = list;
    }

    public void setPeriod(int i) {
        this.period = i;
    }

    public void setRankingListId(String str) {
        this.rankingListId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCateTitle() {
        return this.cateTitle;
    }

    public String getCursor() {
        return this.cursor;
    }

    public User getFriendInfo() {
        return this.friendInfo;
    }

    public int getPeriod() {
        return this.period;
    }

    public String getRankingListId() {
        return this.rankingListId;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
