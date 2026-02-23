package com.xunmeng.pinduoduo.apm.common;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.FinalizeWatcher;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FinalizeWatcher {
    private static volatile FinalizeWatcher e;

    /* renamed from: a  reason: collision with root package name */
    public ReferenceQueue<Object> f6527a = new ReferenceQueue<>();
    public Map<PhantomReference, a> b = new HashMap();
    public boolean c;
    private boolean f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.FinalizeWatcher$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                synchronized (FinalizeWatcher.this.b) {
                    if (FinalizeWatcher.this.b.isEmpty()) {
                        try {
                            b.d("FinalizeWatcher", "finalizeCallbacks is empty, wait.");
                            FinalizeWatcher.this.b.wait();
                        } catch (InterruptedException e) {
                            b.e("FinalizeWatcher", "InterruptedException 1", e);
                        }
                    }
                }
                b.d("FinalizeWatcher", "finalizeCallbacks not empty, watch referenceQueue.");
                try {
                    PhantomReference phantomReference = (PhantomReference) FinalizeWatcher.this.f6527a.remove();
                    synchronized (FinalizeWatcher.this.b) {
                        final a remove = FinalizeWatcher.this.b.remove(phantomReference);
                        b.d("FinalizeWatcher", "referenceQueue.remove: " + phantomReference + " callback: " + remove);
                        if (remove != null) {
                            Runnable runnable = new Runnable(remove) { // from class: com.xunmeng.pinduoduo.apm.common.a

                                /* renamed from: a  reason: collision with root package name */
                                private final FinalizeWatcher.a f6529a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    FinalizeWatcher.AnonymousClass1.b(this.f6529a);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f6529a = remove;
                                }
                            };
                            if (FinalizeWatcher.this.c) {
                                PapmThreadPool.b().c(runnable);
                            } else {
                                runnable.run();
                            }
                        }
                    }
                } catch (InterruptedException e2) {
                    b.e("FinalizeWatcher", "InterruptedException 2", e2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void b(a aVar) {
            try {
                aVar.a();
            } catch (Throwable th) {
                b.e("FinalizeWatcher", "onFinalize error.", th);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    static native void applyFreeFunction(long j, long j2);

    private FinalizeWatcher() {
        this.f = false;
        this.c = false;
        try {
            aa.a("papmCommon");
            this.f = true;
            b.d("FinalizeWatcher", "papmCommon so load success.");
            com.xunmeng.pinduoduo.apm.common.b.g o = c.h().o();
            if (o != null) {
                this.c = o.G();
            }
        } catch (Throwable th) {
            b.e("FinalizeWatcher", "FinalizeWatcher init error.", th);
        }
        i();
    }

    private static FinalizeWatcher g() {
        FinalizeWatcher finalizeWatcher;
        if (e != null) {
            return e;
        }
        synchronized (FinalizeWatcher.class) {
            if (e == null) {
                e = new FinalizeWatcher();
            }
            finalizeWatcher = e;
        }
        return finalizeWatcher;
    }

    private void h(Object obj, a aVar) {
        PhantomReference phantomReference = new PhantomReference(obj, this.f6527a);
        synchronized (this.b) {
            l.I(this.b, phantomReference, aVar);
            this.b.notify();
            b.d("FinalizeWatcher", "watchObject: obj: " + obj + " callback: " + aVar);
        }
    }

    public static void d(Object obj, a aVar) {
        g().h(obj, aVar);
    }

    private void i() {
        ThreadPool.getInstance().getSmartExecutor(SubThreadBiz.AutoCleaner).execute("FinalizeWatcher#startWatchThread", new AnonymousClass1());
    }
}
