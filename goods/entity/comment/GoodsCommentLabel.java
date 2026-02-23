package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsCommentLabel {
    @SerializedName("id")
    private String id;
    @SerializedName("merge_outer_text")
    private String mergeOuterText;
    @SerializedName("positive")
    private int positive;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName("view")
    private GoodsLabelsView view;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class GoodsLabelsView {
        @SerializedName("back_color")
        private String backColor;
        @SerializedName("border_color")
        private String borderColor;
        @SerializedName("click_back_color")
        private String clickBackColor;
        @SerializedName("click_text_color")
        private String clickTextColor;
        @SerializedName("iconfont")
        private int iconFont;
        @SerializedName("text_color")
        private String textColor;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            GoodsLabelsView goodsLabelsView = (GoodsLabelsView) obj;
            if (this.iconFont != goodsLabelsView.iconFont) {
                return false;
            }
            String str = this.backColor;
            if (str == null ? goodsLabelsView.backColor != null : !l.R(str, goodsLabelsView.backColor)) {
                return false;
            }
            String str2 = this.clickBackColor;
            if (str2 == null ? goodsLabelsView.clickBackColor != null : !l.R(str2, goodsLabelsView.clickBackColor)) {
                return false;
            }
            String str3 = this.textColor;
            if (str3 == null ? goodsLabelsView.textColor != null : !l.R(str3, goodsLabelsView.textColor)) {
                return false;
            }
            String str4 = this.clickTextColor;
            String str5 = goodsLabelsView.clickTextColor;
            if (str4 != null) {
                if (!l.R(str4, str5)) {
                    return true;
                }
            } else if (str5 != null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4 = 0;
            int i5 = (this.iconFont + 0) * 31;
            String str = this.backColor;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            int i6 = (i5 + i) * 31;
            String str2 = this.clickBackColor;
            if (str2 != null) {
                i2 = l.i(str2);
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 31;
            String str3 = this.textColor;
            if (str3 != null) {
                i3 = l.i(str3);
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 31;
            String str4 = this.clickTextColor;
            if (str4 != null) {
                i4 = l.i(str4);
            }
            return i8 + i4;
        }

        public String toString() {
            return "GoodsLabelsView{, iconFont=" + this.iconFont + ", backColor='" + this.backColor + "', clickBackColor='" + this.clickBackColor + "', textColor='" + this.textColor + "', clickTextColor='" + this.clickTextColor + "'}";
        }

        public String getBackColor() {
            return this.backColor;
        }

        public String getBorderColor() {
            return this.borderColor;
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

        public String getTextColor() {
            return this.textColor;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GoodsCommentLabel goodsCommentLabel = (GoodsCommentLabel) obj;
        if (this.positive != goodsCommentLabel.positive) {
            return false;
        }
        String str = this.id;
        if (str == null ? goodsCommentLabel.id != null : !l.R(str, goodsCommentLabel.id)) {
            return false;
        }
        String str2 = this.text;
        if (str2 == null ? goodsCommentLabel.text != null : !l.R(str2, goodsCommentLabel.text)) {
            return false;
        }
        GoodsLabelsView goodsLabelsView = this.view;
        GoodsLabelsView goodsLabelsView2 = goodsCommentLabel.view;
        if (goodsLabelsView != null) {
            return goodsLabelsView.equals(goodsLabelsView2);
        }
        return goodsLabelsView2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.id;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = ((i * 31) + this.positive) * 31;
        String str2 = this.text;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        GoodsLabelsView goodsLabelsView = this.view;
        if (goodsLabelsView != null) {
            i3 = goodsLabelsView.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        return "GoodsCommentLabel{id='" + this.id + "', positive=" + this.positive + ", text='" + this.text + "', view=" + this.view + '}';
    }

    public String getId() {
        return this.id;
    }

    public String getMergeOuterText() {
        return this.mergeOuterText;
    }

    public int getPositive() {
        return this.positive;
    }

    public String getText() {
        return this.text;
    }

    public GoodsLabelsView getView() {
        return this.view;
    }
}
