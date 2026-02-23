package com.xunmeng.pinduoduo.arch.config.internal.abexp;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private final ConcurrentHashMap<String, a> d = new ConcurrentHashMap<>();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8191a;
        public Boolean b;
        public String c;

        public a(String str, String str2, Boolean bool) {
            this.f8191a = str;
            this.b = bool;
            this.c = str2;
        }
    }

    public void a(a aVar) {
        l.J(this.d, aVar.f8191a, aVar);
    }

    public a b(String str) {
        return (a) l.g(this.d, str);
    }

    public void c() {
        this.d.clear();
    }
}
