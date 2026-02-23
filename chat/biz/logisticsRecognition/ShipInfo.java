package com.xunmeng.pinduoduo.chat.biz.logisticsRecognition;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ShipInfo {
    private String regex;
    @SerializedName("shipping_id")
    private String shippingId;
    @SerializedName("shipping_name")
    private String shippingName;
    @SerializedName("verification_type")
    private int verificationType;

    public String getRegex() {
        return this.regex;
    }

    public String getShippingId() {
        return this.shippingId;
    }

    public String getShippingName() {
        return this.shippingName;
    }

    public int getVerificationType() {
        return this.verificationType;
    }
}
