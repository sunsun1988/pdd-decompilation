package com.xunmeng.pinduoduo.checkout_core.data.address;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.i;
import com.xunmeng.pinduoduo.sku_service.entity.j;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RichTextLabelVo {
    @SerializedName("label_lines")

    /* renamed from: a  reason: collision with root package name */
    public List<a> f13169a;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Label implements i {
        @SerializedName("bold")
        public int bold;
        @SerializedName("font_color")
        public String fontColor;
        @SerializedName("font_size")
        public int fontSize;
        @SerializedName("height")
        public int height;
        @SerializedName("label_type")
        public int labelType;
        @SerializedName("label_url")
        public String labelUrl;
        @SerializedName("line_height")
        public int lineHeight;
        @SerializedName("title")
        public String title;
        @SerializedName("width")
        public int width;

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getBold() {
            boolean z = true;
            if (this.bold != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichType() {
            if (this.labelType == 2) {
                return 1;
            }
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getImgRound() {
            return j.h(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public List getMargins() {
            return j.i(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichBgColor() {
            return j.c(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichStyle() {
            return j.b(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichVerticalOffset() {
            return j.j(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconHeight() {
            return this.height;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getIconString() {
            return this.labelUrl;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconWidth() {
            return this.width;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichColor() {
            return this.fontColor;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichTxt() {
            return this.title;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichTxtSize() {
            return this.fontSize;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("label_id")

        /* renamed from: a  reason: collision with root package name */
        public int f13170a;
        @SerializedName("labels")
        public List<Label> b;
    }
}
