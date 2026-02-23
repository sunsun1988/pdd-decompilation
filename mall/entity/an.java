package com.xunmeng.pinduoduo.mall.entity;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class an {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<BaseFragment> f17569a;
    public int b;
    public String c;
    public int d;
    public String e;
    public String f;
    public int g;
    public String h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private WeakReference<BaseFragment> j;
        private int k;
        private String l;
        private int m;
        private String n;
        private String o;
        private int p;
        private String q;

        public an i() {
            an anVar = new an();
            anVar.f17569a = this.j;
            anVar.b = this.k;
            anVar.c = this.l;
            anVar.d = this.m;
            anVar.e = this.n;
            anVar.f = this.o;
            anVar.h = this.q;
            anVar.g = this.p;
            return anVar;
        }

        public a a(WeakReference<BaseFragment> weakReference) {
            this.j = weakReference;
            return this;
        }

        public a b(int i) {
            this.k = i;
            return this;
        }

        public a c(String str) {
            this.l = str;
            return this;
        }

        public a d(int i) {
            this.m = i;
            return this;
        }

        public a e(String str) {
            this.n = str;
            return this;
        }

        public a f(String str) {
            this.o = str;
            return this;
        }

        public a g(String str) {
            this.q = str;
            return this;
        }

        public a h(int i) {
            this.p = i;
            return this;
        }
    }

    private an() {
    }

    public WeakReference<BaseFragment> i() {
        return this.f17569a;
    }

    public int j() {
        return this.b;
    }

    public String k() {
        return this.c;
    }

    public int l() {
        return this.d;
    }

    public String m() {
        return this.e;
    }

    public String n() {
        return this.f;
    }

    public String o() {
        return this.h;
    }

    public int p() {
        return this.g;
    }
}
