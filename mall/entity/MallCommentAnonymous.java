package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCommentAnonymous {
    @SerializedName("result")
    private int result;
    @SerializedName("review_info")
    private ReviewInfo reviewInfo;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ReviewInfo {
        @SerializedName("anonymous")
        private int anonymous;
        @SerializedName("avatar")
        private String avatar;
        @SerializedName(CommentInfo.CARD_COMMENT)
        private String comment;
        @SerializedName("id")
        private String id;
        @SerializedName("name")
        private String name;
        @SerializedName("review_id")
        private String reviewId;
        @SerializedName("review_operate_status")
        private int reviewOperateStatus;

        public String toString() {
            return "ReviewInfo{id=" + this.id + ", comment=" + this.comment + ", avatar=" + this.avatar + ", name=" + this.name + ", anonymous=" + this.anonymous + ", reviewOperateStatus=" + this.reviewOperateStatus + ", reviewId=" + this.reviewId + '}';
        }

        public void setAnonymous(int i) {
            this.anonymous = i;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setComment(String str) {
            this.comment = str;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setReviewId(String str) {
            this.reviewId = str;
        }

        public int getAnonymous() {
            return this.anonymous;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public String getComment() {
            return this.comment;
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getReviewId() {
            return this.reviewId;
        }

        public int getReviewOperateStatus() {
            return this.reviewOperateStatus;
        }
    }

    public String toString() {
        return "MallCommentAnonymous{result=" + this.result + ", reviewInfo=" + getReviewInfo() + '}';
    }

    public void setResult(int i) {
        this.result = i;
    }

    public void setReviewInfo(ReviewInfo reviewInfo) {
        this.reviewInfo = reviewInfo;
    }

    public int getResult() {
        return this.result;
    }

    public ReviewInfo getReviewInfo() {
        return this.reviewInfo;
    }
}
