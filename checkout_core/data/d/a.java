package com.xunmeng.pinduoduo.checkout_core.data.d;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("order_info")

    /* renamed from: a  reason: collision with root package name */
    public OrderResponse f13181a;
    @SerializedName("prepay_info")
    public JsonElement b;
    @SerializedName("prepay_error_info")
    public JsonElement c;
    @SerializedName("prepay_execute_status")
    public int d;
}
