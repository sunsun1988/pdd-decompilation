package com.xunmeng.pinduoduo.lego.v8.c;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a<T> {
    private final Object[] f;
    private final int g;
    private final int h;
    private AtomicInteger i = new AtomicInteger();
    private int j = 0;
    private int k = 0;

    private int l(int i) {
        int i2 = i + 1;
        if (i2 >= this.h) {
            return 0;
        }
        return i2;
    }

    public void a(T t) {
        synchronized (this.f) {
            if (this.i.get() < this.h) {
                Object[] objArr = this.f;
                int i = this.k;
                objArr[i] = t;
                this.k = l(i);
                this.i.incrementAndGet();
            }
        }
    }

    public T b() {
        if (this.i.get() <= 0) {
            return null;
        }
        Object[] objArr = this.f;
        int i = this.j;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.j = l(i);
        this.i.decrementAndGet();
        return t;
    }

    public int c() {
        return this.i.get();
    }

    public int e() {
        return this.h - c();
    }

    public a(int i, int i2) {
        this.h = i;
        this.f = new Object[i];
        this.g = i2;
    }

    public boolean d() {
        if (c() <= this.g) {
            return true;
        }
        return false;
    }
}
