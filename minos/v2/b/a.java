package com.xunmeng.pinduoduo.minos.v2.b;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.minos.v2.b;
import com.xunmeng.pinduoduo.minos.v2.b.a;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.minos.v2.b.a$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements b.InterfaceC0737b.a {
        final PddHandler b = HandlerBuilder.getMainHandler(ThreadBiz.BS);
        final b.InterfaceC0737b.a c = this;
        final /* synthetic */ com.xunmeng.pinduoduo.minos.v2.a d;

        AnonymousClass2(com.xunmeng.pinduoduo.minos.v2.a aVar) {
            this.d = aVar;
        }

        @Override // com.xunmeng.pinduoduo.minos.v2.b.InterfaceC0737b.a
        public void a(boolean z) {
            if (z) {
                this.b.removeCallbacksAndMessages(this);
                PddHandler pddHandler = this.b;
                final com.xunmeng.pinduoduo.minos.v2.a aVar = this.d;
                pddHandler.postDelayed("Minos#delayIdle", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.minos.v2.b.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a.AnonymousClass2 f18153a;
                    private final com.xunmeng.pinduoduo.minos.v2.a b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f18153a.f(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18153a = this;
                        this.b = aVar;
                    }
                }, this, 20000L);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.pinduoduo.minos.v2.a aVar) {
            if (!com.xunmeng.pinduoduo.minos.v2.b.a().b().a()) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000740Y", "0");
            aVar.a(0, null);
            this.b.post("Minos#removeForegroundListener", new Runnable(this) { // from class: com.xunmeng.pinduoduo.minos.v2.b.d

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f18154a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18154a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18154a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g() {
            com.xunmeng.pinduoduo.minos.v2.b.a().b().c(this.c);
        }
    }

    private void b(final com.xunmeng.pinduoduo.minos.v2.a<Void> aVar) {
        HandlerBuilder.getMainHandler(ThreadBiz.BS).post("Minos#addIdleHandler", new Runnable() { // from class: com.xunmeng.pinduoduo.minos.v2.b.a.1

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.minos.v2.b.a$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C07361 extends MainIdleTask {

                /* renamed from: a  reason: collision with root package name */
                final PddHandler f18151a;
                MainIdleTask b;

                C07361(ThreadBiz threadBiz, String str) {
                    super(threadBiz, str);
                    this.f18151a = HandlerBuilder.getMainHandler(ThreadBiz.BS);
                    this.b = this;
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000740v", "0");
                    aVar.a(0, null);
                    this.f18151a.post("Minos#removeIdleHandler", new Runnable(this) { // from class: com.xunmeng.pinduoduo.minos.v2.b.b

                        /* renamed from: a  reason: collision with root package name */
                        private final a.AnonymousClass1.C07361 f18152a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f18152a.d();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18152a = this;
                        }
                    });
                    return false;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void d() {
                    ThreadPool.getInstance().removeMainIdleHandler(this.b);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                ThreadPool.getInstance().addMainIdleHandler(new C07361(ThreadBiz.BS, "Minos#idleTask"));
            }
        });
    }

    private void c(com.xunmeng.pinduoduo.minos.v2.a<Void> aVar) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(aVar);
        com.xunmeng.pinduoduo.minos.v2.b.a().b().b(anonymousClass2);
        if (com.xunmeng.pinduoduo.minos.v2.b.a().b().a()) {
            anonymousClass2.a(true);
        }
    }

    public void a(com.xunmeng.pinduoduo.minos.v2.a<Void> aVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            b(aVar);
        } else {
            c(aVar);
        }
    }
}
