package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l implements t {

    /* renamed from: a  reason: collision with root package name */
    static final ConcurrentHashMap<ThreadBiz, PddHandler> f22830a = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, PddHandler> b = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, Handler> c = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, Handler> d = new ConcurrentHashMap<>();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        static final Looper f22831a = new C0899a().f22832a.getLooper();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.threadpool.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0899a {

            /* renamed from: a  reason: collision with root package name */
            final HandlerThread f22832a;

            C0899a() {
                HandlerThread handlerThread = new HandlerThread(ThreadBiz.Reserved.getShortName() + "#HT");
                this.f22832a = handlerThread;
                handlerThread.start();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler e(ThreadBiz threadBiz, Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandler(threadBiz, looper, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler f(ThreadBiz threadBiz, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandler(threadBiz, a.f22831a, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public Handler g(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandler.c(looper, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public Handler h(ThreadBiz threadBiz, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandler.c(a.f22831a, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler i(ThreadBiz threadBiz) {
        ConcurrentHashMap<ThreadBiz, PddHandler> concurrentHashMap = b;
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        if (pddHandler == null) {
            concurrentHashMap.putIfAbsent(threadBiz, new PddHandler(threadBiz, Looper.getMainLooper()));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        }
        return pddHandler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler j(ThreadBiz threadBiz) {
        ConcurrentHashMap<ThreadBiz, PddHandler> concurrentHashMap = f22830a;
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        if (pddHandler == null) {
            concurrentHashMap.putIfAbsent(threadBiz, new PddHandler(threadBiz, a.f22831a));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        }
        return pddHandler;
    }
}
