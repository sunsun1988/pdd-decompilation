package com.xunmeng.pinduoduo.sku_service.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuIcon {
    @SerializedName("bg_click_color")
    private String bgClickColor;
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("border_click_color")
    private String borderClickColor;
    @SerializedName("border_color")
    private String borderColor;
    @SerializedName("click_notice")
    private String clickNotice;
    @SerializedName("click_url")
    private String clickUrl;
    @SerializedName("height")
    private int height;
    @SerializedName("picture_url")
    private String pictureUrl;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName("text_click_color")
    private String textClickColor;
    @SerializedName("text_color")
    private String textColor;
    @SerializedName("text_suffix")
    private String textSuffix;
    @SerializedName("width")
    private int width;

    public void setClickNotice(String str) {
        this.clickNotice = str;
    }

    public void setClickUrl(String str) {
        this.clickUrl = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setPictureUrl(String str) {
        this.pictureUrl = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String getBgClickColor() {
        return this.bgClickColor;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getBorderClickColor() {
        return this.borderClickColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public String getClickNotice() {
        return this.clickNotice;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public int getHeight() {
        return this.height;
    }

    public String getPictureUrl() {
        return this.pictureUrl;
    }

    public String getText() {
        return this.text;
    }

    public String getTextClickColor() {
        return this.textClickColor;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public String getTextSuffix() {
        return this.textSuffix;
    }

    public int getWidth() {
        return this.width;
    }
}
