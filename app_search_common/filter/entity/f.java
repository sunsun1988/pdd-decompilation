package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    @SerializedName("click")

    /* renamed from: a  reason: collision with root package name */
    public a f7797a;
    @SerializedName("impr")
    public a b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("page_el_sn")

        /* renamed from: a  reason: collision with root package name */
        public int f7798a;
        @SerializedName("parameter")
        private Map<String, JsonElement> d = null;

        public void c(Map<String, JsonElement> map) {
            this.d = map;
        }

        public Map<String, JsonElement> b() {
            return this.d;
        }
    }
}
