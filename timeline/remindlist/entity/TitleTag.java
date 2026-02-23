package com.xunmeng.pinduoduo.timeline.remindlist.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.rich.entity.MiddleModuleItem;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TitleTag extends MiddleModuleItem {
    @SerializedName("border_color")
    private String borderColor;
    @SerializedName("border_corner_radius")
    private int borderCornerRadius;
    @SerializedName("border_width")
    private float borderWidth;

    public void setBorderColor(String str) {
        this.borderColor = str;
    }

    public void setBorderCornerRadius(int i) {
        this.borderCornerRadius = i;
    }

    public void setBorderWidth(float f) {
        this.borderWidth = f;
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
}
