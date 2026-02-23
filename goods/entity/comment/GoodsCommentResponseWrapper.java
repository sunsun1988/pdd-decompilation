package com.xunmeng.pinduoduo.goods.entity.comment;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.goods.entity.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsCommentResponseWrapper {
    public static com.android.efix.a efixTag;
    @SerializedName("review_picture_preview")
    private int abForwardPic;
    @SerializedName("review_data")
    private GoodsCommentResponse mCommentResponse;
    @SerializedName("mall_review_entrance_info")
    private MallReviewEntranceInfo mallReviewEntranceInfo;
    @SerializedName("review_sell_point")
    private List<l> reviewSellPoint;

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, efixTag, false, 7420);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GoodsCommentResponse goodsCommentResponse = this.mCommentResponse;
        GoodsCommentResponse goodsCommentResponse2 = ((GoodsCommentResponseWrapper) obj).mCommentResponse;
        if (goodsCommentResponse != null) {
            return goodsCommentResponse.equals(goodsCommentResponse2);
        }
        return goodsCommentResponse2 == null;
    }

    public int hashCode() {
        e c = d.c(new Object[0], this, efixTag, false, 7434);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        GoodsCommentResponse goodsCommentResponse = this.mCommentResponse;
        if (goodsCommentResponse != null) {
            return goodsCommentResponse.hashCode();
        }
        return 0;
    }

    public int getAbForwardPic() {
        return this.abForwardPic;
    }

    public GoodsCommentResponse getCommentResponse() {
        return this.mCommentResponse;
    }

    public MallReviewEntranceInfo getMallReviewEntranceInfo() {
        return this.mallReviewEntranceInfo;
    }

    public List<l> getReviewSellPoint() {
        return this.reviewSellPoint;
    }
}
