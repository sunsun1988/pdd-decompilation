package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PlatformPromotionVo implements Serializable {
    @SerializedName("discount")
    private int discount;
    @SerializedName("extra_display_map")
    private d extraDisplayMap;
    @SerializedName("not_use")
    private boolean notUse;
    @SerializedName("promotion_identity_vo")
    private JsonElement promotionIdentityVo;
    @SerializedName("promotion_status")
    private int promotionStatus;
    @SerializedName("promotion_unique_no")
    private String promotionUniqueNo;

    public c getExtensionInPromotionIdentity() {
        JsonObject asJsonObject;
        JsonElement jsonElement = this.promotionIdentityVo;
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        JsonElement jsonElement2 = this.promotionIdentityVo;
        if (!(jsonElement2 instanceof JsonObject) || (asJsonObject = ((JsonObject) jsonElement2).getAsJsonObject("extension")) == null || asJsonObject.isJsonNull()) {
            return null;
        }
        return (c) JSONFormatUtils.fromJson(asJsonObject, c.class);
    }

    public void setNotUse(boolean z) {
        this.notUse = z;
    }

    public void setPromotionIdentityVo(JsonElement jsonElement) {
        this.promotionIdentityVo = jsonElement;
    }

    public void setPromotionStatus(int i) {
        this.promotionStatus = i;
    }

    public int getDiscount() {
        return this.discount;
    }

    public d getExtraDisplayMap() {
        return this.extraDisplayMap;
    }

    public boolean getNotUse() {
        return this.notUse;
    }

    public JsonElement getPromotionIdentityVo() {
        return this.promotionIdentityVo;
    }

    public int getPromotionStatus() {
        return this.promotionStatus;
    }

    public String getPromotionUniqueNo() {
        return this.promotionUniqueNo;
    }
}
