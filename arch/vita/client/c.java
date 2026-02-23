package com.xunmeng.pinduoduo.arch.vita.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private List<UpdateComp> g = new ArrayList();
    private Map<String, String> h = new HashMap();
    private List<UpdateComp> i = new ArrayList();

    public String toString() {
        return "QueryReq{components=" + this.g + ", virtualVersions=" + this.h + ", indices=" + this.i + '}';
    }

    public void a(List<UpdateComp> list) {
        this.g = list;
    }

    public void c(Map<String, String> map) {
        this.h = map;
    }

    public void e(List<UpdateComp> list) {
        this.i = list;
    }

    public List<UpdateComp> b() {
        return this.g;
    }

    public Map<String, String> d() {
        return this.h;
    }

    public List<UpdateComp> f() {
        return this.i;
    }
}
