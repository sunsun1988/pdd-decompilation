package com.xunmeng.pinduoduo.arch.foundation.internal;

import com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable;
import com.xunmeng.pinduoduo.arch.foundation.internal.ac;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class ac {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a<T> extends Valuable<T> {
        private final AtomicReference<b<T>> o = new AtomicReference<>(b.d());
        private final CountDownLatch p = new CountDownLatch(1);
        private final a<T>.C0463a q;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.arch.foundation.internal.ac$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0463a {

            /* renamed from: a  reason: collision with root package name */
            final Valuable.a f8294a;
            final AtomicInteger b = new AtomicInteger(1);
            final ConcurrentLinkedQueue<c> c;

            void e(b<T> bVar, boolean z) {
                int i;
                do {
                    i = 0;
                    while (true) {
                        c poll = this.c.poll();
                        if (poll != null) {
                            if (a.this.k()) {
                                bVar = null;
                            }
                            poll.c(bVar, this.f8294a, z);
                            i--;
                        }
                    }
                } while (this.b.addAndGet(i) != 0);
            }

            C0463a(Valuable.a aVar) {
                ConcurrentLinkedQueue<c> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                this.c = concurrentLinkedQueue;
                this.f8294a = aVar;
                concurrentLinkedQueue.offer(c.f8296a);
            }

            void f(com.xunmeng.pinduoduo.arch.foundation.a.a<? super T> aVar, Valuable.a aVar2, com.xunmeng.pinduoduo.arch.foundation.a.a<? super Exception> aVar3, Valuable.a aVar4, AtomicReference<b<T>> atomicReference) {
                if (aVar != null) {
                    new c(true, aVar, aVar2).b(this.c, this.b, this.f8294a, atomicReference);
                }
                if (aVar3 != null) {
                    new c(false, aVar3, aVar4).b(this.c, this.b, this.f8294a, atomicReference);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static class b<T> {

            /* renamed from: a  reason: collision with root package name */
            static final b<?> f8295a = new b<>(null, new Exception("Placeholder!"));
            final T b;
            final Exception c;

            boolean e() {
                if (this.c == null) {
                    return true;
                }
                return false;
            }

            public Object f() {
                Exception exc = this.c;
                if (exc == null) {
                    return this.b;
                }
                return exc;
            }

            b(T t, Exception exc) {
                this.b = t;
                this.c = exc;
            }

            static <T> b<T> d() {
                return (b<T>) f8295a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a  reason: collision with root package name */
            static final c f8296a = new c(false, null, null);
            private final boolean g;
            private final com.xunmeng.pinduoduo.arch.foundation.a.a h;
            private final Valuable.a i;

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: j */
            public /* synthetic */ void d(b bVar) {
                this.h.a(bVar.f());
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: k */
            public /* synthetic */ void e(b bVar) {
                this.h.a(bVar.f());
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: l */
            public /* synthetic */ void f(b bVar) {
                this.h.a(bVar.f());
            }

            /* JADX WARN: Multi-variable type inference failed */
            void c(final b<?> bVar, Valuable.a aVar, boolean z) {
                if (this.h != null && this.i != null) {
                    if (bVar == null) {
                        bVar = new b<>(null, new Valuable.ValuableException("Canceled"));
                    }
                    if (bVar.e() == this.g) {
                        if (z) {
                            if (!this.i.equals(com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a()) && !this.i.equals(aVar)) {
                                this.i.a(new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ae

                                    /* renamed from: a  reason: collision with root package name */
                                    private final ac.a.c f8298a;
                                    private final ac.a.b b;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        this.f8298a.f(this.b);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f8298a = this;
                                        this.b = bVar;
                                    }
                                });
                            } else {
                                this.h.a(bVar.f());
                            }
                        } else if (this.i == com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a()) {
                            aVar.a(new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.af

                                /* renamed from: a  reason: collision with root package name */
                                private final ac.a.c f8299a;
                                private final ac.a.b b;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f8299a.e(this.b);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f8299a = this;
                                    this.b = bVar;
                                }
                            });
                        } else {
                            this.i.a(new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ag

                                /* renamed from: a  reason: collision with root package name */
                                private final ac.a.c f8300a;
                                private final ac.a.b b;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f8300a.d(this.b);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f8300a = this;
                                    this.b = bVar;
                                }
                            });
                        }
                    }
                }
            }

            c(boolean z, com.xunmeng.pinduoduo.arch.foundation.a.a aVar, Valuable.a aVar2) {
                this.g = z;
                this.h = aVar;
                this.i = aVar2;
            }

            <T> void b(ConcurrentLinkedQueue<c> concurrentLinkedQueue, AtomicInteger atomicInteger, Valuable.a aVar, AtomicReference<b<T>> atomicReference) {
                if (atomicInteger.getAndIncrement() > 0) {
                    concurrentLinkedQueue.offer(this);
                    return;
                }
                atomicInteger.decrementAndGet();
                c(atomicReference.get(), aVar, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r */
        public /* synthetic */ void n(Callable callable) {
            T t = null;
            try {
                t = callable.call();
                e = null;
            } catch (Exception e) {
                e = e;
            }
            m(t, e, true);
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable, com.xunmeng.pinduoduo.arch.foundation.a.e
        public T get() throws Valuable.ValuableException {
            boolean z = false;
            while (true) {
                try {
                    this.p.await();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            b<T> bVar = this.o.get();
            if (bVar != null) {
                if (!bVar.e()) {
                    if (bVar.c instanceof Valuable.ValuableException) {
                        throw ((Valuable.ValuableException) bVar.c);
                    }
                    throw new Valuable.ValuableException(bVar.c);
                }
                return bVar.b;
            }
            throw new Valuable.ValuableException("Canceled");
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable
        public Valuable.a i() {
            return this.q.f8294a;
        }

        public boolean k() {
            if (this.o.get() == null) {
                return true;
            }
            return false;
        }

        Valuable<T> l(com.xunmeng.pinduoduo.arch.foundation.a.a<? super T> aVar, Valuable.a aVar2, com.xunmeng.pinduoduo.arch.foundation.a.a<? super Exception> aVar3, Valuable.a aVar4) {
            this.q.f(aVar, aVar2, aVar3, aVar4, this.o);
            return this;
        }

        void m(T t, Exception exc, boolean z) {
            b<T> bVar = new b<>(t, exc);
            if (this.o.compareAndSet(b.d(), bVar)) {
                this.p.countDown();
                this.q.e(bVar, z);
            }
        }

        public a(final Callable<T> callable, Valuable.a aVar, Valuable<?> valuable) {
            this.q = new C0463a(ac.a(valuable, aVar));
            if (callable != null) {
                aVar.a(new Runnable(this, callable) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ad

                    /* renamed from: a  reason: collision with root package name */
                    private final ac.a f8297a;
                    private final Callable b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8297a.n(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8297a = this;
                        this.b = callable;
                    }
                });
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b<T> extends a<T> {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: q */
        public /* synthetic */ void o(Exception exc) {
            m(null, exc, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r */
        public /* synthetic */ void p(Object obj) {
            m(obj, null, true);
        }

        public b(Valuable<T> valuable) {
            super(null, valuable.i(), null);
            ((a) valuable).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ah
                private final ac.b b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.p(obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a(), new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ai
                private final ac.b b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.o((Exception) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a());
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class c<T, R> extends a<R> {
        private WeakReference<Valuable<T>> q;

        public c(Valuable<T> valuable, final com.xunmeng.pinduoduo.arch.foundation.a.b<? super T, ? extends R> bVar, Valuable.a aVar) {
            super(null, aVar, valuable);
            this.q = new WeakReference<>(valuable);
            ((a) valuable).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.aj
                private final ac.c b;
                private final com.xunmeng.pinduoduo.arch.foundation.a.b c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.o(this.c, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = bVar;
                }
            }, aVar, new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.ak
                private final ac.c b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.p((Exception) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r */
        public /* synthetic */ void p(Exception exc) {
            m(null, exc, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: s */
        public /* synthetic */ void o(com.xunmeng.pinduoduo.arch.foundation.a.b bVar, Object obj) {
            if (k()) {
                return;
            }
            try {
                m(bVar.apply(obj), null, true);
            } catch (Exception e) {
                m(null, e, true);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class d<T> extends a<T> {
        private WeakReference<Valuable<T>> q;

        public d(Valuable<T> valuable, final com.xunmeng.pinduoduo.arch.foundation.a.b<? super Exception, ? extends T> bVar, Valuable.a aVar) {
            super(null, aVar, valuable);
            this.q = new WeakReference<>(valuable);
            ((a) valuable).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.al
                private final ac.d b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.o(obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a(), new com.xunmeng.pinduoduo.arch.foundation.a.a(this, bVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.am
                private final ac.d b;
                private final com.xunmeng.pinduoduo.arch.foundation.a.b c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.p(this.c, (Exception) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = bVar;
                }
            }, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: s */
        public /* synthetic */ void o(Object obj) {
            m(obj, null, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r */
        public /* synthetic */ void p(com.xunmeng.pinduoduo.arch.foundation.a.b bVar, Exception exc) {
            if (k()) {
                return;
            }
            try {
                m(com.xunmeng.pinduoduo.arch.foundation.b.e.b(bVar.apply(exc), "onErrorResume returns null"), null, true);
            } catch (Exception e) {
                m(null, e, true);
            }
        }
    }

    static Valuable.a a(Valuable<?> valuable, Valuable.a aVar) {
        if (aVar.equals(com.xunmeng.pinduoduo.arch.foundation.concurrent.d.a())) {
            if (valuable != null) {
                return valuable.i();
            }
            throw new AssertionError();
        }
        return aVar;
    }
}
