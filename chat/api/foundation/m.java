package com.xunmeng.pinduoduo.chat.api.foundation;

import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a<T> {
        private T i;

        public static <T> a<T> a(T t) {
            return new a<>(t);
        }

        public boolean e() {
            T t = this.i;
            if (t != null && !(t instanceof com.google.gson.j)) {
                return false;
            }
            return true;
        }

        public a(T t) {
            this.i = t;
        }

        public T c(T t) {
            if (d()) {
                return this.i;
            }
            return t;
        }

        public boolean d() {
            if (e()) {
                return false;
            }
            T t = this.i;
            if ((t instanceof String) && TextUtils.isEmpty((String) t)) {
                return false;
            }
            return true;
        }

        public void f(c<T> cVar) {
            if (d()) {
                cVar.accept(this.i);
            }
        }

        public <R> a<R> g(com.xunmeng.pinduoduo.arch.foundation.a.c<T, ? extends R> cVar) {
            R r;
            if (d()) {
                r = cVar.apply(this.i);
            } else {
                r = null;
            }
            return new a<>(r);
        }

        public <R> b<R> h(com.xunmeng.pinduoduo.chat.api.foundation.b<T, R> bVar) {
            Collection<R> collection;
            if (d()) {
                collection = bVar.a(this.i);
            } else {
                collection = null;
            }
            return new b<>(collection);
        }

        public T b() {
            return this.i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b<T> extends a<Collection<T>> {
        public static <T> b<T> i(Collection<T> collection) {
            return new b<>(collection);
        }

        public <R> b<R> n(com.xunmeng.pinduoduo.arch.foundation.a.c<T, ? extends R> cVar) {
            ArrayList arrayList = new ArrayList();
            if (!e()) {
                for (T t : b()) {
                    R apply = cVar.apply(t);
                    if (apply != null) {
                        arrayList.add(apply);
                    }
                }
            }
            return new b<>(arrayList);
        }

        public b<T> o(com.xunmeng.pinduoduo.arch.foundation.a.d<T> dVar) {
            ArrayList arrayList = new ArrayList();
            if (!e()) {
                for (T t : b()) {
                    if (dVar.test(t)) {
                        arrayList.add(t);
                    }
                }
            }
            return new b<>(arrayList);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.m.a
        /* renamed from: j */
        public Collection<T> b() {
            return (Collection) super.b();
        }

        public List<T> k() {
            if (e()) {
                return new ArrayList();
            }
            return new ArrayList(b());
        }

        public Set<T> l() {
            if (e()) {
                return new HashSet();
            }
            return new HashSet(b());
        }

        public void m(c<T> cVar) {
            if (d()) {
                for (T t : b()) {
                    if (t != null) {
                        cVar.accept(t);
                    }
                }
            }
        }

        public boolean p(com.xunmeng.pinduoduo.arch.foundation.a.d<T> dVar) {
            if (e()) {
                return false;
            }
            for (T t : b()) {
                if (!dVar.test(t)) {
                    return false;
                }
            }
            return true;
        }

        public b(Collection<T> collection) {
            super(collection);
        }
    }

    public static <T> void a(T t, c<T> cVar) {
        if (t != null) {
            cVar.accept(t);
        }
    }

    public static <T> void b(final T t, final c<T> cVar) {
        if (t == null) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cVar.accept(t);
        } else {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "Safe#invokeUI", new Runnable(cVar, t) { // from class: com.xunmeng.pinduoduo.chat.api.foundation.n

                /* renamed from: a  reason: collision with root package name */
                private final c f8966a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8966a.accept(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8966a = cVar;
                    this.b = t;
                }
            });
        }
    }
}
