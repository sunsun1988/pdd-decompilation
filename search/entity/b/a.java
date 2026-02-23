package com.xunmeng.pinduoduo.search.entity.b;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("item_type")
    private int l;
    @SerializedName("item_data")
    private JsonElement m;
    private transient Object n;
    private transient SearchResultEntity o;
    private transient DynamicViewEntity p;
    private transient Object r;
    private transient int q = 0;
    private transient int s = 1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (aVar.b() != b()) {
            return false;
        }
        if (b() != 0) {
            return q.a(aVar.d(), d());
        }
        return this.l == aVar.l && q.a(this.n, aVar.n);
    }

    public static <T> T j(a aVar, Class<T> cls) {
        T t;
        if (aVar != null && (t = (T) aVar.d()) != null && cls.isAssignableFrom(t.getClass())) {
            return t;
        }
        return null;
    }

    public void a() {
        SearchResultEntity a2;
        JsonElement jsonElement = this.m;
        if (jsonElement != null && this.n == null) {
            try {
                int i = this.l;
                if (i != 0 && i != 1) {
                    if (i == 4) {
                        DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) JSONFormatUtils.fromJson(jsonElement, DynamicViewEntity.class);
                        this.p = dynamicViewEntity;
                        this.n = dynamicViewEntity;
                        c(18, dynamicViewEntity);
                        return;
                    }
                    return;
                }
                b bVar = (b) JSONFormatUtils.fromJson(jsonElement, b.class);
                if (bVar == null) {
                    a2 = null;
                } else {
                    a2 = bVar.a();
                }
                this.o = a2;
                if (k()) {
                    g(2);
                }
                this.n = this.o;
            } catch (Exception e) {
                PLog.logI("Search.SearchGenericResultEntity", l.s(e), "0");
            }
        }
    }

    public void c(int i, Object obj) {
        this.q = i;
        this.r = obj;
    }

    public boolean k() {
        SearchResultEntity searchResultEntity = this.o;
        if (searchResultEntity != null && searchResultEntity.getLayoutStyle() == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (b() != 0) {
            return q.b(d());
        }
        return q.c(Integer.valueOf(super.hashCode()), Integer.valueOf(this.l), this.n);
    }

    public void g(int i) {
        this.s = i;
    }

    public void h(int i) {
        this.l = i;
    }

    public int b() {
        return this.q;
    }

    public Object d() {
        return this.r;
    }

    public SearchResultEntity e() {
        return this.o;
    }

    public int f() {
        return this.s;
    }

    public int i() {
        return this.l;
    }
}
