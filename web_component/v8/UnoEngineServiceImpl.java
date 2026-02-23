package com.xunmeng.pinduoduo.web_component.v8;

import android.os.SystemClock;
import android.util.Log;
import com.aimi.android.common.util.k;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.jsengine.JSEngine;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.engine.UnoEngineService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UnoEngineServiceImpl implements UnoEngineService {
    private volatile boolean firstInitV8 = true;
    private volatile boolean hasLoadV8;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadV8InSingleThread */
    public synchronized void bridge$lambda$0$UnoEngineServiceImpl() {
        ThreadPool.getInstance().singleTask(ThreadBiz.Uno, "UnoEngineServiceImpl#loadV8InSingleThread", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web_component.v8.d

            /* renamed from: a  reason: collision with root package name */
            private final UnoEngineServiceImpl f26154a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26154a.bridge$lambda$1$UnoEngineServiceImpl();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26154a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: syncLoadV8So */
    public synchronized void bridge$lambda$1$UnoEngineServiceImpl() {
        int i;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_uno_v8_engine_4770", false)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000769g", "0");
        } else if (this.hasLoadV8) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000769R", "0");
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.hasLoadV8 = com.xunmeng.almighty.v8.a.a.a(e.f26155a);
            if (this.hasLoadV8) {
                i = 10;
            } else {
                i = 11;
            }
            f.b(i);
            if (this.hasLoadV8) {
                f.a(1, SystemClock.elapsedRealtime() - elapsedRealtime);
            }
            PLog.logI("Uno.UnoEngineServiceImpl", "loadV8: " + this.hasLoadV8, "0");
        }
    }

    private void invokeCallback(final com.xunmeng.pinduoduo.web.engine.b bVar, final com.xunmeng.pinduoduo.web.engine.a aVar, boolean z) {
        if (bVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000768C", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000769e\u0005\u0007%s\u0005\u0007%b", "0", aVar, Boolean.valueOf(z));
        if (z) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("UnoEngineServiceImpl#invokeCallback", new Runnable(bVar, aVar) { // from class: com.xunmeng.pinduoduo.web_component.v8.b

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.web.engine.b f26152a;
                private final com.xunmeng.pinduoduo.web.engine.a b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26152a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26152a = bVar;
                    this.b = aVar;
                }
            });
        } else {
            bVar.a(aVar);
        }
    }

    private void uploadV8CreateTime(long j) {
        if (this.firstInitV8) {
            this.firstInitV8 = false;
            f.a(3, j);
            return;
        }
        f.a(2, j);
    }

    @Override // com.xunmeng.pinduoduo.web.engine.UnoEngineService
    public com.xunmeng.pinduoduo.web.engine.a createUnoV8Engine() {
        int i;
        try {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_uno_v8_engine_4770", false)) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u0007683", "0");
                return null;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!this.hasLoadV8) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000768y", "0");
                bridge$lambda$0$UnoEngineServiceImpl();
                return null;
            }
            SystemClock.elapsedRealtime();
            JSEngine b = com.xunmeng.almighty.v8.c.b();
            if (b != null) {
                i = 100;
            } else {
                i = 101;
            }
            f.b(i);
            if (b == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000768z", "0");
                return null;
            }
            uploadV8CreateTime(SystemClock.elapsedRealtime() - elapsedRealtime);
            return new com.xunmeng.pinduoduo.web.engine.a(b);
        } catch (Throwable th) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000768A\u0005\u0007%s", "0", Log.getStackTraceString(th));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createUnoV8EngineAsync$0$UnoEngineServiceImpl(com.xunmeng.pinduoduo.web.engine.b bVar, boolean z) {
        int i;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            bridge$lambda$1$UnoEngineServiceImpl();
            if (!this.hasLoadV8) {
                invokeCallback(bVar, null, z);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000769T", "0");
                return;
            }
            SystemClock.elapsedRealtime();
            JSEngine b = com.xunmeng.almighty.v8.c.b();
            if (b != null) {
                i = 100;
            } else {
                i = 101;
            }
            f.b(i);
            if (b == null) {
                invokeCallback(bVar, null, z);
                PLog.logE(com.pushsdk.a.d, "\u0005\u00076ay", "0");
                return;
            }
            uploadV8CreateTime(SystemClock.elapsedRealtime() - elapsedRealtime);
            invokeCallback(bVar, new com.xunmeng.pinduoduo.web.engine.a(b), z);
        } catch (Throwable th) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00076az\u0005\u0007%s", "0", Log.getStackTraceString(th));
            invokeCallback(bVar, null, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$syncLoadV8So$2$UnoEngineServiceImpl(String str) {
        k.p(NewBaseApplication.getContext(), str);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.web.engine.UnoEngineService
    public void createUnoV8EngineAsync(final com.xunmeng.pinduoduo.web.engine.b bVar, final boolean z) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "UnoEngineServiceImpl.createUnoV8EngineAsync", new Runnable(this, bVar, z) { // from class: com.xunmeng.pinduoduo.web_component.v8.a

            /* renamed from: a  reason: collision with root package name */
            private final UnoEngineServiceImpl f26151a;
            private final com.xunmeng.pinduoduo.web.engine.b b;
            private final boolean c;

            @Override // java.lang.Runnable
            public void run() {
                this.f26151a.lambda$createUnoV8EngineAsync$0$UnoEngineServiceImpl(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26151a = this;
                this.b = bVar;
                this.c = z;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.web.engine.UnoEngineService
    public void idleLoadV8() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("UnoEngineServiceImpl#idleLoadV8", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web_component.v8.c

            /* renamed from: a  reason: collision with root package name */
            private final UnoEngineServiceImpl f26153a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26153a.bridge$lambda$0$UnoEngineServiceImpl();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26153a = this;
            }
        }, 5000L);
    }
}
