package com.xunmeng.pinduoduo.sku_checkout.checkout.data.d;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.checkout_core.data.c;
import com.xunmeng.pinduoduo.checkout_core.data.e;
import com.xunmeng.pinduoduo.checkout_core.data.f;
import com.xunmeng.pinduoduo.checkout_core.data.h;
import com.xunmeng.pinduoduo.checkout_core.data.i;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.f.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.d;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.j;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.l;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.m;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("payment_effective_time")
    public int A;
    @SerializedName("extend_map")
    public JsonElement B;
    @SerializedName("promotion_extend_map")
    public JsonElement C;
    @SerializedName("address_render_extend_map")
    public JsonElement D;
    @SerializedName("option_map")
    public JsonElement E;
    @SerializedName("order_option_map")
    public JsonElement F;
    @SerializedName("order_vo")
    public h G;
    @SerializedName("credit_score_final_pay_order_vo")
    public h H;
    @SerializedName("cell_bar_vo")
    public c I;
    @SerializedName("virtual_receive_method_vo")
    public b J;
    @SerializedName("transfer_map")
    public JsonElement K;
    @SerializedName("sku_panel_status")
    public int L;
    @SerializedName("goods_detail_return_dialog_vo")
    public JsonElement M;
    @SerializedName("trade_in_label")
    public com.xunmeng.pinduoduo.sku.oldForNew.a N;
    @SerializedName("address_tip_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.address.b O;
    @SerializedName("header_bar_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.a.a P;
    @SerializedName("tag_vo")
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.e.a Q;
    @SerializedName("yellow_bar_vo")
    public com.xunmeng.pinduoduo.sku_checkout.entity.a.a R;
    @SerializedName("top_display_vo")
    public d S;
    @SerializedName("lego_templates_vo")
    public j T;
    @SerializedName("neck_bar_vo")
    public JsonElement U;
    @SerializedName("goods_waist_vo")
    public JsonElement V;
    @SerializedName("overseas_id_card_vo")
    public l W;
    @SerializedName("quick_close_dialog_vo")
    public JsonElement X;
    @SerializedName("price_extra_display_vo")
    public m Y;
    @SerializedName("server_time")

    /* renamed from: a  reason: collision with root package name */
    public long f21483a;
    @SerializedName("installment_list")
    private List<com.xunmeng.pinduoduo.checkout_core.data.b.a> aa;
    @SerializedName("morgan_status")
    public String b;
    @SerializedName("order_service_path")
    public String c;
    @SerializedName("order_prepay_service_path")
    public String d;
    @SerializedName("order_price")
    public long e;
    @SerializedName("merchant_promotion_price")
    public long f;
    @SerializedName("platform_promotion_price")
    public long g;
    @SerializedName("pay_price")
    public long h;
    @SerializedName("confirm_code")
    public long i;
    @SerializedName("confirm_message")
    public String j;
    @SerializedName("destination_url")
    public String k;
    @SerializedName("goods_vo")
    public GoodVO l;
    @SerializedName("group_vo")
    public e m;
    @SerializedName("sku_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.j n;
    @SerializedName("address_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.b o;
    @SerializedName("id_card_vo")
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.a.a p;
    @SerializedName("mall_vo")
    public f q;
    @SerializedName("confirm_type")
    public int r;
    @SerializedName("promotion_vo")
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a s;
    @SerializedName("pay_vo")
    public com.xunmeng.pinduoduo.checkout_core.data.pay.j t;
    @SerializedName("service_vo")
    public i u;
    @SerializedName("additional_display_vo")
    public AdditionalDisplayVo v;
    @SerializedName("concentrated_transportation_vo")
    public ConcentratedTransportationVo w;
    @SerializedName("auto_create")
    public String x;
    @SerializedName("return_dialog_vo")
    public JsonElement y;
    @SerializedName("duoduo_pay_order_vo")
    public h z;

    public List<com.xunmeng.pinduoduo.checkout_core.data.b.a> Z() {
        return this.aa;
    }
}
