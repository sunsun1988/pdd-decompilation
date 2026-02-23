package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Review {
    @SerializedName("comprehensive_dsr")
    private int comprehensiveDsr;
    private String content;
    private int desc_score;
    private int logistics_score;
    @SerializedName("review_pics_info")
    private List<ReviewPicInfo> reviewPicInfos;
    @SerializedName("review_video")
    private ReviewVideo reviewVideo;
    private String review_id;
    private long review_time;
    private int review_type;
    private int service_score;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ReviewVideo {
        @Expose
        private String browserParams;
        @SerializedName("cover_image_height")
        private String coverImageHeight;
        @SerializedName("cover_image_url")
        private String coverImageUrl;
        @SerializedName("cover_image_width")
        private String coverImageWidth;
        @SerializedName("goods_id")
        private String goodsId;
        private int height;
        private int jumpType;
        @SerializedName("link_url")
        private String linkUrl;
        @SerializedName("mall_id")
        private String mallId;
        @SerializedName("need_autoplay")
        private boolean needAutoPlay = true;
        @SerializedName("need_transcode")
        private Boolean needTranscode;
        @Expose
        private int overrideHeight;
        @Expose
        private int overrideWidth;
        private long size;
        private String thumbnailUrl;
        private JsonObject trackInfo;
        private String url;
        private int width;

        public String getCoverImageUrl() {
            String str = this.coverImageUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getLinkUrl() {
            String str = this.linkUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public Boolean getNeedTranscode() {
            boolean z;
            Boolean bool = this.needTranscode;
            if (bool != null && p.g(bool)) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public String getThumbnailUrl() {
            String str = this.thumbnailUrl;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getUrl() {
            String str = this.url;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String toString() {
            return "ReviewVideo{url=" + this.url + "', linkUrl=" + this.linkUrl + "', width=" + this.width + ", height=" + this.height + ", size=" + this.size + ", coverImageUrl='" + this.coverImageUrl + "', coverImageWidth='" + this.coverImageWidth + "', coverImageHeight='" + this.coverImageHeight + "', thumbnailUrl='" + this.thumbnailUrl + "'}";
        }

        public void setBrowserParams(String str) {
            this.browserParams = str;
        }

        public void setCoverImageHeight(String str) {
            this.coverImageHeight = str;
        }

        public void setCoverImageUrl(String str) {
            this.coverImageUrl = str;
        }

        public void setCoverImageWidth(String str) {
            this.coverImageWidth = str;
        }

        public void setGoodsId(String str) {
            this.goodsId = str;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setJumpType(int i) {
            this.jumpType = i;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public void setMallId(String str) {
            this.mallId = str;
        }

        public void setNeedAutoPlay(boolean z) {
            this.needAutoPlay = z;
        }

        public void setNeedTranscode(Boolean bool) {
            this.needTranscode = bool;
        }

        public void setOverrideHeight(int i) {
            this.overrideHeight = i;
        }

        public void setOverrideWidth(int i) {
            this.overrideWidth = i;
        }

        public void setSize(long j) {
            this.size = j;
        }

        public void setThumbnailUrl(String str) {
            this.thumbnailUrl = str;
        }

        public void setTrackInfo(JsonObject jsonObject) {
            this.trackInfo = jsonObject;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public String getBrowserParams() {
            return this.browserParams;
        }

        public String getCoverImageHeight() {
            return this.coverImageHeight;
        }

        public String getCoverImageWidth() {
            return this.coverImageWidth;
        }

        public String getGoodsId() {
            return this.goodsId;
        }

        public int getHeight() {
            return this.height;
        }

        public int getJumpType() {
            return this.jumpType;
        }

        public String getMallId() {
            return this.mallId;
        }

        public int getOverrideHeight() {
            return this.overrideHeight;
        }

        public int getOverrideWidth() {
            return this.overrideWidth;
        }

        public long getSize() {
            return this.size;
        }

        public JsonObject getTrackInfo() {
            return this.trackInfo;
        }

        public int getWidth() {
            return this.width;
        }

        public boolean isNeedAutoPlay() {
            return this.needAutoPlay;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Review review = (Review) obj;
        if (this.review_type != review.review_type) {
            return false;
        }
        String str = this.review_id;
        String str2 = review.review_id;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    public List<ReviewPicInfo> getReviewPicInfos() {
        if (this.reviewPicInfos == null) {
            this.reviewPicInfos = new ArrayList(0);
        }
        return this.reviewPicInfos;
    }

    public String getReviewPicUrl() {
        ReviewPicInfo reviewPicInfo;
        List<ReviewPicInfo> list = this.reviewPicInfos;
        if (list == null || list.isEmpty() || (reviewPicInfo = (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.reviewPicInfos, 0)) == null) {
            return null;
        }
        return reviewPicInfo.getUrl();
    }

    public int hashCode() {
        int i;
        String str = this.review_id;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        return (i * 31) + this.review_type;
    }

    public String toString() {
        return "Review{review_id='" + this.review_id + "', review_type=" + this.review_type + ", review_time=" + this.review_time + ", content='" + this.content + "', desc_score=" + this.desc_score + ", logistics_score=" + this.logistics_score + ", service_score=" + this.service_score + ", reviewVideo=" + this.reviewVideo + '}';
    }

    public int getShowCount() {
        int i;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(getReviewPicInfos());
        ReviewVideo reviewVideo = this.reviewVideo;
        if (reviewVideo != null && !TextUtils.isEmpty(reviewVideo.getUrl())) {
            i = 1;
        } else {
            i = 0;
        }
        return u + i;
    }

    public void setComprehensiveDsr(int i) {
        this.comprehensiveDsr = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDesc_score(int i) {
        this.desc_score = i;
    }

    public void setLogistics_score(int i) {
        this.logistics_score = i;
    }

    public void setReviewPicInfos(List<ReviewPicInfo> list) {
        this.reviewPicInfos = list;
    }

    public void setReviewVideo(ReviewVideo reviewVideo) {
        this.reviewVideo = reviewVideo;
    }

    public void setReview_id(String str) {
        this.review_id = str;
    }

    public void setReview_time(long j) {
        this.review_time = j;
    }

    public void setReview_type(int i) {
        this.review_type = i;
    }

    public void setService_score(int i) {
        this.service_score = i;
    }

    public int getComprehensiveDsr() {
        return this.comprehensiveDsr;
    }

    public String getContent() {
        return this.content;
    }

    public int getDesc_score() {
        return this.desc_score;
    }

    public int getLogistics_score() {
        return this.logistics_score;
    }

    public ReviewVideo getReviewVideo() {
        return this.reviewVideo;
    }

    public String getReview_id() {
        return this.review_id;
    }

    public long getReview_time() {
        return this.review_time;
    }

    public int getReview_type() {
        return this.review_type;
    }

    public int getService_score() {
        return this.service_score;
    }
}
