package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallForwardReview {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName(com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo.CARD_COMMENT)
    private String comment;
    @SerializedName("goods_info")
    private Moment.Goods goodsInfo;
    @SerializedName("name")
    private String name;
    @SerializedName("review_detail_url")
    private String reviewDetailUrl;
    @SerializedName("review_id")
    private String reviewId;
    @SerializedName("review_picture_list")
    private List<ReviewPicInfo> reviewPicInfoList;
    @SerializedName("review_tag_list")
    private List<ReviewTag> reviewTagList;
    @SerializedName("review_video")
    private Review.ReviewVideo reviewVideo;
    @SerializedName("time")
    private long time;

    public List<ReviewPicInfo> getReviewPicInfoList() {
        if (this.reviewPicInfoList == null) {
            this.reviewPicInfoList = new ArrayList(0);
        }
        return this.reviewPicInfoList;
    }

    public List<ReviewTag> getReviewTagList() {
        if (this.reviewTagList == null) {
            this.reviewTagList = new ArrayList(0);
        }
        return this.reviewTagList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ReviewTag {
        @SerializedName("tag_type")
        private int tagType;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public void setTagType(int i) {
            this.tagType = i;
        }

        public void setText(String str) {
            this.text = str;
        }

        public int getTagType() {
            return this.tagType;
        }

        public String getText() {
            return this.text;
        }
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setGoodsInfo(Moment.Goods goods) {
        this.goodsInfo = goods;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setReviewDetailUrl(String str) {
        this.reviewDetailUrl = str;
    }

    public void setReviewId(String str) {
        this.reviewId = str;
    }

    public void setReviewPicInfoList(List<ReviewPicInfo> list) {
        this.reviewPicInfoList = list;
    }

    public void setReviewTagList(List<ReviewTag> list) {
        this.reviewTagList = list;
    }

    public void setReviewVideo(Review.ReviewVideo reviewVideo) {
        this.reviewVideo = reviewVideo;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getComment() {
        return this.comment;
    }

    public Moment.Goods getGoodsInfo() {
        return this.goodsInfo;
    }

    public String getName() {
        return this.name;
    }

    public String getReviewDetailUrl() {
        return this.reviewDetailUrl;
    }

    public String getReviewId() {
        return this.reviewId;
    }

    public Review.ReviewVideo getReviewVideo() {
        return this.reviewVideo;
    }

    public long getTime() {
        return this.time;
    }
}
