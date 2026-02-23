package com.xunmeng.pinduoduo.favbase.n;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {
    private final Map<String, Boolean> d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final v f15211a = new v();
    }

    public void b(String str, boolean z) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, Boolean.valueOf(z));
    }

    public void c() {
        if (!this.d.isEmpty()) {
            this.d.clear();
        }
    }

    private v() {
        this.d = new ConcurrentHashMap();
    }

    public static v a() {
        return a.f15211a;
    }
}
