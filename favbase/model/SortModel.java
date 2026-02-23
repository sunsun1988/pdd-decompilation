package com.xunmeng.pinduoduo.favbase.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SortModel {
    @SerializedName("goods_fav_time")
    public long favTime;
    @SerializedName("goods_id")
    public String goodsId;
    @SerializedName("mall_id")
    public String mallId;
    @SerializedName("sku_id")
    public String skuId;
    @SerializedName("sku_price")
    public long skuPrice;

    public SortModel(f fVar, SkuInfo skuInfo) {
        this.goodsId = fVar.b;
        this.mallId = fVar.ah();
        this.skuId = skuInfo.getSkuId();
        this.skuPrice = skuInfo.skuPrice;
        this.favTime = fVar.G;
    }
}
