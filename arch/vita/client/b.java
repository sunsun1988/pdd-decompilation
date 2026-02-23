package com.xunmeng.pinduoduo.arch.vita.client;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private List<UpdateComp> f = new ArrayList();
    private Map<String, String> g = new HashMap();

    public List<String> e() {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(this.f);
        while (V.hasNext()) {
            arrayList.add(((UpdateComp) V.next()).name);
        }
        return arrayList;
    }

    public String toString() {
        return "FetchReq{components=" + this.f + ", virtualVersions=" + this.g + '}';
    }

    public void b(List<UpdateComp> list) {
        this.f = list;
    }

    public void c(Map<String, String> map) {
        this.g = map;
    }

    public List<UpdateComp> a() {
        return this.f;
    }

    public Map<String, String> d() {
        return this.g;
    }
}
