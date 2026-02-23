package com.xunmeng.pinduoduo.meepo.core.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StyleTextEntity {
    @SerializedName("color")
    private String color;
    private int cornerRadius;
    @SerializedName("font")
    private float font = -1.0f;
    @SerializedName("font_family")
    private String fontFamily;
    private int height;
    private String img;
    private List<Integer> margin;
    private String overlayColor;
    @SerializedName("point_type")
    private String pointType;
    @SerializedName("text_style")
    private String textStyle;
    @SerializedName("txt")
    private String txt;
    private int width;

    public void setColor(String str) {
        this.color = str;
    }

    public void setCornerRadius(int i) {
        this.cornerRadius = i;
    }

    public void setFont(float f) {
        this.font = f;
    }

    public void setFontFamily(String str) {
        this.fontFamily = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImg(String str) {
        this.img = str;
    }

    public void setMargin(List<Integer> list) {
        this.margin = list;
    }

    public void setOverlayColor(String str) {
        this.overlayColor = str;
    }

    public void setPointType(String str) {
        this.pointType = str;
    }

    public void setTextStyle(String str) {
        this.textStyle = str;
    }

    public void setTxt(String str) {
        this.txt = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String getColor() {
        return this.color;
    }

    public int getCornerRadius() {
        return this.cornerRadius;
    }

    public float getFont() {
        return this.font;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImg() {
        return this.img;
    }

    public List<Integer> getMargin() {
        return this.margin;
    }

    public String getOverlayColor() {
        return this.overlayColor;
    }

    public String getPointType() {
        return this.pointType;
    }

    public String getTextStyle() {
        return this.textStyle;
    }

    public String getTxt() {
        return this.txt;
    }

    public int getWidth() {
        return this.width;
    }
}
