package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewTimelineInfo {
    @Expose
    public boolean isInExcessOfScreen;
    @Expose
    public boolean isReviewEnd;
    @Expose
    public boolean isScrollable;
    @SerializedName("news_count")
    private int newsCount;
    @SerializedName("news_style")
    private int newsStyle;
    @SerializedName("news_text")
    private String newsText;
    @Expose
    public int progress;
    @SerializedName("red_envelope_text")
    private String redEnvelopeText;
    @SerializedName("red_envelope_user_list")
    private List<User> redEnvelopeUserList;
    @SerializedName("timeline_cursor")
    private long timelineCursor;
    @SerializedName("user_list")
    private List<User> userList;

    public List<String> getAvatarList() {
        ArrayList arrayList = new ArrayList();
        List<User> userList = getUserList();
        if (userList.isEmpty()) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(userList);
        while (V.hasNext()) {
            User user = (User) V.next();
            if (user != null && !TextUtils.isEmpty(user.getAvatar())) {
                arrayList.add(user.getAvatar());
            }
        }
        return arrayList;
    }

    public List<String> getRedEnvelopeAvatarList() {
        ArrayList arrayList = new ArrayList();
        List<User> redEnvelopeUserList = getRedEnvelopeUserList();
        if (redEnvelopeUserList.isEmpty()) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(redEnvelopeUserList);
        while (V.hasNext()) {
            User user = (User) V.next();
            if (user != null && !TextUtils.isEmpty(user.getAvatar())) {
                arrayList.add(user.getAvatar());
            }
        }
        return arrayList;
    }

    public List<User> getRedEnvelopeUserList() {
        if (this.redEnvelopeUserList == null) {
            this.redEnvelopeUserList = new ArrayList(0);
        }
        return this.redEnvelopeUserList;
    }

    public List<User> getUserList() {
        if (this.userList == null) {
            this.userList = new ArrayList(0);
        }
        return this.userList;
    }

    public String toString() {
        return "NewTimelineInfo{userList=" + this.userList + ", newsCount=" + this.newsCount + ", newsText='" + this.newsText + "', timelineCursor=" + this.timelineCursor + ", isReviewEnd=" + this.isReviewEnd + ", progress=" + this.progress + ", redEnvelopeText=" + this.redEnvelopeText + ", isInExcessOfScreen=" + this.isInExcessOfScreen + ", isScrollable=" + this.isScrollable + '}';
    }

    public void setNewsCount(int i) {
        this.newsCount = i;
    }

    public void setNewsStyle(int i) {
        this.newsStyle = i;
    }

    public void setNewsText(String str) {
        this.newsText = str;
    }

    public void setTimelineCursor(long j) {
        this.timelineCursor = j;
    }

    public void setUserList(List<User> list) {
        this.userList = list;
    }

    public int getNewsCount() {
        return this.newsCount;
    }

    public int getNewsStyle() {
        return this.newsStyle;
    }

    public String getNewsText() {
        return this.newsText;
    }

    public String getRedEnvelopeText() {
        return this.redEnvelopeText;
    }

    public long getTimelineCursor() {
        return this.timelineCursor;
    }
}
