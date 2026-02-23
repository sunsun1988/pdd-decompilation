package com.xunmeng.pinduoduo.net_logger.Entity;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public long f18303a;
    public long b;
    public int c;
    public int d;
    public int e;
    private Map<String, Integer> j;
    private Map<String, Long> k;
    private Map<String, Integer> l;
    private Map<String, Integer> m;
    private Map<String, Integer> n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_logger.Entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0749a {

        /* renamed from: a  reason: collision with root package name */
        public long f18304a = 0;
        public long b = 0;
        public int c = 0;
        public Map<String, Integer> d = new HashMap();
        public Map<String, Long> e = new HashMap();
        public Map<String, Integer> f = new HashMap();
        public Map<String, Integer> g = new HashMap();
        public int h = 0;
        public int i = 0;
        public Map<String, Integer> j = new HashMap();

        public a u() {
            return new a(this);
        }

        public C0749a k(Map<String, Integer> map) {
            this.j = map;
            return this;
        }

        public C0749a l(long j) {
            this.f18304a = j;
            return this;
        }

        public C0749a m(long j) {
            this.b = j;
            return this;
        }

        public C0749a n(int i) {
            this.c = i;
            return this;
        }

        public C0749a o(Map<String, Integer> map) {
            this.d = map;
            return this;
        }

        public C0749a p(Map<String, Long> map) {
            this.e = map;
            return this;
        }

        public C0749a q(Map<String, Integer> map) {
            this.f = map;
            return this;
        }

        public C0749a r(Map<String, Integer> map) {
            this.g = map;
            return this;
        }

        public C0749a s(int i) {
            this.h = i;
            return this;
        }

        public C0749a t(int i) {
            this.i = i;
            return this;
        }
    }

    public String toString() {
        return "tx:" + this.f18303a + ";rx:" + this.b + ";reqCount:" + this.c + ";urlMap:" + this.j.toString() + ";trafficDiffMap:" + this.k.toString() + ";pingCount:" + this.d + ";pushCount:" + this.e + ";innerMap:" + this.l.toString() + ";pushMap:" + this.m.toString() + ";socketDurationCountMap:" + this.n.toString();
    }

    private a(C0749a c0749a) {
        this.f18303a = c0749a.f18304a;
        this.b = c0749a.b;
        this.c = c0749a.c;
        this.j = c0749a.d;
        this.k = c0749a.e;
        this.l = c0749a.f;
        this.m = c0749a.g;
        this.d = c0749a.h;
        this.e = c0749a.i;
        this.n = c0749a.j;
    }

    public Map<String, Integer> f() {
        return this.j;
    }

    public Map<String, Long> g() {
        return this.k;
    }

    public Map<String, Integer> h() {
        return this.m;
    }

    public Map<String, Integer> i() {
        return this.l;
    }
}
