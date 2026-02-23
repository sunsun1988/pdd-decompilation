package com.xunmeng.pinduoduo.sku_checkout.checkout.data.c;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.sku.n.s;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21481a;
    @SerializedName(GroupMemberFTSPO.UID)
    private transient String A;
    @SerializedName("goods_id")
    private String B;
    @SerializedName("group_id")
    private String C;
    @SerializedName("sku_id")
    private String D;
    @SerializedName("goods_number")
    private long E;
    @SerializedName("is_app")
    private int F;
    @SerializedName("group_order_id")
    private String G;
    @SerializedName("type")
    private int H;
    @SerializedName("biz_type")
    private int I;
    @SerializedName("award_type")
    private int J;
    @SerializedName("page_from")
    private String K;
    @SerializedName("last_pay_app_id")
    private String L;
    @SerializedName("service_transparent_field")
    private Object O;
    @SerializedName("original_front_env")
    private String P;
    @SerializedName("biz_tag")
    private String Q;
    @SerializedName("extend_map_from_goods_detail")
    private JsonElement U;
    @SerializedName("select_service_item_id_list")
    private List<String> V;
    @SerializedName("front_display_channels")
    private List<String> W;
    @SerializedName("merchant_tag")
    private int X;
    @SerializedName("promotion_identity_vos")
    private List<JsonElement> Y;
    @SerializedName("pay_promotion_identity_vos")
    private List<JsonElement> Z;
    @SerializedName("cross_panel")
    public boolean b;
    @SerializedName("address_id")
    public String c;
    @SerializedName("address_snapshot_id")
    public String d;
    @SerializedName("has_selected_sku")
    public boolean e;
    @SerializedName("promotion_vo")
    public q f;
    @SerializedName("source_channel")
    public String g;
    @SerializedName("extend_map")
    public JsonElement h;
    @SerializedName("additional_map")
    public JsonElement i;
    @SerializedName("pay_extend_map")
    public JsonElement j;
    @SerializedName("front_action")
    public int k;
    @SerializedName("transfer_map")
    public JsonElement l;
    @SerializedName("extend_map_for_promotion")
    public JsonElement m;
    @SerializedName("selected_pay_channel")
    public String n;
    @SerializedName("phone_model")
    public String o;
    @SerializedName("concentrated_transportation_selected_request")
    public JsonElement p;
    @SerializedName("id_card_snapshot_id")
    public String q;
    @SerializedName("overseas_id_card_snapshot_id")
    public String r;
    @SerializedName("refresh")
    private boolean R = true;
    @SerializedName("front_env")
    private int M = 3;
    @SerializedName("front_version")
    private long N = 7;
    @SerializedName("front_supports")
    private com.xunmeng.pinduoduo.checkout_core.data.e.a.a S = w();
    @SerializedName("lego_templates_request")
    private JsonElement aa = t();
    @SerializedName("confirm_display_type")
    private int T = 1;
    @SerializedName("device_language")
    private String ab = Locale.getDefault().getLanguage();

    public b(boolean z, String str, String str2, String str3, String str4, long j, int i, String str5, String str6, int i2, int i3, int i4, String str7, q qVar, String str8, Object obj, String str9, String str10, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
        this.b = z;
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.D = str4;
        this.E = j;
        this.F = i;
        this.c = str5;
        this.G = str6;
        this.H = i2;
        this.I = i3;
        this.J = i4;
        this.K = str7;
        this.f = qVar;
        this.L = str8;
        this.O = obj;
        this.P = str9;
        this.Q = str10;
        this.h = jsonElement;
        this.i = jsonElement2;
        this.j = s(jsonElement3);
    }

    public static JsonElement s(JsonElement jsonElement) {
        e c = d.c(new Object[]{jsonElement}, null, f21481a, true, 23211);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        String k = s.k("PAY_LEGO_BUNDLE_TEMPLATE_ENTITY", 1);
        if (k == null) {
            k = com.pushsdk.a.d;
        }
        jsonObject.addProperty("lego_bundle_hash", k);
        if (jsonElement != null && !jsonElement.isJsonNull() && (jsonElement instanceof JsonObject)) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aW()) {
                jsonObject.addProperty("voice_over_running", Boolean.valueOf(com.xunmeng.pinduoduo.sku_checkout.i.e.i()));
            }
            return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak((JsonObject) jsonElement, jsonObject);
        }
        return jsonObject;
    }

    public static JsonElement t() {
        e c = d.c(new Object[0], null, f21481a, true, 23212);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        String k = s.k("product_top_lego_bundle_template_entity", 1);
        boolean u = com.xunmeng.pinduoduo.sku.a.a.u();
        String str = com.pushsdk.a.d;
        if (u && !TextUtils.isEmpty(k) && ((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).isM1Template(k)) {
            k = com.pushsdk.a.d;
        }
        if (k != null) {
            str = k;
        }
        jsonObject.addProperty("complex_template_hash", str);
        return jsonObject;
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.e.a.a w() {
        e c = d.c(new Object[0], null, f21481a, true, 23214);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.e.a.a) c.b;
        }
        com.xunmeng.pinduoduo.checkout_core.data.e.a.a aVar = new com.xunmeng.pinduoduo.checkout_core.data.e.a.a();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, "wxc");
        Collections.addAll(arrayList, "ci");
        Collections.addAll(arrayList, "cicn");
        Collections.addAll(arrayList, "ac");
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bi()) {
            Collections.addAll(arrayList, "assc");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.V()) {
            Collections.addAll(arrayList, "hti");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bP()) {
            Collections.addAll(arrayList, "spcs");
        }
        if (!arrayList.isEmpty()) {
            aVar.a(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Collections.addAll(arrayList2, "gp");
        Collections.addAll(arrayList2, "rpchs");
        Collections.addAll(arrayList2, "uupc");
        Collections.addAll(arrayList2, "jsfdpd");
        Collections.addAll(arrayList2, "brandvip");
        Collections.addAll(arrayList2, "agbc");
        Collections.addAll(arrayList2, "mpp");
        Collections.addAll(arrayList2, "gbc");
        Collections.addAll(arrayList2, "ep");
        Collections.addAll(arrayList2, "mdlcp");
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.q()) {
            Collections.addAll(arrayList2, "mpl");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.O()) {
            Collections.addAll(arrayList2, "gbs");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bL()) {
            Collections.addAll(arrayList2, "srpi");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cf()) {
            Collections.addAll(arrayList2, "pspd");
        }
        Collections.addAll(arrayList2, "ptum");
        if (!arrayList2.isEmpty()) {
            aVar.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Collections.addAll(arrayList3, "ct");
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.as()) {
            Collections.addAll(arrayList3, "alrt");
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aj()) {
            Collections.addAll(arrayList3, "aa");
        }
        if (!arrayList3.isEmpty()) {
            aVar.c(arrayList3);
        }
        return aVar;
    }

    public void v(List<String> list) {
        if (!d.c(new Object[]{list}, this, f21481a, false, 23213).f1422a && list != null && !list.isEmpty()) {
            List<String> list2 = this.V;
            if (list2 == null) {
                this.V = new ArrayList();
            } else {
                list2.clear();
            }
            this.V.addAll(list);
        }
    }

    public void x(String str, String str2) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (!d.c(new Object[]{str, str2}, this, f21481a, false, 23215).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JsonObject jsonObject = new JsonObject();
            JsonElement jsonElement = this.h;
            if (jsonElement != null && (entrySet = ((JsonObject) jsonElement).entrySet()) != null && !entrySet.isEmpty()) {
                for (Map.Entry<String, JsonElement> entry : entrySet) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.addProperty(str, str2);
            this.h = jsonObject;
        }
    }

    public void y(String str, String str2) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (!d.c(new Object[]{str, str2}, this, f21481a, false, 23216).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JsonObject jsonObject = new JsonObject();
            JsonElement jsonElement = this.U;
            if (jsonElement != null && (entrySet = ((JsonObject) jsonElement).entrySet()) != null && !entrySet.isEmpty()) {
                for (Map.Entry<String, JsonElement> entry : entrySet) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.addProperty(str, str2);
            this.U = jsonObject;
        }
    }

    public void z(JsonElement jsonElement) {
        if (d.c(new Object[]{jsonElement}, this, f21481a, false, 23217).f1422a) {
            return;
        }
        this.U = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(this.U, jsonElement);
    }

    public void u(List<JsonElement> list) {
        this.Z = list;
    }
}
