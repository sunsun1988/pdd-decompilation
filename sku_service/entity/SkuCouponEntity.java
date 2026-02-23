package com.xunmeng.pinduoduo.sku_service.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuCouponEntity {
    public static com.android.efix.a efixTag;
    @SerializedName("batch_sn")
    private String batchSn;
    @SerializedName("coupon_take_info_list")
    private JsonElement couponTakeInfoList;
    @SerializedName("platform_batch_sn")
    private String platformBatchSn;
    @SerializedName("price_display")
    private a priceDisplay;
    @SerializedName("promotion_price")
    private long promotionPrice;
    @SerializedName("promotion_price_desc")
    private String promotionPriceDesc;
    @SerializedName("sku_id")
    private String skuId;
    @SerializedName("yellow_label_list")
    private List<h> yellowLabelList;

    public void setPriceDisplay(a aVar) {
        this.priceDisplay = aVar;
    }

    public void setYellowLabelList(List<h> list) {
        this.yellowLabelList = list;
    }

    public String getBatchSn() {
        return this.batchSn;
    }

    public JsonElement getCouponTakeInfoList() {
        return this.couponTakeInfoList;
    }

    public String getPlatformBatchSn() {
        return this.platformBatchSn;
    }

    public a getPriceDisplay() {
        return this.priceDisplay;
    }

    public long getPromotionPrice() {
        return this.promotionPrice;
    }

    public String getPromotionPriceDesc() {
        return this.promotionPriceDesc;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public List<h> getYellowLabelList() {
        return this.yellowLabelList;
    }
}
