package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommonCardGoods {
    @SerializedName("extra")
    private String extra;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("goods_name")
    private String goodsName;
    @SerializedName("goods_thumb_url")
    private String goodsThumbUrl;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("order_sequence_no")
    private String orderSn;
    @SerializedName("tag")
    private String tag;
    @SerializedName("total_amount")
    private long totalAmount;

    public String getExtra() {
        return this.extra;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public String getGoodsThumbUrl() {
        return this.goodsThumbUrl;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getOrderSn() {
        return this.orderSn;
    }

    public String getTag() {
        return this.tag;
    }

    public long getTotalAmount() {
        return this.totalAmount;
    }
}
