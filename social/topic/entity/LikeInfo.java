package com.xunmeng.pinduoduo.social.topic.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LikeInfo {
    @SerializedName("like_count")
    private int likeCount;
    @SerializedName("like_count_text")
    private String likeCountVague;
    private String likeName;
    private boolean liked;
    @SerializedName("liked_user_list")
    private List<User> likedStrangers;
    private transient int quoter_status;
    @SerializedName("self_user_info")
    private User selfUserInfo;

    public List<User> getLikedStrangers() {
        if (this.likedStrangers == null) {
            this.likedStrangers = new ArrayList();
        }
        return this.likedStrangers;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public void setLikeCountVague(String str) {
        this.likeCountVague = str;
    }

    public void setLikeName(String str) {
        this.likeName = str;
    }

    public void setLiked(boolean z) {
        this.liked = z;
    }

    public void setLikedStrangers(List<User> list) {
        this.likedStrangers = list;
    }

    public void setQuoter_status(int i) {
        this.quoter_status = i;
    }

    public void setSelfUserInfo(User user) {
        this.selfUserInfo = user;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public String getLikeCountVague() {
        return this.likeCountVague;
    }

    public String getLikeName() {
        return this.likeName;
    }

    public int getQuoter_status() {
        return this.quoter_status;
    }

    public User getSelfUserInfo() {
        return this.selfUserInfo;
    }

    public boolean isLiked() {
        return this.liked;
    }
}
