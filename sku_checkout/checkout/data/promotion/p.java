package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.couponnew.UsePlatformPromotionRequest;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    @SerializedName("use_platform_promotion_request")

    /* renamed from: a  reason: collision with root package name */
    public UsePlatformPromotionRequest f21522a;
    @SerializedName("use_shop_promotion_requests")
    private List<r> c;

    public void b(List<r> list) {
        this.c = list;
    }
}
