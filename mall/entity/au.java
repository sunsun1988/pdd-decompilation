package com.xunmeng.pinduoduo.mall.entity;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class au {

    /* renamed from: a  reason: collision with root package name */
    public Context f17574a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Activity f;
    public Map<String, String> g;
    public com.xunmeng.pinduoduo.mall.a.f h;
    public WeakReference<BaseFragment> i;
    public String j;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private Context l;
        private String m;
        private String n;
        private String o;
        private String p;
        private Activity q;
        private Map<String, String> r;
        private String s;
        private com.xunmeng.pinduoduo.mall.a.f t;
        private WeakReference<BaseFragment> u;

        public au k() {
            au auVar = new au();
            auVar.f17574a = this.l;
            auVar.b = this.m;
            auVar.c = this.n;
            auVar.d = this.o;
            auVar.e = this.p;
            auVar.f = this.q;
            auVar.g = this.r;
            auVar.h = this.t;
            auVar.i = this.u;
            auVar.j = this.s;
            return auVar;
        }

        public a a(Context context) {
            this.l = context;
            return this;
        }

        public a b(String str) {
            this.m = str;
            return this;
        }

        public a c(String str) {
            this.n = str;
            return this;
        }

        public a d(String str) {
            this.o = str;
            return this;
        }

        public a e(String str) {
            this.p = str;
            return this;
        }

        public a f(Activity activity) {
            this.q = activity;
            return this;
        }

        public a g(Map<String, String> map) {
            this.r = map;
            return this;
        }

        public a h(com.xunmeng.pinduoduo.mall.a.f fVar) {
            this.t = fVar;
            return this;
        }

        public a i(WeakReference<BaseFragment> weakReference) {
            this.u = weakReference;
            return this;
        }

        public a j(String str) {
            this.s = str;
            return this;
        }
    }

    private au() {
    }

    public Context k() {
        return this.f17574a;
    }

    public String l() {
        return this.b;
    }

    public Activity m() {
        return this.f;
    }

    public com.xunmeng.pinduoduo.mall.a.f n() {
        return this.h;
    }

    public String o() {
        return this.j;
    }
}
