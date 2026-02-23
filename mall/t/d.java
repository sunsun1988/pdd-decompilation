package com.xunmeng.pinduoduo.mall.t;

import android.support.v4.util.j$$ExternalSynthetic0;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d<T> {
    private T d;
    private b<T> e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a<T> extends b<T> {
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b<T> {
        void d(T t, T t2);

        void e();
    }

    public d<T> b(T t) {
        if (!j$$ExternalSynthetic0.m0(this.d, t)) {
            b<T> bVar = this.e;
            if (bVar != null) {
                bVar.d(this.d, t);
            }
            this.d = t;
            b<T> bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.e();
            }
        }
        return this;
    }

    public d(T t) {
        this.d = t;
    }

    public d<T> c(b<T> bVar) {
        this.e = bVar;
        return this;
    }

    public T a() {
        return this.d;
    }
}
