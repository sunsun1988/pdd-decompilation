package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    @SerializedName("mall_id")

    /* renamed from: a  reason: collision with root package name */
    public String f21527a;
    @SerializedName("not_use")
    public boolean b;
    @SerializedName("promotion_identity_vos")
    private List<JsonElement> d;

    public void c(List<JsonElement> list) {
        this.d = list;
    }
}
