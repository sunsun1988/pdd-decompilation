package com.xunmeng.pinduoduo.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class StyleTextEntity {
    @SerializedName("color")
    private String color;
    @SerializedName("font")
    private float font = -1.0f;
    private int height;
    private String img;
    private List<Integer> margin;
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

    public void setFont(float f) {
        this.font = f;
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

    public float getFont() {
        return this.font;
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
