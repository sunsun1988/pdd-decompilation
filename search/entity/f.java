package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    @SerializedName("ext")
    private JsonElement c;
    @SerializedName("headers")
    private List<a> d;
    @SerializedName("enable")
    private Boolean e;

    public boolean a() {
        Boolean bool = this.e;
        if (bool != null && !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return false;
        }
        return true;
    }

    public List<a> b() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("item_type")
        private int f;
        @SerializedName("item_data")
        private JsonElement g;
        private transient SearchDynamicViewEntity h;

        public void a(SearchDynamicViewEntity searchDynamicViewEntity) {
            this.h = searchDynamicViewEntity;
        }

        public void d(int i) {
            this.f = i;
        }

        public SearchDynamicViewEntity b() {
            return this.h;
        }

        public int c() {
            return this.f;
        }

        public JsonElement e() {
            return this.g;
        }
    }
}
