package com.xunmeng.pinduoduo.sku_checkout.checkout.data.f;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("records")
    private List<C0872a> b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.data.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0872a {
        @SerializedName("mobile")

        /* renamed from: a  reason: collision with root package name */
        public String f21485a;

        public String toString() {
            return "Record{mobile='" + this.f21485a + "'}";
        }
    }

    public String toString() {
        return "VirtualRecMobileChargeHistoryData{records=" + this.b + '}';
    }

    public List<C0872a> a() {
        return this.b;
    }
}
