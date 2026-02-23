package com.xunmeng.pinduoduo.goods.entity.section.sub;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SubSection {
    @SerializedName("banner_popup_section")
    private a bannerPopupSection;
    @SerializedName("discount_pop_section")
    private DiscountPopSection discountPopSection;
    @SerializedName("quit_popup_section")
    private c quitPopSection;

    public a getBannerPopupSection() {
        return this.bannerPopupSection;
    }

    public DiscountPopSection getDiscountPopSection() {
        return this.discountPopSection;
    }

    public c getQuitPopSection() {
        return this.quitPopSection;
    }
}
