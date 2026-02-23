package com.xunmeng.pinduoduo.notificationbox.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CouponRevision {
    @SerializedName("coupon_amount")
    public CouponAmount couponAmount;
    @SerializedName("coupon_quota")
    public KeyWord couponQuota;
    @SerializedName("tip_keyword")
    public KeyWord expireDate;
    public KeyWord message;
    public CouponButton remark;
    public KeyWord title;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CouponAmount {
        @SerializedName("amount")
        public KeyWord amount;
        @SerializedName("discount_unit")
        public KeyWord discountUnit;
        @SerializedName("rmb_unit")
        public KeyWord rmbUnit;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CouponButton {
        @SerializedName("back_color")
        public String backColor;
        public String color;
        public String value;
    }
}
