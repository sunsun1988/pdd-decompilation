package com.xunmeng.pinduoduo.sku_checkout.i;

import android.support.constraint.ConstraintLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public ConstraintLayout f21711a;
    public android.support.constraint.a b = new android.support.constraint.a();
    private a d;
    private android.support.constraint.a e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a {
        public a() {
        }

        public a b(int i, int i2) {
            b.this.b.g(i, i2);
            return this;
        }

        public a c(int i, int i2) {
            b.this.b.h(i, 1, i2);
            return this;
        }

        public a d(int i, int i2) {
            b.this.b.h(i, 3, i2);
            return this;
        }

        public a e(int i, int i2) {
            b.this.b.f(i, 1, i2, 1);
            return this;
        }

        public a f(int i, int i2) {
            b.this.b.f(i, 1, i2, 2);
            return this;
        }

        public a g(int i, int i2) {
            b.this.b.f(i, 3, i2, 3);
            return this;
        }

        public a h(int i, int i2) {
            b.this.b.f(i, 3, i2, 4);
            return this;
        }

        public a i(int i, int i2) {
            b.this.b.f(i, 2, i2, 1);
            return this;
        }

        public a j(int i, int i2) {
            b.this.b.f(i, 4, i2, 4);
            return this;
        }

        public a k(int i, int i2) {
            b.this.b.f(i, 4, i2, 3);
            return this;
        }

        public a l(int i, int i2) {
            b.this.b.i(i, i2);
            return this;
        }

        public void m() {
            b.this.b.c(b.this.f21711a);
        }
    }

    public a c() {
        synchronized (a.class) {
            if (this.d == null) {
                this.d = new a();
            }
        }
        this.b.a(this.f21711a);
        return this.d;
    }

    public b(ConstraintLayout constraintLayout) {
        android.support.constraint.a aVar = new android.support.constraint.a();
        this.e = aVar;
        this.f21711a = constraintLayout;
        aVar.a(constraintLayout);
    }
}
