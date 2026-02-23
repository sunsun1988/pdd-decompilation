package com.xunmeng.pinduoduo.threadpool;

import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public final class g extends e implements PddExecutor {
    final ThreadBiz j;
    final SubThreadBiz k;
    am l;
    private final int n;
    private final int o;
    private final long p;
    private final boolean q;
    private final boolean r;
    private final RejectedExecutionHandler s;
    private final BlockingQueue<Runnable> t;

    private synchronized am u() {
        String name;
        if (this.l == null) {
            int i = this.n;
            int i2 = this.o;
            long j = this.p;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            BlockingQueue<Runnable> blockingQueue = this.t;
            ThreadBiz threadBiz = this.j;
            SubThreadBiz subThreadBiz = this.k;
            if (subThreadBiz == null) {
                name = com.pushsdk.a.d;
            } else {
                name = subThreadBiz.getName();
            }
            am amVar = new am(i, i2, j, timeUnit, blockingQueue, new y(threadBiz, name), this.s);
            this.l = amVar;
            amVar.allowCoreThreadTimeOut(this.r);
        }
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized int getLargestPoolSize() {
        am amVar = this.l;
        if (amVar == null) {
            return 0;
        }
        return amVar.getLargestPoolSize();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized boolean isShutdown() {
        am amVar = this.l;
        if (amVar != null) {
            return amVar.isShutdown();
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public synchronized void shutdown() {
        am amVar = this.l;
        if (amVar != null) {
            amVar.shutdown();
            this.l = null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(com.xunmeng.pinduoduo.threadpool.ThreadBiz r9) {
        /*
            r8 = this;
            boolean r0 = com.xunmeng.pinduoduo.threadpool.Utils.IS_MARKET
            r1 = 12
            if (r0 == 0) goto L9
            r0 = 0
            r5 = 0
            goto Lb
        L9:
            r5 = 12
        Lb:
            boolean r0 = com.xunmeng.pinduoduo.threadpool.Utils.IS_MARKET
            if (r0 == 0) goto L14
            r1 = 8
            r6 = 8
            goto L16
        L14:
            r6 = 12
        L16:
            r7 = 0
            r4 = 0
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.threadpool.g.<init>(com.xunmeng.pinduoduo.threadpool.ThreadBiz):void");
    }

    public g(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2, long j, boolean z, BlockingQueue<Runnable> blockingQueue, boolean z2) {
        this(threadBiz, subThreadBiz, i, i2, j, z, blockingQueue, z2, new n(threadBiz));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(com.xunmeng.pinduoduo.threadpool.ThreadBiz r13, com.xunmeng.pinduoduo.threadpool.SubThreadBiz r14, int r15, int r16, java.util.concurrent.BlockingQueue<java.lang.Runnable> r17, boolean r18) {
        /*
            r12 = this;
            boolean r0 = com.xunmeng.pinduoduo.threadpool.Utils.IS_MARKET
            if (r0 == 0) goto L7
            r0 = 30
            goto L9
        L7:
            r0 = 60
        L9:
            r7 = r0
            r9 = 1
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r10 = r17
            r11 = r18
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.threadpool.g.<init>(com.xunmeng.pinduoduo.threadpool.ThreadBiz, com.xunmeng.pinduoduo.threadpool.SubThreadBiz, int, int, java.util.concurrent.BlockingQueue, boolean):void");
    }

    public g(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2, boolean z) {
        this(threadBiz, subThreadBiz, i, i2, new PriorityBlockingQueue(11, h.f22827a), z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int m(Runnable runnable, Runnable runnable2) {
        if ((runnable instanceof as) && (runnable2 instanceof as)) {
            return ((as) runnable).compareTo((as) runnable2);
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void execute(ThreadBiz threadBiz, String str, Runnable runnable) {
        if (this.j != threadBiz && !this.q && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        ai aiVar = new ai(threadBiz, str, runnable, TaskPriority.Normal, this, ThreadType.BizThread);
        aiVar.n().f = SystemClock.uptimeMillis();
        u().execute(aiVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.e
    public int h() {
        return this.f22826a.get();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public Future<?> submit(ThreadBiz threadBiz, String str, Runnable runnable) {
        if (this.j != threadBiz && !this.q && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        ai aiVar = new ai(threadBiz, str, runnable, this, ThreadType.BizThread);
        aiVar.n().f = SystemClock.uptimeMillis();
        return u().submit(aiVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public <V> Future<V> submit(ThreadBiz threadBiz, String str, Callable<V> callable) {
        if (this.j != threadBiz && !this.q && !aw.f22816a) {
            throw new IllegalStateException("Use correct ThreadPool.");
        }
        ac acVar = new ac(threadBiz, str, callable, this, ThreadType.BizThread);
        acVar.n().f = SystemClock.uptimeMillis();
        return u().submit(acVar);
    }

    public g(ThreadBiz threadBiz, SubThreadBiz subThreadBiz, int i, int i2, long j, boolean z, BlockingQueue<Runnable> blockingQueue, boolean z2, RejectedExecutionHandler rejectedExecutionHandler) {
        this.j = threadBiz;
        this.k = subThreadBiz;
        this.n = i;
        this.o = i2;
        this.p = j;
        this.q = z2;
        this.t = blockingQueue;
        this.r = z;
        this.s = rejectedExecutionHandler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddExecutor
    public void prestartCoreThreads(int i) {
        al.a(u(), i);
    }
}
