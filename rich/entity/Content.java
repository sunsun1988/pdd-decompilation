package com.xunmeng.pinduoduo.rich.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Content {
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("border_color")
    private String borderColor;
    @SerializedName("border_corner_radius")
    private int borderCornerRadius;
    @SerializedName("border_width")
    private float borderWidth;
    private List<MiddleModuleItem> elements;
    @SerializedName("line_space")
    private int lineSpace;
    @SerializedName("max_line")
    private int maxLine;
    @SerializedName("bottom_padding")
    private float paddingBottom;
    @SerializedName("left_padding")
    private float paddingLeft;
    @SerializedName("right_padding")
    private float paddingRight;
    @SerializedName("top_padding")
    private float paddingTop;
    @SerializedName("text_size")
    private int textSize;

    public List<MiddleModuleItem> getElements() {
        if (this.elements == null) {
            this.elements = new ArrayList(0);
        }
        return this.elements;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBorderColor(String str) {
        this.borderColor = str;
    }

    public void setBorderCornerRadius(int i) {
        this.borderCornerRadius = i;
    }

    public void setBorderWidth(float f) {
        this.borderWidth = f;
    }

    public void setElements(List<MiddleModuleItem> list) {
        this.elements = list;
    }

    public void setLineSpace(int i) {
        this.lineSpace = i;
    }

    public void setMaxLine(int i) {
        this.maxLine = i;
    }

    public void setPaddingBottom(float f) {
        this.paddingBottom = f;
    }

    public void setPaddingLeft(float f) {
        this.paddingLeft = f;
    }

    public void setPaddingRight(float f) {
        this.paddingRight = f;
    }

    public void setPaddingTop(float f) {
        this.paddingTop = f;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public int getBorderCornerRadius() {
        return this.borderCornerRadius;
    }

    public float getBorderWidth() {
        return this.borderWidth;
    }

    public int getLineSpace() {
        return this.lineSpace;
    }

    public int getMaxLine() {
        return this.maxLine;
    }

    public float getPaddingBottom() {
        return this.paddingBottom;
    }

    public float getPaddingLeft() {
        return this.paddingLeft;
    }

    public float getPaddingRight() {
        return this.paddingRight;
    }

    public float getPaddingTop() {
        return this.paddingTop;
    }

    public int getTextSize() {
        return this.textSize;
    }
}
