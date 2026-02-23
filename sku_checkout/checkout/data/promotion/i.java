package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.couponnew.UsePlatformPromotionRequest;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    @SerializedName("use_platform_promotion_request")

    /* renamed from: a  reason: collision with root package name */
    public UsePlatformPromotionRequest f21514a;
    @SerializedName("promotion_purchase_type")
    public int b;
    @SerializedName("lite_contract_code")
    public String c;
    @SerializedName("pay_promotion")
    public JsonElement d;
    @SerializedName("use_shop_promotion_requests")
    private List<r> f;

    public List<r> e() {
        return this.f;
    }
}
