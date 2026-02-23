package com.xunmeng.pinduoduo.bolts;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.PddExecutor;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g implements PddExecutor {

    /* renamed from: a  reason: collision with root package name */
    private ThreadLocal<Integer> f8857a = new ThreadLocal<>();

    private int b() {
        Integer num = this.f8857a.get();
        if (num == null) {
            num = 0;
        }
        int b = p.b(num) + 1;
        this.f8857a.set(Integer.valueOf(b));
        return b;
    }

    private int c() {
        Integer num = this.f8857a.get();
        if (num == null) {
            num = 0;
        }
        int b = p.b(num) - 1;
        if (b == 0) {
            this.f8857a.remove();
        } else {
            this.f8857a.set(Integer.valueOf(b));
        }
        return b;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public Future<?> submit(ThreadBiz threadBiz, String str, Runnable runnable) {
        throw new IllegalStateException("ImmediateExecutor cannot submit task");
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public <V> Future<V> submit(ThreadBiz threadBiz, String str, Callable<V> callable) {
        throw new IllegalStateException("ImmediateExecutor cannot submit task");
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void execute(ThreadBiz threadBiz, String str, Runnable runnable) {
        try {
            if (b() <= 15) {
                runnable.run();
            } else {
                a.f8853a.execute(threadBiz, str, runnable);
            }
        } finally {
            c();
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void prestartCoreThreads(int i) {
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public int getLargestPoolSize() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public boolean isShutdown() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void shutdown() {
    }
}
