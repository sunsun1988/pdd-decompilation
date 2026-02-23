package com.xunmeng.pinduoduo.rocket;

import java.util.HashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private final List<PddRocketTask> d;
    private final HashSet<String> e;
    private final HashSet<String> f;

    public h(List<PddRocketTask> list, HashSet<String> hashSet, HashSet<String> hashSet2) {
        this.d = list;
        this.e = hashSet;
        this.f = hashSet2;
    }

    public List<PddRocketTask> a() {
        return this.d;
    }

    public HashSet<String> b() {
        return this.e;
    }

    public HashSet<String> c() {
        return this.f;
    }
}
