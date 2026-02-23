package com.xunmeng.pinduoduo.sku_service.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PayButtonContent implements i {
    public static com.android.efix.a efixTag;
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("carousel_images")
    private List<String> carouselImages;
    @SerializedName("display_type")
    private int displayType;
    @SerializedName("font_color")
    private String fontColor;
    @SerializedName("font_size")
    private int fontSize;
    @SerializedName("height")
    private int height;
    private List<Integer> margins;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;
    int verticalOffset = 0;
    @SerializedName("width")
    private int width;

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 23237);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PayButtonContent payButtonContent = (PayButtonContent) obj;
        if (this.fontSize != payButtonContent.fontSize || this.displayType != payButtonContent.displayType || this.width != payButtonContent.width || this.height != payButtonContent.height) {
            return false;
        }
        String str = this.text;
        if (str == null ? payButtonContent.text != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, payButtonContent.text)) {
            return false;
        }
        String str2 = this.fontColor;
        if (str2 == null ? payButtonContent.fontColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, payButtonContent.fontColor)) {
            return false;
        }
        String str3 = this.bgColor;
        if (str3 == null ? payButtonContent.bgColor != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, payButtonContent.bgColor)) {
            return false;
        }
        String str4 = this.url;
        String str5 = payButtonContent.url;
        if (str4 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str4, str5);
        }
        return str5 == null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public Boolean getBold() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23241);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        return j.g(this);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public int getIconHeight() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23234);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return getHeight();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public String getIconString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23232);
        if (c.f1422a) {
            return (String) c.b;
        }
        return getUrl();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public int getIconWidth() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23236);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return getWidth();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public Boolean getImgRound() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23242);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        return j.h(this);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public String getRichBgColor() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23228);
        if (c.f1422a) {
            return (String) c.b;
        }
        return getBgColor();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public String getRichColor() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23224);
        if (c.f1422a) {
            return (String) c.b;
        }
        return getFontColor();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public String getRichStyle() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23240);
        if (c.f1422a) {
            return (String) c.b;
        }
        return j.b(this);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public String getRichTxt() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23225);
        if (c.f1422a) {
            return (String) c.b;
        }
        return getText();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public int getRichTxtSize() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23227);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return getFontSize();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public int getRichType() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23223);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return getDisplayType();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public int getRichVerticalOffset() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23239);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return getVerticalOffset();
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 23238);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String str = this.text;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.fontColor;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.bgColor;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i6 = (((((i5 + i3) * 31) + this.fontSize) * 31) + this.displayType) * 31;
        String str4 = this.url;
        return ((((i6 + (str4 != null ? com.xunmeng.pinduoduo.aop_defensor.l.i(str4) : 0)) * 31) + this.width) * 31) + this.height;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setMargins(List<Integer> list) {
        this.margins = list;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVerticalOffset(int i) {
        this.verticalOffset = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public List<String> getCarouselImages() {
        return this.carouselImages;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public int getHeight() {
        return this.height;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.entity.i
    public List<Integer> getMargins() {
        return this.margins;
    }

    public String getText() {
        return this.text;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVerticalOffset() {
        return this.verticalOffset;
    }

    public int getWidth() {
        return this.width;
    }
}
