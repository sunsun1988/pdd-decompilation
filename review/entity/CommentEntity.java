package com.xunmeng.pinduoduo.review.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.goods.entity.comment.ReviewSummary;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentEntity {
    private long append;
    @SerializedName("append_iconfont")
    private int appendIconfont;
    @SerializedName("append_num_text")
    private String appendNumText;
    private double average;
    private long default_num;
    @SerializedName(Consts.ERRPR_CODE)
    private int errorCode;
    private JsonObject exps;
    @SerializedName("illegal_number")
    private long illegalNumber;
    private List<LabelsEntity> labels;
    @SerializedName("merge_review_with_outer_review")
    private int mergeReviewWithOuterReview;
    private String number;
    @SerializedName("outer_review_num")
    private long outerReviewNum;
    private long picture;
    @SerializedName("picture_iconfont")
    private int pictureIconfont;
    @SerializedName("picture_num_text")
    private String pictureNumText;
    @SerializedName("recommend_list")
    private List<Comment> recommendList;
    @SerializedName("regular_customers")
    private long regularCustomers;
    @SerializedName("regular_customers_iconfont")
    private int regularCustomersIconfont;
    @SerializedName("regular_customers_num_text")
    private String regularCustomersNumText;
    @SerializedName("review_merge_outer_num_text")
    private String reviewMergeOuterNumText;
    @SerializedName("review_num_text")
    private String reviewNumText;
    @SerializedName("review_num_text_with_outer")
    private String reviewNumTextWithOuter;
    @SerializedName("review_summary")
    private ReviewSummary reviewSummary;
    private String score_num;
    private long server_time;
    @SerializedName("show_label_rows")
    private int showLabelRows;
    @SerializedName("special_labels")
    private List<LabelsEntity> specialLabels;
    private long video;
    @SerializedName("video_iconfont")
    private int videoIconfont;
    @SerializedName("video_num_text")
    private String videoNumText;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LabelsEntity {
        private String id;
        private int level;
        @SerializedName("merge_outer_text")
        private String mergeOuterText;
        private String name;
        private int num;
        @SerializedName("outer_positive_count")
        private int outerPositiveCount;
        private int positive;
        @SerializedName("positive_id")
        private String positiveId;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;
        @SerializedName("tips")
        private String tips;
        @SerializedName("view")
        private LabelsView view;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LabelsEntity labelsEntity = (LabelsEntity) obj;
            if (this.level != labelsEntity.level || this.num != labelsEntity.num || this.positive != labelsEntity.positive) {
                return false;
            }
            String str = this.id;
            if (str == null ? labelsEntity.id != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, labelsEntity.id)) {
                return false;
            }
            String str2 = this.name;
            if (str2 == null ? labelsEntity.name != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, labelsEntity.name)) {
                return false;
            }
            String str3 = this.text;
            if (str3 == null ? labelsEntity.text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, labelsEntity.text)) {
                return false;
            }
            LabelsView labelsView = this.view;
            LabelsView labelsView2 = labelsEntity.view;
            if (labelsView != null) {
                return labelsView.equals(labelsView2);
            }
            return labelsView2 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4 = ((this.level * 31) + this.num) * 31;
            String str = this.id;
            int i5 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i6 = (((i4 + i) * 31) + this.positive) * 31;
            String str2 = this.name;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 31;
            String str3 = this.text;
            if (str3 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 31;
            LabelsView labelsView = this.view;
            if (labelsView != null) {
                i5 = labelsView.hashCode();
            }
            return i8 + i5;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setNum(int i) {
            this.num = i;
        }

        public void setPositive(int i) {
            this.positive = i;
        }

        public String getId() {
            return this.id;
        }

        public int getLevel() {
            return this.level;
        }

        public String getMergeOuterText() {
            return this.mergeOuterText;
        }

        public String getName() {
            return this.name;
        }

        public int getNum() {
            return this.num;
        }

        public int getOuterPositiveCount() {
            return this.outerPositiveCount;
        }

        public int getPositive() {
            return this.positive;
        }

        public String getPositiveId() {
            return this.positiveId;
        }

        public String getText() {
            return this.text;
        }

        public String getTips() {
            return this.tips;
        }

        public LabelsView getView() {
            return this.view;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LabelsView {
        @SerializedName("back_color")
        private String backColor;
        @SerializedName("click_back_color")
        private String clickBackColor;
        @SerializedName("click_text_color")
        private String clickTextColor;
        @SerializedName("iconfont")
        private int iconFont;
        @SerializedName("select_back_color")
        private String selectBackColor;
        @SerializedName("select_text_color")
        private String selectTextColor;
        @SerializedName("text_color")
        private String textColor;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LabelsView labelsView = (LabelsView) obj;
            if (this.iconFont != labelsView.iconFont) {
                return false;
            }
            String str = this.backColor;
            if (str == null ? labelsView.backColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, labelsView.backColor)) {
                return false;
            }
            String str2 = this.clickBackColor;
            if (str2 == null ? labelsView.clickBackColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, labelsView.clickBackColor)) {
                return false;
            }
            String str3 = this.selectBackColor;
            if (str3 == null ? labelsView.selectBackColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, labelsView.selectBackColor)) {
                return false;
            }
            String str4 = this.textColor;
            if (str4 == null ? labelsView.textColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, labelsView.textColor)) {
                return false;
            }
            String str5 = this.clickTextColor;
            if (str5 == null ? labelsView.clickTextColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str5, labelsView.clickTextColor)) {
                return false;
            }
            String str6 = this.selectTextColor;
            String str7 = labelsView.selectTextColor;
            if (str6 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str6, str7);
            }
            return str7 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = this.iconFont * 31;
            String str = this.backColor;
            int i7 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i8 = (i6 + i) * 31;
            String str2 = this.clickBackColor;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 31;
            String str3 = this.selectBackColor;
            if (str3 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 31;
            String str4 = this.textColor;
            if (str4 != null) {
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 31;
            String str5 = this.clickTextColor;
            if (str5 != null) {
                i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 31;
            String str6 = this.selectTextColor;
            if (str6 != null) {
                i7 = com.xunmeng.pinduoduo.aop_defensor.l.i(str6);
            }
            return i12 + i7;
        }

        public String getBackColor() {
            return this.backColor;
        }

        public String getClickBackColor() {
            return this.clickBackColor;
        }

        public String getClickTextColor() {
            return this.clickTextColor;
        }

        public int getIconFont() {
            return this.iconFont;
        }

        public String getSelectBackColor() {
            return this.selectBackColor;
        }

        public String getSelectTextColor() {
            return this.selectTextColor;
        }

        public String getTextColor() {
            return this.textColor;
        }
    }

    public long getAppend() {
        return this.append;
    }

    public int getAppendIconfont() {
        return this.appendIconfont;
    }

    public String getAppendNumText() {
        return this.appendNumText;
    }

    public double getAverage() {
        return this.average;
    }

    public long getDefault_num() {
        return this.default_num;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public JsonObject getExps() {
        return this.exps;
    }

    public long getIllegalNumber() {
        return this.illegalNumber;
    }

    public List<LabelsEntity> getLabels() {
        return this.labels;
    }

    public int getMergeReviewWithOuterReview() {
        return this.mergeReviewWithOuterReview;
    }

    public String getNumber() {
        return this.number;
    }

    public long getOuterReviewNum() {
        return this.outerReviewNum;
    }

    public long getPicture() {
        return this.picture;
    }

    public int getPictureIconfont() {
        return this.pictureIconfont;
    }

    public String getPictureNumText() {
        return this.pictureNumText;
    }

    public List<Comment> getRecommendList() {
        return this.recommendList;
    }

    public long getRegularCustomers() {
        return this.regularCustomers;
    }

    public int getRegularCustomersIconfont() {
        return this.regularCustomersIconfont;
    }

    public String getRegularCustomersNumText() {
        return this.regularCustomersNumText;
    }

    public String getReviewMergeOuterNumText() {
        return this.reviewMergeOuterNumText;
    }

    public String getReviewNumText() {
        return this.reviewNumText;
    }

    public String getReviewNumTextWithOuter() {
        return this.reviewNumTextWithOuter;
    }

    public ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    public String getScore_num() {
        return this.score_num;
    }

    public long getServer_time() {
        return this.server_time;
    }

    public int getShowLabelRows() {
        return this.showLabelRows;
    }

    public List<LabelsEntity> getSpecialLabels() {
        return this.specialLabels;
    }

    public long getVideo() {
        return this.video;
    }

    public int getVideoIconfont() {
        return this.videoIconfont;
    }

    public String getVideoNumText() {
        return this.videoNumText;
    }
}
