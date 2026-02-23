package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class InsuranceResponse {
    @SerializedName("icon_url")
    private String iconUrl;
    @SerializedName("insurance_desc")
    private String insuranceDesc;
    @SerializedName("skip_url")
    private String skipUrl;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;

    public void setInsuranceDesc(String str) {
        this.insuranceDesc = str;
    }

    public void setSkipUrl(String str) {
        this.skipUrl = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getInsuranceDesc() {
        return this.insuranceDesc;
    }

    public String getSkipUrl() {
        return this.skipUrl;
    }

    public String getText() {
        return this.text;
    }
}
