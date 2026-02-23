package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.a.b;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("clickable")

    /* renamed from: a  reason: collision with root package name */
    public boolean f21494a;
    @SerializedName("category_clickable")
    public boolean b;
    @SerializedName("category_name")
    public String c;
    @SerializedName("category_display_vo")
    public b d;
    @SerializedName("default_category_display_vo")
    public b e;
    @SerializedName("retrieve_promotion_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b f;
    @SerializedName("platform_retrieve_promotion_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b g;
    @SerializedName("discount_pay_channel")
    public String h;
    @SerializedName("discount_pay_category_display_vo")
    public b i;
    @SerializedName("float_title_display_vo")
    public b j;
    @SerializedName("float_category_display_vo")
    public b k;
    @SerializedName("switch_payment_method_toast_display_vo")
    public b l;
    @SerializedName("extension")
    public JsonElement m;
    @SerializedName("category_name_vo")
    public b n;
    @SerializedName("discount_pay_category_name_vo")
    public b o;
    @SerializedName("default_category_name_vo")
    public b p;
    @SerializedName("purchase_method_items")
    private List<com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a> s;

    public boolean r() {
        JsonElement jsonElement = this.m;
        if (jsonElement instanceof JsonObject) {
            try {
                return "1".equals(((JsonObject) jsonElement).getAsJsonPrimitive("dd_cell_discount_available").getAsString());
            } catch (Exception e) {
                Logger.e("TotalPromotionsConsult", e);
                return false;
            }
        }
        return false;
    }

    public List<com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a> q() {
        return this.s;
    }
}
