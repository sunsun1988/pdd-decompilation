package com.xunmeng.pinduoduo.arch.quickcall;

import java.util.HashMap;
import java.util.Map;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e<T, ET> {
    private final ah j;
    private final T k;
    @Deprecated
    private final String l;
    private final ET m;
    private final com.xunmeng.pinduoduo.basekit.http.c.a n;
    private Map<String, Object> o;

    public int b() {
        return this.j.p();
    }

    public boolean c() {
        return this.j.q();
    }

    public void e(com.xunmeng.pinduoduo.net_base.hera.model.b bVar) {
        Map<String, Object> map = this.o;
        if (map != null) {
            map.put("fastWebDetailModel", bVar);
        }
    }

    public com.xunmeng.pinduoduo.net_base.hera.model.b f() {
        Object obj;
        Map<String, Object> map = this.o;
        if (map != null && (obj = map.get("fastWebDetailModel")) != null) {
            return (com.xunmeng.pinduoduo.net_base.hera.model.b) obj;
        }
        return null;
    }

    public e(ah ahVar, T t, String str) {
        this.o = new HashMap();
        this.j = ahVar;
        this.k = t;
        this.l = str;
        this.m = null;
        this.n = null;
    }

    public e(ah ahVar, T t, String str, ET et, Map<String, Object> map, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        this.o = new HashMap();
        this.j = ahVar;
        this.k = t;
        this.l = str;
        this.o = map;
        this.m = et;
        this.n = aVar;
    }

    public ah a() {
        return this.j;
    }

    public Map<String, Object> d() {
        return this.o;
    }

    public ET g() {
        return this.m;
    }

    public T h() {
        return this.k;
    }

    @Deprecated
    public String i() {
        return this.l;
    }
}
