package com.xunmeng.pinduoduo.timeline.moment_detail.entity;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AlbumBottomRecEntity {
    private String mReturnUrl;
    private Moment moment;
    private Review.ReviewVideo reviewVideo;

    public AlbumBottomRecEntity(Moment moment, Review.ReviewVideo reviewVideo, String str) {
        this.moment = moment;
        this.reviewVideo = reviewVideo;
        this.mReturnUrl = str;
    }

    public Moment getMoment() {
        return this.moment;
    }

    public Review.ReviewVideo getReviewVideo() {
        return this.reviewVideo;
    }

    public String getmReturnUrl() {
        return this.mReturnUrl;
    }
}
