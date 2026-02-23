package com.xunmeng.pinduoduo.pay_core.interfaces;

import android.support.v4.app.Fragment;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface c {
    void a(a aVar);

    void b(int i);

    void c(String str);

    void d();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Fragment f18912a;
        public final ViewGroup b;
        public String c;
        public int d;
        public String e;
        public String f;
        private boolean m;

        public a(Fragment fragment, ViewGroup viewGroup) {
            this.f18912a = fragment;
            this.b = viewGroup;
        }

        public a g(String str) {
            this.c = str;
            return this;
        }

        public a h(int i) {
            this.d = i;
            return this;
        }

        public a i(boolean z) {
            this.m = z;
            return this;
        }

        public a j(String str) {
            this.e = str;
            return this;
        }

        public a k(String str) {
            this.f = str;
            return this;
        }

        public boolean l() {
            return this.m;
        }
    }
}
