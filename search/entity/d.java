package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    @SerializedName("outside_filter")
    private List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> g;
    @SerializedName("sort")
    private List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> h;
    @SerializedName("opt_filter")
    private List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> i;
    @SerializedName("user_type")
    private int j;

    public boolean e() {
        if (this.j == 1) {
            return true;
        }
        return false;
    }

    public List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> a() {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list;
        if (!com.xunmeng.pinduoduo.search.s.u.A() && (list = this.g) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next();
                if (aVar != null && aVar.z()) {
                    V.remove();
                }
            }
        }
        return this.g;
    }

    public void f(d dVar) {
        this.j = dVar.d();
        this.h = dVar.b();
    }

    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> c(boolean z) {
        return this.i;
    }

    public List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> b() {
        return this.h;
    }

    public int d() {
        return this.j;
    }
}
