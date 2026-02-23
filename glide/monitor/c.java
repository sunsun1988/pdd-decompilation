package com.xunmeng.pinduoduo.glide.monitor;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private long f;
    private boolean g = false;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private long m;
    private long n;
    private int o;
    private long p;
    private long q;
    private long r;
    private String s;

    public static c a(com.bumptech.glide.load.b.b bVar) {
        if (bVar == null) {
            return null;
        }
        c cVar = new c();
        cVar.f = bVar.e;
        String str = bVar.ab;
        cVar.j = str;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("internet", str)) {
            cVar.o = bVar.ay;
            cVar.s = bVar.aC;
        }
        cVar.n = bVar.aw;
        cVar.k = bVar.ad;
        cVar.m = bVar.ap;
        cVar.l = bVar.aa;
        cVar.p = bVar.aY;
        cVar.q = bVar.ba;
        cVar.r = bVar.bb;
        cVar.g = bVar.m;
        cVar.h = bVar.A;
        cVar.i = bVar.B;
        return cVar;
    }

    public String toString() {
        return "{loadId:" + this.f + ", total:" + this.r + ", resource:" + this.j + ",\ncombine:" + this.g + ", disk:" + this.m + ", loadData:" + this.n + ", decode:" + this.p + ", ts:" + this.q + ",\noriginUrl:" + this.h + ", url:" + this.i + ",\ncacheFilePath:" + this.l + '}';
    }

    public boolean b() {
        return this.g;
    }

    public String c() {
        return this.j;
    }

    public String d() {
        return this.l;
    }

    public long e() {
        return this.q;
    }
}
