package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.PddHandlerImpl;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class s implements t {

    /* renamed from: a  reason: collision with root package name */
    static final ConcurrentHashMap<ThreadBiz, PddHandler> f22844a = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, PddHandler> b = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, Handler> c = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<ThreadBiz, Handler> d = new ConcurrentHashMap<>();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        static final Looper f22845a = new C0900a().f22846a.getLooper();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.threadpool.s$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0900a {

            /* renamed from: a  reason: collision with root package name */
            final HandlerThread f22846a;

            C0900a() {
                ah ahVar = new ah(ThreadBiz.Reserved, "HT");
                this.f22846a = ahVar;
                ahVar.start();
                bb.b = ahVar.getId();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler e(ThreadBiz threadBiz, Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandlerImpl(threadBiz, looper, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler f(ThreadBiz threadBiz, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandlerImpl(threadBiz, a.f22845a, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public Handler g(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandlerImpl.a(threadBiz, looper, str, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public Handler h(ThreadBiz threadBiz, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new PddHandlerImpl.a(threadBiz, a.f22845a, str, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler i(ThreadBiz threadBiz) {
        ConcurrentHashMap<ThreadBiz, PddHandler> concurrentHashMap = f22844a;
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        if (pddHandler == null) {
            concurrentHashMap.putIfAbsent(threadBiz, new PddHandlerImpl(threadBiz, Looper.getMainLooper()));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        }
        return pddHandler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.t
    public PddHandler j(ThreadBiz threadBiz) {
        ConcurrentHashMap<ThreadBiz, PddHandler> concurrentHashMap = b;
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        if (pddHandler == null) {
            concurrentHashMap.putIfAbsent(threadBiz, new PddHandlerImpl(threadBiz, a.f22845a));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        }
        return pddHandler;
    }

    s() {
    }
}
