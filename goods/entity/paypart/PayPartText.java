package com.xunmeng.pinduoduo.goods.entity.paypart;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PayPartText {
    @SerializedName("background_click_color")
    private String bgClickColor;
    @SerializedName("background_color")
    private String bgColor;
    @SerializedName("click_color")
    private String clickColor;
    @SerializedName("color")
    private String color;
    @SerializedName("prefix_txt")
    private String prefixTxt;
    @SerializedName("txt")
    private String txt;

    public String getBgClickColor() {
        return this.bgClickColor;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getClickColor() {
        return this.clickColor;
    }

    public String getColor() {
        return this.color;
    }

    public String getPrefixTxt() {
        return this.prefixTxt;
    }

    public String getTxt() {
        return this.txt;
    }
}
