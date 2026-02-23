package com.xunmeng.pinduoduo.social.common.badge;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.UserBrief;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NeverOpenTimelineEntrance {
    @SerializedName("entrance_text")
    private String entranceText;
    @SerializedName("rela_users")
    private List<UserBrief> relaUsers;
    @SerializedName("timeline_count")
    private int timelineCount;
    private List<Notice> timelines;
    @SerializedName("unread_received_friend_appli_count")
    private int unreadFriendApplicationCount;

    public List<UserBrief> getRelaUsers() {
        if (this.relaUsers == null) {
            this.relaUsers = new ArrayList(0);
        }
        return this.relaUsers;
    }

    public List<Notice> getTimelines() {
        if (this.timelines == null) {
            this.timelines = new ArrayList(0);
        }
        return this.timelines;
    }

    public void setEntranceText(String str) {
        this.entranceText = str;
    }

    public void setRelaUsers(List<UserBrief> list) {
        this.relaUsers = list;
    }

    public void setTimelineCount(int i) {
        this.timelineCount = i;
    }

    public void setTimelines(List<Notice> list) {
        this.timelines = list;
    }

    public void setUnreadFriendApplicationCount(int i) {
        this.unreadFriendApplicationCount = i;
    }

    public String getEntranceText() {
        return this.entranceText;
    }

    public int getTimelineCount() {
        return this.timelineCount;
    }

    public int getUnreadFriendApplicationCount() {
        return this.unreadFriendApplicationCount;
    }
}
