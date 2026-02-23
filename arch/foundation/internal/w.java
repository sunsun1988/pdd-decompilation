package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.os.Handler;
import com.google.gson.Gson;
import com.xunmeng.pinduoduo.arch.foundation.Environment;
import com.xunmeng.pinduoduo.arch.foundation.e;
import com.xunmeng.pinduoduo.arch.foundation.internal.a.a;
import java.io.IOException;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class w implements com.xunmeng.pinduoduo.arch.foundation.e {
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> g;
    private final a<OkHttpClient> h;
    private final a<Gson> i;
    private final a.C0461a.C0462a j;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a<T> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T> f8326a;
        final C0465a<com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T>> b;
        Runnable c;
        T d;
        com.xunmeng.pinduoduo.arch.foundation.a.c<T, T> e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.arch.foundation.internal.w$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0465a<T> {
            private final WeakHashMap<T, C0465a<T>> c = new WeakHashMap<>();

            T a(T t) {
                synchronized (this.c) {
                    this.c.put(t, this);
                }
                return t;
            }

            void b(com.xunmeng.pinduoduo.arch.foundation.a.a<T> aVar) {
                synchronized (this.c) {
                    for (T t : this.c.keySet()) {
                        aVar.a(t);
                    }
                }
            }

            C0465a() {
            }
        }

        synchronized void f(final T t) {
            this.d = t;
            this.b.b(new com.xunmeng.pinduoduo.arch.foundation.a.a(t) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.aa
                private final Object b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c) obj).c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = t;
                }
            });
        }

        synchronized com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T> g(com.xunmeng.pinduoduo.arch.foundation.a.c<T, T> cVar) {
            if (cVar == null) {
                return this.f8326a;
            }
            com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T> cVar2 = new com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<>(cVar, this.e);
            T t = this.d;
            if (t != null) {
                cVar2.c(t);
            }
            return this.b.a(cVar2);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
            this.c = null;
        }

        a(Callable<T> callable) {
            com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T> cVar = new com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<>(com.xunmeng.pinduoduo.arch.foundation.b.a.a(), com.xunmeng.pinduoduo.arch.foundation.b.a.a());
            this.f8326a = cVar;
            C0465a<com.xunmeng.pinduoduo.arch.foundation.internal.b.a.c<T>> c0465a = new C0465a<>();
            this.b = c0465a;
            this.e = com.xunmeng.pinduoduo.arch.foundation.b.a.a();
            this.c = new com.xunmeng.pinduoduo.arch.foundation.internal.b.a.b<T>(callable) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.w.a.1
                @Override // com.xunmeng.pinduoduo.arch.foundation.internal.b.a.b
                protected void b(T t) {
                    a.this.f(t);
                }
            };
            c0465a.a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b implements okhttp3.z {
        @Override // okhttp3.z
        public okhttp3.ah b(z.a aVar) throws IOException {
            try {
                return aVar.b(aVar.a());
            } catch (SecurityException e) {
                throw new IOException(e);
            }
        }

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ OkHttpClient l() throws Exception {
        return new OkHttpClient.a().P(15L, TimeUnit.SECONDS).Q(15L, TimeUnit.SECONDS).R(15L, TimeUnit.SECONDS).aj(new b()).ao();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.e
    public com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> a(com.xunmeng.pinduoduo.arch.foundation.a.c<Gson, Gson> cVar) {
        return this.i.g(cVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.e
    public e.a d() {
        return this.j.a();
    }

    public w(com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.b> eVar, com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.a> eVar2, Environment environment) {
        a<OkHttpClient> aVar = new a<>(x.f8328a);
        this.h = aVar;
        a<Gson> aVar2 = new a<>(y.f8329a);
        this.i = aVar2;
        this.j = new a.C0461a.C0462a(eVar, eVar2, environment, aVar2.g(com.xunmeng.pinduoduo.arch.foundation.internal.a.a.d()));
        com.xunmeng.pinduoduo.arch.foundation.concurrent.d.c().b().execute(aVar);
        com.xunmeng.pinduoduo.arch.foundation.concurrent.d.c().b().execute(aVar2);
        this.g = com.xunmeng.pinduoduo.arch.foundation.b.a.b(z.f8330a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Gson k() {
        return com.xunmeng.pinduoduo.arch.foundation.internal.b.a.b().i();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.e
    public Handler c() {
        return com.xunmeng.pinduoduo.arch.foundation.concurrent.d.d();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.e
    public com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> b() {
        return this.g;
    }
}
