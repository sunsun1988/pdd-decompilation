package com.xunmeng.pinduoduo.rocket.core;

import com.xunmeng.pinduoduo.rocket.core.a.b;
import com.xunmeng.pinduoduo.rocket.core.c;
import com.xunmeng.pinduoduo.rocket.core.h;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.rocket.core.a.b f19988a;
    b b;
    private boolean m;
    private h n;
    private C0813a o;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.rocket.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0813a {

        /* renamed from: a  reason: collision with root package name */
        public String f19989a = "Rocket4J";
        public b.a b;
        public int c;
        private List<c> j;

        public boolean i() {
            List<c> list;
            if (!com.xunmeng.pinduoduo.rocket.core.a.e.a(this.f19989a) && this.c > 0 && (list = this.j) != null && !list.isEmpty()) {
                return true;
            }
            return false;
        }

        public List<c> e() {
            return this.j;
        }

        public C0813a d(int i) {
            this.c = i;
            return this;
        }

        public C0813a f(List<c> list) {
            this.j = list;
            return this;
        }

        public C0813a g(String str) {
            this.f19989a = str;
            return this;
        }

        public C0813a h(b.a aVar) {
            this.b = aVar;
            return this;
        }
    }

    public a d() {
        synchronized (this) {
            if (this.m) {
                this.f19988a.a("Rocket has launched before.");
                return this;
            }
            this.n.c();
            this.m = true;
            return this;
        }
    }

    public static a c(C0813a c0813a) {
        return new a(c0813a);
    }

    public void e() {
        this.b.b();
    }

    public void f() {
        this.b.c();
    }

    public boolean g() {
        return this.b.a();
    }

    public boolean h() {
        return this.n.f19994a;
    }

    public a i(h.a aVar) {
        this.n.h(aVar);
        return this;
    }

    public a j(h.a aVar) {
        this.n.i(aVar);
        return this;
    }

    public a k(c.a aVar) {
        this.n.j(aVar);
        return this;
    }

    public a l(c.a aVar) {
        this.n.k(aVar);
        return this;
    }

    private a(C0813a c0813a) {
        if (c0813a != null && c0813a.i()) {
            this.o = c0813a;
            this.m = false;
            this.b = new b();
            this.f19988a = new com.xunmeng.pinduoduo.rocket.core.a.b(String.format("[%s]", c0813a.f19989a), c0813a.b);
            this.n = new h(this, c0813a);
            return;
        }
        throw new IllegalArgumentException(String.format("Config %s not valid.", c0813a));
    }
}
