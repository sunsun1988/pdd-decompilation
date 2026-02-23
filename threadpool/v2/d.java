package com.xunmeng.pinduoduo.threadpool.v2;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.q;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends ScheduledThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    public q f22847a;

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        q qVar = this.f22847a;
        if (qVar != null && runnable != null && (runnable instanceof g)) {
            qVar.g((g) runnable);
        }
        if (th != null) {
            Logger.e("ScheduledExecutorV2", runnable.toString(), th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        q qVar = this.f22847a;
        if (qVar != null && runnable != null && (runnable instanceof g)) {
            qVar.f(thread, (g) runnable);
        }
    }

    public d(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, threadFactory, rejectedExecutionHandler);
    }
}
