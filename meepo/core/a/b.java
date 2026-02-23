package com.xunmeng.pinduoduo.meepo.core.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private List<String> f;
    private List<String> g;
    private Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a> h;
    private List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> i;
    private Map<String, com.xunmeng.pinduoduo.meepo.core.base.e> j = new HashMap();

    private void k(List<com.xunmeng.pinduoduo.meepo.core.base.e> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.meepo.core.base.e eVar = (com.xunmeng.pinduoduo.meepo.core.base.e) V.next();
                l.I(this.j, eVar.a(), eVar);
            }
        }
    }

    public com.xunmeng.pinduoduo.meepo.core.base.e e(String str) {
        return (com.xunmeng.pinduoduo.meepo.core.base.e) l.h(this.j, str);
    }

    public String toString() {
        return "SubscriberMetaInfo{engineTypes=" + this.f + ", urls=" + this.g + ", subscriberClass=" + this.h + ", eventDependencies=" + this.i + ", methodExecInfoMap=" + this.j + '}';
    }

    public b(List<String> list, List<String> list2, Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a> cls, List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> list3, List<com.xunmeng.pinduoduo.meepo.core.base.e> list4) {
        this.f = list;
        this.g = list2;
        this.h = cls;
        this.i = list3;
        k(list4);
    }

    public List<String> a() {
        return this.f;
    }

    public List<String> b() {
        return this.g;
    }

    public Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a> c() {
        return this.h;
    }

    public List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c>> d() {
        return this.i;
    }
}
