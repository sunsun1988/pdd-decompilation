package com.xunmeng.pinduoduo.app_pay.core.signed;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SignedPayResult implements Serializable {
    @SerializedName("channel")
    private String channel;
    @SerializedName("error_info")
    private JsonElement errorInfo;
    @SerializedName("order_sn")
    private String orderSn;
    @SerializedName("status")
    private int status;
    @SerializedName("wait_time")
    private long waitTime;

    public String toString() {
        return JSONFormatUtils.toJson(this);
    }

    public String getChannel() {
        return this.channel;
    }

    public JsonElement getErrorInfo() {
        return this.errorInfo;
    }

    public String getOrderSn() {
        return this.orderSn;
    }

    public int getStatus() {
        return this.status;
    }

    public long getWaitTime() {
        return this.waitTime;
    }
}
