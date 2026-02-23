package com.xunmeng.pinduoduo.arch.foundation.concurrent;

import com.xunmeng.pinduoduo.arch.foundation.internal.ac;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class Valuable<T> implements com.xunmeng.pinduoduo.arch.foundation.a.e<T> {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a(Runnable runnable);

        Executor b();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
    public abstract T get() throws ValuableException;

    public abstract a i();

    public final <R> Valuable<R> d(com.xunmeng.pinduoduo.arch.foundation.a.b<? super T, ? extends R> bVar, a aVar) {
        return new ac.c(this, (com.xunmeng.pinduoduo.arch.foundation.a.b) com.xunmeng.pinduoduo.arch.foundation.b.e.a(bVar), (a) com.xunmeng.pinduoduo.arch.foundation.b.e.a(aVar));
    }

    public final Valuable<T> e(final T t) {
        return f(new com.xunmeng.pinduoduo.arch.foundation.a.b(t) { // from class: com.xunmeng.pinduoduo.arch.foundation.concurrent.a

            /* renamed from: a  reason: collision with root package name */
            private final Object f8280a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object l;
                l = Valuable.l(this.f8280a, (Exception) obj);
                return l;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8280a = t;
            }
        });
    }

    public final Valuable<T> g(com.xunmeng.pinduoduo.arch.foundation.a.b<? super Exception, ? extends T> bVar, a aVar) {
        return new ac.d(this, (com.xunmeng.pinduoduo.arch.foundation.a.b) com.xunmeng.pinduoduo.arch.foundation.b.e.a(bVar), (a) com.xunmeng.pinduoduo.arch.foundation.b.e.a(aVar));
    }

    public final Valuable<T> h() {
        if (this instanceof ac.b) {
            return this;
        }
        return new ac.b(this);
    }

    public static <R> Valuable<R> a(Callable<R> callable) {
        return b(callable, d.c());
    }

    public static <R> Valuable<R> b(Callable<R> callable, a aVar) {
        return k((Callable) com.xunmeng.pinduoduo.arch.foundation.b.e.a(callable), aVar);
    }

    private static <R> Valuable<R> k(Callable<R> callable, a aVar) {
        if (aVar != d.a()) {
            return new ac.a(callable, (a) com.xunmeng.pinduoduo.arch.foundation.b.e.a(aVar), null);
        }
        throw new IllegalArgumentException("Can't use Schedulers.upStream() to create a top Valuable.");
    }

    public final <R> Valuable<R> c(com.xunmeng.pinduoduo.arch.foundation.a.b<? super T, ? extends R> bVar) {
        return d(bVar, d.a());
    }

    public final Valuable<T> f(com.xunmeng.pinduoduo.arch.foundation.a.b<? super Exception, ? extends T> bVar) {
        return g(bVar, d.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object l(Object obj, Exception exc) throws Exception {
        return obj;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ValuableException extends RuntimeException {
        public ValuableException(String str) {
            super(str);
        }

        public ValuableException(Throwable th) {
            super(th);
        }
    }
}
