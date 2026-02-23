package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NormalPrice {
    @SerializedName("yellow_label")
    private NormalYellowLabel yellowLabel;

    public String toString() {
        return "NormalPrice{yellowLabel=" + this.yellowLabel + '}';
    }

    public void setYellowLabel(NormalYellowLabel normalYellowLabel) {
        this.yellowLabel = normalYellowLabel;
    }

    public NormalYellowLabel getYellowLabel() {
        return this.yellowLabel;
    }
}
