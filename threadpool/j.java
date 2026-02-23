package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.pinduoduo.threadpool.SmartExecutor;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements PddExecutor, SmartExecutor {

    /* renamed from: a  reason: collision with root package name */
    long f22828a;
    final int b;
    final int c;
    final BlockingQueue<Runnable> d;
    private b f;
    private final ThreadBiz g;
    private final SubThreadBiz h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ThreadBiz threadBiz) {
        this(threadBiz, null, 12, 12);
    }

    private synchronized b i() {
        if (this.f == null) {
            b bVar = new b(this.b, this.c, this.f22828a, TimeUnit.SECONDS, this.d, Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardOldestPolicy());
            this.f = bVar;
            bVar.allowCoreThreadTimeOut(true);
        }
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized int getLargestPoolSize() {
        b bVar = this.f;
        if (bVar == null) {
            return 0;
        }
        return bVar.getLargestPoolSize();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized boolean isShutdown() {
        b bVar = this.f;
        if (bVar == null) {
            return true;
        }
        return bVar.isShutdown();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized void shutdown() {
        b bVar = this.f;
        if (bVar != null) {
            bVar.shutdown();
        }
        this.f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b extends ThreadPoolExecutor {
        private SmartExecutor.a b;

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            SmartExecutor.a aVar = this.b;
            if (aVar != null) {
                if (runnable instanceof a) {
                    aVar.g(((a) runnable).a());
                } else {
                    aVar.g(runnable);
                }
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            SmartExecutor.a aVar = this.b;
            if (aVar != null) {
                if (runnable instanceof a) {
                    aVar.f(((a) runnable).a());
                } else {
                    aVar.f(runnable);
                }
            }
        }

        public b(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
            super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        }

        public void a(SmartExecutor.a aVar) {
            this.b = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2) {
        this(threadBiz, subThreadBiz, i, i2, new PriorityBlockingQueue(11, k.f22829a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2, BlockingQueue<Runnable> blockingQueue) {
        this(threadBiz, subThreadBiz, i, i2, 60L, blockingQueue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int e(Runnable runnable, Runnable runnable2) {
        if ((runnable instanceof Comparable) && (runnable2 instanceof Comparable)) {
            return ((Comparable) runnable).compareTo(runnable2);
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public void cancelWaitingTasks() {
        BlockingQueue<Runnable> queue;
        b bVar = this.f;
        if (bVar != null && (queue = bVar.getQueue()) != null) {
            queue.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2, long j, BlockingQueue<Runnable> blockingQueue) {
        this.f22828a = 60L;
        this.g = threadBiz;
        this.h = subThreadBiz;
        this.b = i;
        this.c = i2;
        this.f22828a = j;
        this.d = blockingQueue;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void execute(ThreadBiz threadBiz, String str, Runnable runnable) {
        i().execute(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public void execute(String str, Runnable runnable) {
        i().execute(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public int getWaitingCounts() {
        return i().getQueue().size();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public Queue<Runnable> getWaitingTasks() {
        return i().getQueue();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void prestartCoreThreads(int i) {
        al.a(i(), i);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public void setExecuteCallback(SmartExecutor.a aVar) {
        i().a(aVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public Future<?> submit(ThreadBiz threadBiz, String str, Runnable runnable) {
        return i().submit(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public <V> Future<V> submit(ThreadBiz threadBiz, String str, Callable<V> callable) {
        return i().submit(callable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public Future<?> submit(String str, Runnable runnable) {
        return i().submit(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public <V> Future<V> submit(String str, Callable<V> callable) {
        return i().submit(callable);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a<V> extends FutureTask {
        private Object b;

        Object a() {
            return this.b;
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public void pause() {
    }

    @Override // com.xunmeng.pinduoduo.threadpool.SmartExecutor
    public void resume() {
    }
}
