package com.xunmeng.pinduoduo.goods.entity.comment;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsComment {
    @SerializedName("positive_review_text")
    private String PositiveReviewText;
    @SerializedName("avatar")
    private String avatar;
    @SerializedName(CommentInfo.CARD_COMMENT)
    private String comment;
    @SerializedName("common_tag")
    private boolean commonTag;
    @SerializedName("common_tag_url")
    private String commonTagUrl;
    private StringBuilder contentDescription;
    @SerializedName("is_my_review")
    private boolean isMyReview;
    @SerializedName("pxq_friend_tag")
    private boolean isPxqTag;
    @SerializedName("my_review_tag_url")
    private String myReviewTagUrl;
    @SerializedName("name")
    private String name;
    @SerializedName("order_num_text")
    private String orderNumText;
    @SerializedName("order_num_text_color")
    private String orderNumTextColor;
    @SerializedName("pxq_friend_tag_url")
    private String pxqTagUrl;
    @SerializedName("review_id")
    private String reviewId;
    @SerializedName("uin")
    private String uin;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GoodsComment goodsComment = (GoodsComment) obj;
        String str = this.uin;
        if (str == null ? goodsComment.uin != null : !l.R(str, goodsComment.uin)) {
            return false;
        }
        String str2 = this.comment;
        if (str2 == null ? goodsComment.comment != null : !l.R(str2, goodsComment.comment)) {
            return false;
        }
        String str3 = this.avatar;
        if (str3 == null ? goodsComment.avatar != null : !l.R(str3, goodsComment.avatar)) {
            return false;
        }
        String str4 = this.name;
        String str5 = goodsComment.name;
        if (str4 != null) {
            return l.R(str4, str5);
        }
        return str5 == null;
    }

    public CharSequence getContentDescription() {
        if (this.contentDescription == null) {
            this.contentDescription = new StringBuilder();
            if (!TextUtils.isEmpty(this.name)) {
                this.contentDescription.append(this.name);
            }
            if (!TextUtils.isEmpty(this.comment)) {
                this.contentDescription.append(this.comment);
            }
            if (!TextUtils.isEmpty(this.orderNumText)) {
                this.contentDescription.append(this.orderNumText);
            }
        }
        return this.contentDescription;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.uin;
        int i4 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.comment;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.avatar;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.name;
        if (str4 != null) {
            i4 = l.i(str4);
        }
        return i7 + i4;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getComment() {
        return this.comment;
    }

    public String getCommonTagUrl() {
        return this.commonTagUrl;
    }

    public String getMyReviewTagUrl() {
        return this.myReviewTagUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getOrderNumText() {
        return this.orderNumText;
    }

    public String getOrderNumTextColor() {
        return this.orderNumTextColor;
    }

    public String getPositiveReviewText() {
        return this.PositiveReviewText;
    }

    public String getPxqTagUrl() {
        return this.pxqTagUrl;
    }

    public String getReviewId() {
        return this.reviewId;
    }

    public String getUin() {
        return this.uin;
    }

    public boolean isCommonTag() {
        return this.commonTag;
    }

    public boolean isMyReview() {
        return this.isMyReview;
    }

    public boolean isPxqTag() {
        return this.isPxqTag;
    }
}
