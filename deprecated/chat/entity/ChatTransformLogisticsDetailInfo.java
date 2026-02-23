package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatTransformLogisticsDetailInfo {
    @SerializedName("arrival_date")
    private String arrivalDate;
    @SerializedName("delivery_address")
    private String deliveryAddress;
    @SerializedName("goods_id")
    private long goodsId;
    @SerializedName("goods_name")
    private String goodsName;
    @SerializedName("thumb_url")
    private String goodsThumbUrl;
    @SerializedName("order_sn")
    private String orderSn;
    @SerializedName("shipping_id")
    private long shippingId;
    @SerializedName("shipping_name")
    private String shippingName;
    @SerializedName("shipping_phone")
    private String shippingPhone;
    @SerializedName("shipping_status")
    private String shippingStatus;
    @SerializedName("shipping_time")
    private long shippingTime;
    private String spec;
    @SerializedName("lastest_track_info")
    private String trackInfo;
    @SerializedName("lastest_track_time")
    private String trackTime;
    @SerializedName("tracking_number")
    private String trackingNum;

    public void setArrivalDate(String str) {
        this.arrivalDate = str;
    }

    public void setDeliveryAddress(String str) {
        this.deliveryAddress = str;
    }

    public void setGoodsId(long j) {
        this.goodsId = j;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public void setGoodsThumbUrl(String str) {
        this.goodsThumbUrl = str;
    }

    public void setOrderSn(String str) {
        this.orderSn = str;
    }

    public void setShippingId(long j) {
        this.shippingId = j;
    }

    public void setShippingName(String str) {
        this.shippingName = str;
    }

    public void setShippingPhone(String str) {
        this.shippingPhone = str;
    }

    public void setShippingStatus(String str) {
        this.shippingStatus = str;
    }

    public void setShippingTime(long j) {
        this.shippingTime = j;
    }

    public void setSpec(String str) {
        this.spec = str;
    }

    public void setTrackInfo(String str) {
        this.trackInfo = str;
    }

    public void setTrackTime(String str) {
        this.trackTime = str;
    }

    public void setTrackingNum(String str) {
        this.trackingNum = str;
    }

    public String getArrivalDate() {
        return this.arrivalDate;
    }

    public String getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public long getGoodsId() {
        return this.goodsId;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public String getGoodsThumbUrl() {
        return this.goodsThumbUrl;
    }

    public String getOrderSn() {
        return this.orderSn;
    }

    public long getShippingId() {
        return this.shippingId;
    }

    public String getShippingName() {
        return this.shippingName;
    }

    public String getShippingPhone() {
        return this.shippingPhone;
    }

    public String getShippingStatus() {
        return this.shippingStatus;
    }

    public long getShippingTime() {
        return this.shippingTime;
    }

    public String getSpec() {
        return this.spec;
    }

    public String getTrackInfo() {
        return this.trackInfo;
    }

    public String getTrackTime() {
        return this.trackTime;
    }

    public String getTrackingNum() {
        return this.trackingNum;
    }
}
