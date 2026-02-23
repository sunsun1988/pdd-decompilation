package com.xunmeng.pinduoduo.image_search.entity;

import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.image_search.new_version.au;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private String m;
    private String n;
    private ImageSearchBox o;
    private String p;
    private String q;
    private f r;
    private au s;
    private String t;
    private String u;
    private boolean v;
    private String w;
    private String x;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f16427a;
        String b;
        String c;
        String d;
        ImageSearchBox e;
        String f;
        String g;
        f h;
        au i;
        String j;
        String k;
        String l;

        public c s() {
            return new c(this);
        }

        public a(String str) {
            this.b = str;
        }

        public a m(f fVar) {
            this.h = fVar;
            return this;
        }

        public a n(boolean z) {
            this.f16427a = z;
            return this;
        }

        public a o(String str) {
            this.c = str;
            return this;
        }

        public a p(ImageSearchBox imageSearchBox) {
            this.e = imageSearchBox;
            return this;
        }

        public a q(String str) {
            this.f = str;
            return this;
        }

        public a r(String str) {
            this.g = str;
            return this;
        }
    }

    private c(a aVar) {
        this.m = aVar.b;
        this.n = aVar.c;
        this.o = aVar.e;
        this.p = aVar.f;
        this.q = aVar.g;
        this.r = aVar.h;
        this.s = aVar.i;
        this.t = aVar.j;
        this.v = aVar.f16427a;
        this.w = aVar.d;
        this.x = aVar.l;
        this.u = aVar.k;
    }

    public String a() {
        return this.w;
    }

    public String b() {
        return this.x;
    }

    public boolean c() {
        return this.v;
    }

    public String d() {
        return this.u;
    }

    public String e() {
        return this.m;
    }

    public String f() {
        return this.n;
    }

    public ImageSearchBox g() {
        return this.o;
    }

    public String h() {
        return this.p;
    }

    public String i() {
        return this.q;
    }

    public f j() {
        return this.r;
    }

    public au k() {
        return this.s;
    }

    public String l() {
        return this.t;
    }
}
