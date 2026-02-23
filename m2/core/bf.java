package com.xunmeng.pinduoduo.m2.core;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bf {

    /* renamed from: a  reason: collision with root package name */
    com.xunmeng.el.v8.core.f f17266a;
    public ah b;
    public ah c;
    public ah d;
    public ah e;
    public ah f;
    public ah g;

    public ah h(com.xunmeng.el.v8.core.f fVar) {
        if (this.b == null) {
            this.b = fVar.g.C("Number", null);
        }
        return this.b;
    }

    public ah i(com.xunmeng.el.v8.core.f fVar) {
        if (this.c == null && h(fVar) != null) {
            this.c = this.b.y(fVar);
        }
        return this.c;
    }

    public ah j(com.xunmeng.el.v8.core.f fVar) {
        if (this.d == null) {
            this.d = fVar.g.C("Boolean", null);
        }
        return this.d;
    }

    public ah k(com.xunmeng.el.v8.core.f fVar) {
        if (this.e == null && j(fVar) != null) {
            this.e = this.d.y(fVar);
        }
        return this.e;
    }

    public ah l(com.xunmeng.el.v8.core.f fVar) {
        if (this.f == null) {
            this.f = fVar.g.C("String", null);
        }
        return this.f;
    }

    public ah m(com.xunmeng.el.v8.core.f fVar) {
        if (this.g == null && l(fVar) != null) {
            this.g = this.f.y(fVar);
        }
        return this.g;
    }

    public bf(com.xunmeng.el.v8.core.f fVar) {
        this.f17266a = fVar;
    }
}
