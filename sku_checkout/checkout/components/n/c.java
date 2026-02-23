package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    @SerializedName("success")

    /* renamed from: a  reason: collision with root package name */
    public boolean f21372a;
    @SerializedName("bottom_display_items")
    private List<a> c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("txt")

        /* renamed from: a  reason: collision with root package name */
        public String f21373a;
        @SerializedName("color")
        public String b;
        @SerializedName("font")
        public int c;

        public a(String str, String str2, int i) {
            this.f21373a = str;
            this.b = str2;
            this.c = i;
        }
    }

    public List<a> b() {
        return this.c;
    }
}
