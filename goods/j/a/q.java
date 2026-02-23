package com.xunmeng.pinduoduo.goods.j.a;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends com.xunmeng.pinduoduo.goods.j.a.a<a> {
    public static com.android.efix.a g;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public a b(JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, this, g, false, 7764);
        if (c.f1422a) {
            return (a) c.b;
        }
        return (a) JSONFormatUtils.fromJson(jsonElement, a.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r19, com.xunmeng.pinduoduo.goods.j.a.q.a r20, com.xunmeng.pinduoduo.goods.entity.LegoSection r21) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.j.a.q.c(android.content.Context, com.xunmeng.pinduoduo.goods.j.a.q$a, com.xunmeng.pinduoduo.goods.entity.LegoSection):void");
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("_oc_payment_biz")

        /* renamed from: a  reason: collision with root package name */
        public String f15985a;
        @SerializedName("group_type")
        public Integer b;
        @SerializedName("group_order_id")
        public String c;
        @SerializedName("order_extra_type")
        public String d;
        @SerializedName("transmission_data")
        private Map<String, String> g;
        @SerializedName("sku_ext_properties")
        private Map<String, String> h;

        public Map<String, String> e() {
            return this.g;
        }

        public Map<String, String> f() {
            return this.h;
        }
    }
}
