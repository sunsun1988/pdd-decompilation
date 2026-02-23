package com.xunmeng.pinduoduo.market_ad_common.scheduler;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private String i;
    private long j;
    private String k;
    private String l;
    private String m;
    private String n;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private String h;
        private long i;
        private String j;
        private String k;
        private String l;
        private String m;

        public f a() {
            f fVar = new f();
            fVar.b(this.i);
            fVar.c(this.j);
            fVar.a(this.h);
            fVar.f(this.k);
            fVar.e(this.l);
            fVar.g(this.m);
            return fVar;
        }

        public a b(String str) {
            this.h = str;
            return this;
        }

        public a c(long j) {
            this.i = j;
            return this;
        }

        public a d(String str) {
            this.j = str;
            return this;
        }

        public a e(String str) {
            this.k = str;
            return this;
        }

        public a f(String str) {
            this.l = str;
            return this;
        }

        public a g(String str) {
            this.m = str;
            return this;
        }
    }

    public static a h() {
        return new a();
    }

    public void a(String str) {
        this.i = str;
    }

    public void b(long j) {
        this.j = j;
    }

    public void c(String str) {
        this.k = str;
    }

    public void e(String str) {
        this.m = str;
    }

    public void f(String str) {
        this.l = str;
    }

    public void g(String str) {
        this.n = str;
    }

    public long d() {
        return this.j;
    }
}
