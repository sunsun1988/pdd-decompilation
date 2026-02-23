package com.xunmeng.pinduoduo.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Group implements Serializable {
    private static final long serialVersionUID = -8763578099107327250L;
    @SerializedName("customer_price")
    private long customerPrice;
    public long customer_num;
    public long price;

    public void setCustomerPrice(long j) {
        this.customerPrice = j;
    }

    public long getCustomerPrice() {
        return this.customerPrice;
    }
}
