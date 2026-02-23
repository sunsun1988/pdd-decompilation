package com.xunmeng.pinduoduo.sku.c;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("promotion_entity")

    /* renamed from: a  reason: collision with root package name */
    public String f20908a;
    @SerializedName("promotion_token")
    public String b;
    @SerializedName("take_toast")
    public String c;
    @SerializedName("toast_type")
    public int d;
    @SerializedName("redirect_url")
    public String e;
    @SerializedName("coupon_list")
    private List<e> i;

    private String j(JsonElement jsonElement) {
        try {
            if (jsonElement instanceof JsonObject) {
                return ((JsonObject) jsonElement).getAsJsonPrimitive("promotion_type").getAsString();
            }
            return null;
        } catch (Exception e) {
            Logger.e("BatchSkuCouponResponse", e);
            return null;
        }
    }

    public JsonElement g() {
        List<e> list = this.i;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.i);
            while (V.hasNext()) {
                e eVar = (e) V.next();
                if (eVar != null && l.R("8", j(eVar.l))) {
                    return eVar.l;
                }
            }
        }
        return null;
    }

    public JsonElement h() {
        List<e> list = this.i;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.i);
            while (V.hasNext()) {
                e eVar = (e) V.next();
                if (eVar != null && !l.R("8", j(eVar.l))) {
                    return eVar.l;
                }
            }
        }
        return null;
    }

    public List<e> f() {
        return this.i;
    }
}
