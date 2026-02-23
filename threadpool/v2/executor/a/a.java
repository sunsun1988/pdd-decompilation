package com.xunmeng.pinduoduo.threadpool.v2.executor.a;

import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.aw;
import com.xunmeng.pinduoduo.threadpool.v2.e;
import com.xunmeng.pinduoduo.threadpool.v2.g;
import com.xunmeng.pinduoduo.threadpool.y;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends com.xunmeng.pinduoduo.threadpool.v2.executor.a {
    final ThreadBiz l;
    final SubThreadBiz m;
    public AtomicInteger n;
    private final ThreadType p;

    public a(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2) {
        super(i, i2, 30L);
        String name;
        this.n = new AtomicInteger(0);
        e eVar = this.j;
        if (subThreadBiz == null) {
            name = com.pushsdk.a.d;
        } else {
            name = subThreadBiz.getName();
        }
        eVar.setThreadFactory(new y(threadBiz, name));
        this.l = threadBiz;
        this.m = subThreadBiz;
        this.p = ThreadType.BizThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.executor.a, com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void execute(ThreadBiz threadBiz, String str, Runnable runnable) {
        if (this.j.isShutdown()) {
            this.n.incrementAndGet();
            if (!aw.f22816a) {
                throw new IllegalStateException("You can not execute after executor is shutdown.");
            }
        }
        if (this.l != threadBiz && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        this.j.execute(com.xunmeng.pinduoduo.threadpool.v2.b.b(threadBiz, str, runnable, this.p));
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.executor.a, com.xunmeng.pinduoduo.threadpool.PddExecutor
    public boolean isShutdown() {
        return this.j.isShutdown();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.executor.a, com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void shutdown() {
        this.j.shutdown();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.executor.a, com.xunmeng.pinduoduo.threadpool.PddExecutor
    public Future<?> submit(ThreadBiz threadBiz, String str, Runnable runnable) {
        if (this.j.isShutdown()) {
            this.n.incrementAndGet();
            if (!aw.f22816a) {
                throw new IllegalStateException("You can not execute after executor is shutdown.");
            }
        }
        if (this.l != threadBiz && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        com.xunmeng.pinduoduo.threadpool.v2.a aVar = new com.xunmeng.pinduoduo.threadpool.v2.a(threadBiz, str, runnable, this.p);
        this.j.execute(aVar);
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.executor.a, com.xunmeng.pinduoduo.threadpool.PddExecutor
    public <V> Future<V> submit(ThreadBiz threadBiz, String str, Callable<V> callable) {
        if (this.j.isShutdown()) {
            this.n.incrementAndGet();
            if (!aw.f22816a) {
                throw new IllegalStateException("You can not execute after executor is shutdown.");
            }
        }
        if (this.l != threadBiz && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        com.xunmeng.pinduoduo.threadpool.v2.a aVar = new com.xunmeng.pinduoduo.threadpool.v2.a(threadBiz, str, callable, this.p);
        this.j.execute(aVar);
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.e, com.xunmeng.pinduoduo.threadpool.q
    public void g(g gVar) {
        super.g(gVar);
        if (gVar instanceof com.xunmeng.pinduoduo.threadpool.v2.b) {
            ((com.xunmeng.pinduoduo.threadpool.v2.b) gVar).m();
        }
    }

    public void o() {
        k();
    }
}
