package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionVo;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionsVo;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("pay_promotions_consult_vo")

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b.a f21493a;
    @SerializedName("platform_promotion_vo")
    @Deprecated
    public PlatformPromotionVo b;
    @SerializedName("platform_promotions_consult_vo")
    public PlatformPromotionsVo c;
    @SerializedName("total_promotions_consult_vo")
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a d;
    @SerializedName("disable_morgan_promotion_list")
    public boolean e;
    @SerializedName("promotion_client_track_vo")
    public n f;
    @SerializedName("shop_promotion_vos")
    private List<k> m;
    @SerializedName("total_discount_display_vo")
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b n;
    @SerializedName("total_discount_extra_display_vo")
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b o;
    @SerializedName("goods_promotions_vos")
    private List<h> p;
    @SerializedName("discount_tag_display_vos")
    private List<b> q;
    @SerializedName("default_discount_tag_display_vos")
    private List<b> r;
    @SerializedName("total_discount_tag_display_vos")
    private List<b> s;

    public k g() {
        List<k> list = this.m;
        if (list != null && !list.isEmpty()) {
            return (k) com.xunmeng.pinduoduo.aop_defensor.l.y(this.m, 0);
        }
        return null;
    }

    public List<DisplayItem> h() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar = this.n;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public List<DisplayItem> i() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b bVar = this.o;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public List<h> j() {
        return this.p;
    }

    public List<b> k() {
        return this.q;
    }

    public List<b> l() {
        return this.r;
    }
}
