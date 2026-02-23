package com.xunmeng.pinduoduo.apm.nleak;

import java.util.Vector;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private int t;
    private long u = 0;
    private long v = 0;

    /* renamed from: a  reason: collision with root package name */
    public Vector<String> f6692a = new Vector<>();
    public Vector<String> b = new Vector<>();
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private d q = new d();

        public a a(String[] strArr) {
            d.s(this.q, 2);
            if (strArr != null) {
                for (String str : strArr) {
                    this.q.f6692a.add(str);
                }
            }
            return this;
        }

        public a b(String str) {
            if (str == null) {
                return this;
            }
            d.s(this.q, 4);
            this.q.f6692a.add(str);
            return this;
        }

        public a c(String[] strArr) {
            if (strArr == null) {
                return this;
            }
            for (String str : strArr) {
                b(str);
            }
            return this;
        }

        public a d() {
            d.s(this.q, 16);
            return this;
        }

        public a e(String str) {
            if (str == null) {
                return this;
            }
            d.s(this.q, 32);
            this.q.b.add(str);
            return this;
        }

        public a f(String[] strArr) {
            if (strArr == null) {
                return this;
            }
            for (String str : strArr) {
                e(str);
            }
            return this;
        }

        public a g(int i) {
            this.q.e = i;
            return this;
        }

        public a h(int i) {
            d.s(this.q, 8192);
            this.q.c = i;
            return this;
        }

        public a i(int i) {
            d.s(this.q, 16384);
            this.q.d = i;
            return this;
        }

        public a j(int i) {
            this.q.f = i;
            return this;
        }

        public a k(int i) {
            this.q.g = i;
            return this;
        }

        public a l(int i) {
            d.s(this.q, 2048);
            this.q.h = i;
            return this;
        }

        public a m(boolean z) {
            if (z) {
                d.s(this.q, 32768);
            }
            return this;
        }

        public a n(int i) {
            d.s(this.q, 65536);
            this.q.i = i;
            return this;
        }

        public a o(int i) {
            d.s(this.q, 131072);
            this.q.j = i;
            return this;
        }

        public d p() {
            return this.q;
        }
    }

    public String[] n() {
        return (String[]) this.f6692a.toArray(new String[0]);
    }

    public String[] o() {
        return (String[]) this.b.toArray(new String[0]);
    }

    static /* synthetic */ int s(d dVar, int i) {
        int i2 = i | dVar.t;
        dVar.t = i2;
        return i2;
    }

    public long l() {
        int i = this.c & 65535;
        this.c = i;
        int i2 = this.d & 255;
        this.d = i2;
        int i3 = this.h & 255;
        this.h = i3;
        long j = (i << 24) | (i2 << 40) | (i3 << 48);
        this.u = j;
        return j;
    }

    public long m() {
        int i = this.i & 65535;
        this.i = i;
        int i2 = this.j & Integer.MAX_VALUE;
        this.j = i2;
        long j = (i2 << 16) | (i << 0);
        this.v = j;
        return j;
    }

    public d() {
        this.t = 0;
        this.t = 0;
    }

    public int k() {
        return this.t;
    }

    public int p() {
        return this.e;
    }

    public int q() {
        return this.f;
    }

    public int r() {
        return this.g;
    }
}
