package com.xunmeng.pinduoduo.threadpool.v2;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.NoLogCallable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.threadpool.bb;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends f implements RunnableFuture {
    private RunnableFuture A;
    private Object B;

    public void b(Runnable runnable) {
        boolean z;
        this.A = new FutureTask(runnable, null);
        this.B = runnable;
        if ((runnable instanceof an) && ((an) runnable).isNoLog()) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
    }

    public void c(Callable callable) {
        this.A = new FutureTask(callable);
        this.B = callable;
        this.r = callable instanceof NoLogCallable;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.A.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        return this.A.get();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.A.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A.isDone();
    }

    public a(ThreadBiz threadBiz, String str, Runnable runnable, ThreadType threadType) {
        b(runnable);
        d(threadBiz, str, threadType);
    }

    public a(ThreadBiz threadBiz, String str, Callable callable, ThreadType threadType) {
        c(callable);
        d(threadBiz, str, threadType);
    }

    public void d(ThreadBiz threadBiz, String str, ThreadType threadType) {
        super.f(threadBiz, str, threadType);
        if (this.n != null) {
            this.n.r = this.r;
        }
        if (!this.r) {
            this.q = bb.e(this.h, this.l, this.g);
        }
    }

    @Override // java.lang.Runnable, java.util.concurrent.RunnableFuture
    public void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        y();
        this.A.run();
        z(uptimeMillis);
    }

    public a() {
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    public Object a() {
        return this.B;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    Object e() {
        return this.B;
    }
}
