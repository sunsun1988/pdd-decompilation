package com.xunmeng.pinduoduo.effect.e_component.utils;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Suppliers {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class MemoizingSupplier<T> implements i<T>, Serializable {
        private static final long serialVersionUID = 0;
        final i<T> delegate;
        volatile transient boolean initialized;
        transient T value;

        @Override // com.xunmeng.pinduoduo.effect.e_component.utils.i
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return this.value;
        }

        public String toString() {
            return "Suppliers.memoize(" + this.delegate + ")";
        }

        MemoizingSupplier(i<T> iVar) {
            iVar.getClass();
            this.delegate = iVar;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class a<T> implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        volatile i<T> f14423a;
        volatile boolean b;
        T c;

        @Override // com.xunmeng.pinduoduo.effect.e_component.utils.i
        public T get() {
            if (!this.b) {
                synchronized (this) {
                    if (!this.b) {
                        T t = this.f14423a.get();
                        this.c = t;
                        this.b = true;
                        this.f14423a = null;
                        return t;
                    }
                }
            }
            return this.c;
        }

        public String toString() {
            return "Suppliers.memoize(" + this.f14423a + ")";
        }

        a(i<T> iVar) {
            iVar.getClass();
            this.f14423a = iVar;
        }
    }

    public static <T> i<T> a(i<T> iVar) {
        if (!(iVar instanceof a) && !(iVar instanceof MemoizingSupplier)) {
            if (iVar instanceof Serializable) {
                return new MemoizingSupplier(iVar);
            }
            return new a(iVar);
        }
        return iVar;
    }
}
