package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BrandDiscountEntity extends BaseChildData {
    @SerializedName("brand_discount")
    private String brandDiscount;
    @SerializedName("brand_id")
    private long brandId;
    @SerializedName("brand_logo")
    private String brandLogo;
    @SerializedName("brand_name")
    private String brandName;

    public String getBrandDiscount() {
        String str = this.brandDiscount;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getBrandLogo() {
        String str = this.brandLogo;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getBrandName() {
        String str = this.brandName;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public long getBrandId() {
        return this.brandId;
    }
}
