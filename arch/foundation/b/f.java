package com.xunmeng.pinduoduo.arch.foundation.b;

import com.xunmeng.pinduoduo.aop_defensor.h;
import java.util.NoSuchElementException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class f<T> {
    private static final f<?> l = new f<>();
    private final T m;

    public static <T> f<T> b(T t) {
        return new f<>(t);
    }

    public static <T> f<T> c(T t) {
        if (t == null) {
            return a();
        }
        return b(t);
    }

    public T d() {
        T t = this.m;
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean e() {
        if (this.m != null) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return e.c(this.m, ((f) obj).m);
    }

    public void f(com.xunmeng.pinduoduo.arch.foundation.a.a<? super T> aVar) {
        Object obj = (T) this.m;
        if (obj != null) {
            aVar.a(obj);
        }
    }

    public int hashCode() {
        return e.e(this.m);
    }

    public T j(T t) {
        T t2 = this.m;
        if (t2 != null) {
            return t2;
        }
        return t;
    }

    public T k(com.xunmeng.pinduoduo.arch.foundation.a.e<? extends T> eVar) {
        T t = this.m;
        if (t == null) {
            return eVar.get();
        }
        return t;
    }

    public String toString() {
        T t = this.m;
        if (t != null) {
            return h.h("Optional[%s]", t);
        }
        return "Optional.empty";
    }

    private f() {
        this.m = null;
    }

    private f(T t) {
        this.m = (T) e.a(t);
    }

    public f<T> g(com.xunmeng.pinduoduo.arch.foundation.a.d<? super T> dVar) {
        e.a(dVar);
        if (!e()) {
            return this;
        }
        if (dVar.test((T) this.m)) {
            return this;
        }
        return a();
    }

    public <U> f<U> h(com.xunmeng.pinduoduo.arch.foundation.a.c<? super T, ? extends U> cVar) {
        e.a(cVar);
        if (!e()) {
            return a();
        }
        return c(cVar.apply((T) this.m));
    }

    public <U> f<U> i(com.xunmeng.pinduoduo.arch.foundation.a.c<? super T, f<U>> cVar) {
        e.a(cVar);
        if (!e()) {
            return a();
        }
        return (f) e.a(cVar.apply((T) this.m));
    }

    public static <T> f<T> a() {
        return (f<T>) l;
    }
}
