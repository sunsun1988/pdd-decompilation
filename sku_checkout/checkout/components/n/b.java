package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("goods_id")

    /* renamed from: a  reason: collision with root package name */
    private String f21370a;
    @SerializedName("group_id")
    private long b;
    @SerializedName("front_env")
    private int c;
    @SerializedName("page_from")
    private String d;
    @SerializedName("_oc_biz_type")
    private String e;
    @SerializedName("extend_map")
    private JSONObject f;
    @SerializedName("cart_sku_list")
    private List<a> g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("sku_id")

        /* renamed from: a  reason: collision with root package name */
        private long f21371a;
        @SerializedName("select_number")
        private long b;

        public a(long j, long j2) {
            this.f21371a = j;
            this.b = j2;
        }
    }

    public b(String str, long j, int i, String str2, String str3, JSONObject jSONObject, List<a> list) {
        this.f21370a = str;
        this.b = j;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = jSONObject;
        this.g = list;
    }
}
