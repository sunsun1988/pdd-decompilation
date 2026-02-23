package com.xunmeng.pinduoduo.social.mall.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LikeInfo {
    @SerializedName("like_count")
    private int likeCount;
    @SerializedName("like_member")
    private boolean likeMember;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LikeInfo likeInfo = (LikeInfo) obj;
        return this.likeCount == likeInfo.likeCount && this.likeMember == likeInfo.likeMember;
    }

    public int hashCode() {
        return (this.likeCount * 31) + (this.likeMember ? 1 : 0);
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public void setLikeMember(boolean z) {
        this.likeMember = z;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public boolean isLikeMember() {
        return this.likeMember;
    }
}
