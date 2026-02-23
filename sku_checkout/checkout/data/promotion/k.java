package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    @SerializedName("mall_id")

    /* renamed from: a  reason: collision with root package name */
    public String f21517a;
    @SerializedName("not_use")
    public boolean b;
    @SerializedName("promotion_status")
    public int c;
    @SerializedName("shop_promotion_consult_vos")
    private List<a> e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("promotion_identity_vo")

        /* renamed from: a  reason: collision with root package name */
        public JsonElement f21518a;

        public String b() {
            JsonObject asJsonObject;
            JsonElement jsonElement;
            JsonElement jsonElement2 = this.f21518a;
            if (jsonElement2 != null && jsonElement2.isJsonObject() && (asJsonObject = ((JsonObject) this.f21518a).getAsJsonObject("extension")) != null && !asJsonObject.isJsonNull() && (jsonElement = asJsonObject.get("batch_sn")) != null && !jsonElement.isJsonNull()) {
                return jsonElement.getAsString();
            }
            return com.pushsdk.a.d;
        }

        public String c() {
            JsonObject asJsonObject;
            JsonElement jsonElement;
            JsonElement jsonElement2 = this.f21518a;
            if (jsonElement2 != null && jsonElement2.isJsonObject() && (asJsonObject = ((JsonObject) this.f21518a).getAsJsonObject("extension")) != null && !asJsonObject.isJsonNull() && (jsonElement = asJsonObject.get("promotion_entity")) != null && !jsonElement.isJsonNull()) {
                return jsonElement.getAsString();
            }
            return null;
        }

        public String d() {
            JsonObject asJsonObject;
            JsonElement jsonElement;
            JsonElement jsonElement2 = this.f21518a;
            if (jsonElement2 != null && jsonElement2.isJsonObject() && (asJsonObject = ((JsonObject) this.f21518a).getAsJsonObject("extension")) != null && !asJsonObject.isJsonNull() && (jsonElement = asJsonObject.get("promotion_token")) != null && !jsonElement.isJsonNull()) {
                return jsonElement.getAsString();
            }
            return null;
        }
    }

    public a d() {
        return (a) com.xunmeng.pinduoduo.sku_checkout.i.e.f(this.e);
    }

    public k(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar) {
        JsonObject jsonObject;
        if (bVar == null) {
            return;
        }
        this.f21517a = bVar.e;
        this.c = bVar.f;
        this.b = false;
        a aVar = new a();
        JsonElement jsonElement = bVar.b;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            jsonObject = jsonElement.getAsJsonObject();
        } else {
            jsonObject = new JsonObject();
        }
        aVar.f21518a = jsonObject;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        arrayList.add(aVar);
    }

    public k() {
    }
}
