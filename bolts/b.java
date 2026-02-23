package com.xunmeng.pinduoduo.bolts;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class b<TResult> {

    /* renamed from: a  reason: collision with root package name */
    final ThreadBiz f8854a;
    public h<TResult> b;
    public a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private AtomicInteger f;
        private e g;
        private d h;
        private Object i = new Object();

        void a() {
            this.f.incrementAndGet();
        }

        void b() {
            this.f.decrementAndGet();
        }

        c c() {
            return this.g.b();
        }

        boolean d() {
            if (this.f.get() == 0) {
                return true;
            }
            return false;
        }

        void e() {
            d dVar;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ok", "0");
            synchronized (this.i) {
                if (d() && (dVar = this.h) != null) {
                    dVar.close();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ol", "0");
                }
            }
            this.g.c();
        }

        a(e eVar, AtomicInteger atomicInteger) {
            this.g = eVar;
            this.f = atomicInteger;
        }
    }

    public static b<Void> e(ThreadBiz threadBiz) {
        return d(threadBiz, null);
    }

    public static <TResult> b<TResult> d(ThreadBiz threadBiz, TResult tresult) {
        return new b<>(threadBiz, tresult);
    }

    public static <TResult> b<TResult> f(ThreadBiz threadBiz, String str, final Callable<TResult> callable) {
        final b<TResult> bVar = new b<>(threadBiz);
        bVar.c.a();
        bVar.b = h.k(threadBiz, str, new Callable<TResult>() { // from class: com.xunmeng.pinduoduo.bolts.b.1
            @Override // java.util.concurrent.Callable
            public TResult call() throws Exception {
                try {
                    return (TResult) callable.call();
                } finally {
                    bVar.c.b();
                }
            }
        }, com.xunmeng.pinduoduo.bolts.a.f8853a, bVar.c.c());
        return bVar;
    }

    private static <TResult, TContinueResult> f<TResult, TContinueResult> m(final j<TResult, TContinueResult> jVar, final b<TResult> bVar, final Callable<Boolean> callable) {
        return new f<TResult, TContinueResult>() { // from class: com.xunmeng.pinduoduo.bolts.b.2
            @Override // com.xunmeng.pinduoduo.bolts.f
            public TContinueResult d(h<TResult> hVar) throws Exception {
                try {
                    Callable callable2 = callable;
                    if (callable2 != null && !((Boolean) callable2.call()).booleanValue()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072NP", "0");
                        bVar.j();
                        throw new CancellationException();
                    }
                    return (TContinueResult) jVar.a(bVar);
                } finally {
                    bVar.c.b();
                }
            }
        };
    }

    public <TContinueResult> b<TContinueResult> g(String str, j<TResult, TContinueResult> jVar) {
        return new b<>((h<TContinueResult>) this.b.m(str, m(jVar, this, null), com.xunmeng.pinduoduo.bolts.a.c, this.c.c()), this.c);
    }

    public <TContinueResult> b<TContinueResult> h(String str, j<TResult, TContinueResult> jVar, Callable<Boolean> callable) {
        return new b<>((h<TContinueResult>) this.b.m(str, m(jVar, this, callable), com.xunmeng.pinduoduo.bolts.a.c, this.c.c()), this.c);
    }

    public <TContinueResult> b<TContinueResult> i(String str, j<TResult, TContinueResult> jVar) {
        return new b<>((h<TContinueResult>) this.b.m(str, m(jVar, this, null), com.xunmeng.pinduoduo.bolts.a.f8853a, this.c.c()), this.c);
    }

    public void j() {
        this.c.e();
    }

    public boolean k() {
        return this.b.g();
    }

    public TResult l() {
        return this.b.h();
    }

    private b(h<TResult> hVar, a aVar) {
        this.f8854a = hVar.d;
        this.b = hVar;
        aVar.a();
        this.c = aVar;
    }

    private b(ThreadBiz threadBiz) {
        this.f8854a = threadBiz;
        this.c = new a(new e(), new AtomicInteger(0));
    }

    private b(ThreadBiz threadBiz, TResult tresult) {
        this.f8854a = threadBiz;
        this.b = h.j(threadBiz, tresult);
        this.c = new a(new e(), new AtomicInteger(0));
    }
}
