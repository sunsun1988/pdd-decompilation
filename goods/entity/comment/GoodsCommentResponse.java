package com.xunmeng.pinduoduo.goods.entity.comment;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.goods.entity.k;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsCommentResponse {
    public static com.android.efix.a efixTag;
    private StringBuilder contentDescription;
    @SerializedName("enable_review_new_style")
    private boolean enableReviewNewStyle;
    @SerializedName("exps")
    private JsonObject exps;
    @SerializedName("good_picture_list")
    private List<k> goodPictureList;
    @SerializedName("good_picture_num_text")
    private String goodPictureNumText;
    @SerializedName(RulerTag.GOODS_AUTHENTIC_INFO)
    private GoodsAuthenticInfo goodsAuthenticInfo;
    @SerializedName("good_picture_review")
    private GoodsPictureReview goodsPictureReview;
    @SerializedName("perfect_pic_list_new")
    private a goodsPictureReviewNew;
    @SerializedName("labels")
    private List<GoodsCommentLabel> labels;
    @SerializedName("mall_review_entrance_info")
    private MallReviewEntranceInfo mallReviewEntranceInfo;
    @SerializedName("merchant_qa_list")
    private List<MerchantQa> merchantQaList;
    @SerializedName("merchant_qa_list_url")
    private String merchantQaListUrl;
    @SerializedName("merchant_qa_num_text")
    private String merchantQaNumText;
    @SerializedName("merchant_qa_title_text")
    private String merchantQaTitleText;
    @SerializedName("merge_review_with_outer_review")
    private int mergeReviewWithOuterReview;
    @SerializedName("outer_positive_review_list")
    private List<GoodsOuterComment> outerCommentList;
    @SerializedName("outer_positive_review_labels")
    private List<OuterLabel> outerLabels;
    @SerializedName("review_merge_outer_num_text")
    private String outerPositiveReviewMergeNumText;
    @SerializedName("outer_positive_review_num_text")
    private String outerPositiveReviewNumText;
    @SerializedName("pgc_info_list")
    private List<PgcInfo> pgcInfoList;
    @SerializedName("review_info_list")
    private List<GoodsComment> reviewInfoList;
    @SerializedName("review_num")
    private int reviewNum;
    @SerializedName("review_num_str")
    private String reviewNumStr;
    @SerializedName("review_num_text")
    private String reviewNumText;
    @SerializedName("review_summary")
    private ReviewSummary reviewSummary;

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, efixTag, false, 7474);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GoodsCommentResponse goodsCommentResponse = (GoodsCommentResponse) obj;
        List<GoodsComment> list = this.reviewInfoList;
        if (list == null ? goodsCommentResponse.reviewInfoList != null : !list.equals(goodsCommentResponse.reviewInfoList)) {
            return false;
        }
        List<MerchantQa> list2 = this.merchantQaList;
        if (list2 == null ? goodsCommentResponse.merchantQaList != null : !list2.equals(goodsCommentResponse.merchantQaList)) {
            return false;
        }
        List<GoodsCommentLabel> list3 = this.labels;
        if (list3 == null ? goodsCommentResponse.labels != null : !list3.equals(goodsCommentResponse.labels)) {
            return false;
        }
        String str = this.reviewNumText;
        if (str == null ? goodsCommentResponse.reviewNumText != null : !l.R(str, goodsCommentResponse.reviewNumText)) {
            return false;
        }
        String str2 = this.merchantQaNumText;
        if (str2 == null ? goodsCommentResponse.merchantQaNumText != null : !l.R(str2, goodsCommentResponse.merchantQaNumText)) {
            return false;
        }
        String str3 = this.merchantQaListUrl;
        if (str3 == null ? goodsCommentResponse.merchantQaListUrl != null : !l.R(str3, goodsCommentResponse.merchantQaListUrl)) {
            return false;
        }
        String str4 = this.outerPositiveReviewNumText;
        if (str4 == null ? goodsCommentResponse.outerPositiveReviewNumText != null : !l.R(str4, goodsCommentResponse.outerPositiveReviewNumText)) {
            return false;
        }
        List<OuterLabel> list4 = this.outerLabels;
        if (list4 == null ? goodsCommentResponse.outerLabels != null : !list4.equals(goodsCommentResponse.outerLabels)) {
            return false;
        }
        List<PgcInfo> list5 = this.pgcInfoList;
        if (list5 == null ? goodsCommentResponse.pgcInfoList != null : !list5.equals(goodsCommentResponse.pgcInfoList)) {
            return false;
        }
        JsonObject jsonObject = this.exps;
        JsonObject jsonObject2 = goodsCommentResponse.exps;
        if (jsonObject != null) {
            return jsonObject.equals(jsonObject2);
        }
        return jsonObject2 == null;
    }

    public StringBuilder getContentDescription() {
        String str;
        String text;
        e c = d.c(new Object[0], this, efixTag, false, 7501);
        if (c.f1422a) {
            return (StringBuilder) c.b;
        }
        if (this.contentDescription == null) {
            this.contentDescription = new StringBuilder();
            boolean z = this.mergeReviewWithOuterReview == 1;
            if (z) {
                str = this.outerPositiveReviewMergeNumText;
            } else {
                str = this.reviewNumText;
            }
            if (!TextUtils.isEmpty(str)) {
                this.contentDescription.append(str);
            }
            this.contentDescription.append(ImString.getString((int) R.string.app_goods_bridge_view_all_desc));
            List<GoodsCommentLabel> list = this.labels;
            if (list != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    GoodsCommentLabel goodsCommentLabel = (GoodsCommentLabel) V.next();
                    if (z) {
                        text = goodsCommentLabel.getMergeOuterText();
                    } else {
                        text = goodsCommentLabel.getText();
                    }
                    if (!TextUtils.isEmpty(text)) {
                        this.contentDescription.append(text);
                    }
                }
            }
            List<GoodsComment> list2 = this.reviewInfoList;
            if (list2 != null) {
                Iterator V2 = l.V(list2);
                while (V2.hasNext()) {
                    this.contentDescription.append(((GoodsComment) V2.next()).getContentDescription());
                }
            }
        }
        return this.contentDescription;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        e c = d.c(new Object[0], this, efixTag, false, 7488);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List<GoodsComment> list = this.reviewInfoList;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        int i10 = i * 31;
        List<MerchantQa> list2 = this.merchantQaList;
        if (list2 != null) {
            i2 = list2.hashCode();
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        List<GoodsCommentLabel> list3 = this.labels;
        if (list3 != null) {
            i3 = list3.hashCode();
        } else {
            i3 = 0;
        }
        int i12 = (i11 + i3) * 31;
        String str = this.reviewNumText;
        if (str != null) {
            i4 = l.i(str);
        } else {
            i4 = 0;
        }
        int i13 = (i12 + i4) * 31;
        String str2 = this.merchantQaNumText;
        if (str2 != null) {
            i5 = l.i(str2);
        } else {
            i5 = 0;
        }
        int i14 = (i13 + i5) * 31;
        String str3 = this.merchantQaListUrl;
        if (str3 != null) {
            i6 = l.i(str3);
        } else {
            i6 = 0;
        }
        int i15 = (i14 + i6) * 31;
        String str4 = this.outerPositiveReviewNumText;
        if (str4 != null) {
            i7 = l.i(str4);
        } else {
            i7 = 0;
        }
        int i16 = (i15 + i7) * 31;
        List<OuterLabel> list4 = this.outerLabels;
        if (list4 != null) {
            i8 = list4.hashCode();
        } else {
            i8 = 0;
        }
        int i17 = (i16 + i8) * 31;
        List<PgcInfo> list5 = this.pgcInfoList;
        if (list5 != null) {
            i9 = list5.hashCode();
        } else {
            i9 = 0;
        }
        int i18 = (i17 + i9) * 31;
        JsonObject jsonObject = this.exps;
        return i18 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        e c = d.c(new Object[0], this, efixTag, false, 7496);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "GoodsCommentResponse{reviewInfoList=" + this.reviewInfoList + ", merchantQaList=" + this.merchantQaList + ", labels=" + this.labels + ", reviewNumText='" + this.reviewNumText + "', merchantQaNumText='" + this.merchantQaNumText + "', merchantQaListUrl='" + this.merchantQaListUrl + "', outerPositiveReviewNumText='" + this.outerPositiveReviewNumText + "', outerLabels=" + this.outerLabels + ", pgcInfoList=" + this.pgcInfoList + ", exps=" + this.exps + '}';
    }

    public JsonObject getExps() {
        return this.exps;
    }

    public List<k> getGoodPictureList() {
        return this.goodPictureList;
    }

    public String getGoodPictureNumText() {
        return this.goodPictureNumText;
    }

    public GoodsAuthenticInfo getGoodsAuthenticInfo() {
        return this.goodsAuthenticInfo;
    }

    public GoodsPictureReview getGoodsPictureReview() {
        return this.goodsPictureReview;
    }

    public a getGoodsPictureReviewNew() {
        return this.goodsPictureReviewNew;
    }

    public List<GoodsCommentLabel> getLabels() {
        return this.labels;
    }

    public MallReviewEntranceInfo getMallReviewEntranceInfo() {
        return this.mallReviewEntranceInfo;
    }

    public List<MerchantQa> getMerchantQaList() {
        return this.merchantQaList;
    }

    public String getMerchantQaListUrl() {
        return this.merchantQaListUrl;
    }

    public String getMerchantQaNumText() {
        return this.merchantQaNumText;
    }

    public String getMerchantQaTitleText() {
        return this.merchantQaTitleText;
    }

    public int getMergeReviewWithOuterReview() {
        return this.mergeReviewWithOuterReview;
    }

    public List<GoodsOuterComment> getOuterCommentList() {
        return this.outerCommentList;
    }

    public List<OuterLabel> getOuterLabels() {
        return this.outerLabels;
    }

    public String getOuterPositiveReviewMergeNumText() {
        return this.outerPositiveReviewMergeNumText;
    }

    public String getOuterPositiveReviewNumText() {
        return this.outerPositiveReviewNumText;
    }

    public List<PgcInfo> getPgcInfoList() {
        return this.pgcInfoList;
    }

    public List<GoodsComment> getReviewInfoList() {
        return this.reviewInfoList;
    }

    public int getReviewNum() {
        return this.reviewNum;
    }

    public String getReviewNumStr() {
        return this.reviewNumStr;
    }

    public String getReviewNumText() {
        return this.reviewNumText;
    }

    public ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    public boolean isEnableReviewNewStyle() {
        return this.enableReviewNewStyle;
    }
}
