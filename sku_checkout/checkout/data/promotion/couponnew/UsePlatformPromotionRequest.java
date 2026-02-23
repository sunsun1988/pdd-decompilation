package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.couponnew;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UsePlatformPromotionRequest implements Serializable {
    @SerializedName("not_use")
    private boolean notUse;
    @SerializedName("promotion_identity_vo")
    private JsonElement promotionIdentityVo;

    public void setNotUse(boolean z) {
        this.notUse = z;
    }

    public void setPromotionIdentityVo(JsonElement jsonElement) {
        this.promotionIdentityVo = jsonElement;
    }

    public JsonElement getPromotionIdentityVo() {
        return this.promotionIdentityVo;
    }

    public boolean isNotUse() {
        return this.notUse;
    }
}
