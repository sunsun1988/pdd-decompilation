package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsTransmission {
    @SerializedName("promotion_extend_info")
    private JsonElement promotionExtendInfo;
    @SerializedName("sku_direct_order_extend_info")
    private JsonElement skuDirectOrderExtendInfo;

    public void setPromotionExtendInfo(JsonElement jsonElement) {
        this.promotionExtendInfo = jsonElement;
    }

    public JsonElement getPromotionExtendInfo() {
        return this.promotionExtendInfo;
    }

    public JsonElement getSkuDirectOrderExtendInfo() {
        return this.skuDirectOrderExtendInfo;
    }
}
