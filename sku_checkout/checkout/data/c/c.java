package com.xunmeng.pinduoduo.sku_checkout.checkout.data.c;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    @SerializedName("page_from")
    private String A;
    @SerializedName("last_pay_app_id")
    private String D;
    @SerializedName("original_front_env")
    private String E;
    @SerializedName("biz_tag")
    private String F;
    @SerializedName("extend_map")
    private JsonElement H;
    @SerializedName("pay_extend_map")
    private JsonElement I;
    @SerializedName("extend_map_from_goods_detail")
    private JsonElement L;
    @SerializedName("additional_map")
    private JsonElement M;
    @SerializedName("address_id")

    /* renamed from: a  reason: collision with root package name */
    public String f21482a;
    @SerializedName("extend_map_for_promotion")
    public JsonElement b;
    @SerializedName("has_selected_sku")
    public boolean c;
    @SerializedName("promotion_vo")
    public q d;
    @SerializedName("source_channel")
    public String e;
    @SerializedName("front_action")
    public int f;
    @SerializedName("phone_model")
    public String g;
    @SerializedName("concentrated_transportation_selected_request")
    public JsonElement h;
    @SerializedName("id_card_snapshot_id")
    public String i;
    @SerializedName("overseas_id_card_snapshot_id")
    public String j;
    @SerializedName("cross_panel")
    private boolean o;
    @SerializedName(GroupMemberFTSPO.UID)
    private transient String p;
    @SerializedName("goods_id")
    private String q;
    @SerializedName("group_id")
    private String r;
    @SerializedName("sku_id")
    private String s;
    @SerializedName("goods_number")
    private long t;
    @SerializedName("is_app")
    private int u;
    @SerializedName("address_snapshot_id")
    private String v;
    @SerializedName("group_order_id")
    private String w;
    @SerializedName("type")
    private int x;
    @SerializedName("biz_type")
    private int y;
    @SerializedName("award_type")
    private int z;
    @SerializedName("refresh")
    private boolean G = false;
    @SerializedName("front_env")
    private int B = 3;
    @SerializedName("front_version")
    private long C = 7;
    @SerializedName("front_supports")
    private com.xunmeng.pinduoduo.checkout_core.data.e.a.a J = b.w();
    @SerializedName("lego_templates_request")
    private JsonElement N = b.t();
    @SerializedName("confirm_display_type")
    private int K = 1;
    @SerializedName("device_language")
    private String O = Locale.getDefault().getLanguage();

    public c(boolean z, String str, String str2, String str3, String str4, long j, int i, String str5, String str6, String str7, int i2, int i3, int i4, String str8, String str9, String str10, String str11, JsonElement jsonElement, JsonElement jsonElement2) {
        this.o = z;
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = str4;
        this.t = j;
        this.u = i;
        this.f21482a = str5;
        this.v = str6;
        this.w = str7;
        this.x = i2;
        this.y = i3;
        this.z = i4;
        this.A = str8;
        this.D = str9;
        this.E = str10;
        this.F = str11;
        this.H = jsonElement;
        this.I = b.s(jsonElement2);
    }

    public void n(JsonElement jsonElement) {
        this.L = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(this.L, jsonElement);
    }

    public String toString() {
        return "SkuCheckoutRenderRequest{uid='" + this.p + "', goodsId='" + this.q + "', groupId='" + this.r + "', skuId='" + this.s + "', goodsNumber=" + this.t + ", isApp=" + this.u + ", addressId='" + this.f21482a + "', addressSnapshotId='" + this.v + "', groupOrderId='" + this.w + "', type=" + this.x + ", bizType=" + this.y + ", awardType=" + this.z + ", pageFrom='" + this.A + "', frontEnv=" + this.B + ", frontVersion=" + this.C + ", lastPayAppId='" + this.D + "', originalFrontEnv='" + this.E + "', bizTag='" + this.F + "', refresh=" + this.G + ", extendMap=" + this.H + ", extendMapForPromotion=" + this.b + ", payExtendMap=" + this.I + ", sourceChannel='" + this.e + "', frontSupports=" + this.J + ", frontAction=" + this.f + ", confirmDisplayType=" + this.K + '}';
    }

    public void l(String str, String str2) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JsonObject jsonObject = new JsonObject();
            JsonElement jsonElement = this.H;
            if (jsonElement != null && (entrySet = ((JsonObject) jsonElement).entrySet()) != null && !entrySet.isEmpty()) {
                for (Map.Entry<String, JsonElement> entry : entrySet) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.addProperty(str, str2);
            this.H = jsonObject;
        }
    }

    public void m(String str, String str2) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JsonObject jsonObject = new JsonObject();
            JsonElement jsonElement = this.L;
            if (jsonElement != null && (entrySet = ((JsonObject) jsonElement).entrySet()) != null && !entrySet.isEmpty()) {
                for (Map.Entry<String, JsonElement> entry : entrySet) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.addProperty(str, str2);
            this.L = jsonObject;
        }
    }

    public void k(JsonObject jsonObject) {
        this.M = jsonObject;
    }
}
