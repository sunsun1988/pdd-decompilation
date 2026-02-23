package com.xunmeng.pinduoduo.sku_checkout.checkout.data.f;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public String f21486a;
    @SerializedName("label")
    public String b;
    @SerializedName("auto_complete_type")
    public String c;
    @SerializedName("placeholder")
    public String d;
    @SerializedName("value")
    public String e;
    @SerializedName("order_key")
    public String f;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    public String g;
    @SerializedName("validate_failed_text")
    public String h;
    @SerializedName("validate_rules")
    private List<String> j;

    public String toString() {
        return "VirtualReceiveMethodVO{type='" + this.f21486a + "', label='" + this.b + "', autoCompleteType='" + this.c + "', placeholder='" + this.d + "', value='" + this.e + "', orderKey='" + this.f + "', icon='" + this.g + "', validateRules=" + this.j + ", validateFailedText='" + this.h + "'}";
    }

    public List<String> i() {
        return this.j;
    }
}
