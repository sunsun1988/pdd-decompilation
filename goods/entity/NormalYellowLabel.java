package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NormalYellowLabel {
    @SerializedName("end_time")
    private String endTime;
    @SerializedName("label")
    private String label;
    @SerializedName("label_type")
    private String labelType;
    @SerializedName("sku_unselect_label")
    private String skuUnselectLabel;
    @SerializedName("tag")
    private String tag;

    public String toString() {
        return "NormalYellowLabel{label='" + this.label + "', skuUnselectLabel='" + this.skuUnselectLabel + "', labelType='" + this.labelType + "', tag='" + this.tag + "', endTime='" + this.endTime + "'}";
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setLabelType(String str) {
        this.labelType = str;
    }

    public void setSkuUnselectLabel(String str) {
        this.skuUnselectLabel = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLabelType() {
        return this.labelType;
    }

    public String getSkuUnselectLabel() {
        return this.skuUnselectLabel;
    }

    public String getTag() {
        return this.tag;
    }
}
