package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.core.log.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class e implements PddExecutor, q {

    /* renamed from: a  reason: collision with root package name */
    protected final AtomicInteger f22826a = new AtomicInteger(0);

    public abstract int h();

    @Override // com.xunmeng.pinduoduo.threadpool.q
    @Deprecated
    public void d(Thread thread, as asVar) {
        this.f22826a.incrementAndGet();
        b(thread, asVar);
        asVar.n().s();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.q
    @Deprecated
    public void e(Thread thread, as asVar, long j) {
        c(thread, asVar, j);
        asVar.n().t();
        try {
            au.b().f(asVar.n());
        } catch (Throwable th) {
            Logger.e("TP.Base", "afterExecute", th);
        }
        this.f22826a.decrementAndGet();
    }

    public void f(Thread thread, com.xunmeng.pinduoduo.threadpool.v2.g gVar) {
        bb.n(thread.getId(), gVar.l, gVar.getSubName());
    }

    @Deprecated
    protected void c(Thread thread, as asVar, long j) {
    }

    @Deprecated
    public boolean i(ThreadBiz threadBiz, String str, ab abVar) {
        return false;
    }

    @Deprecated
    protected void b(Thread thread, as asVar) {
    }

    public void g(com.xunmeng.pinduoduo.threadpool.v2.g gVar) {
    }
}
