package com.xunmeng.pinduoduo.ay.a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends ThreadPoolExecutor {
    public e(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, String str, boolean z) {
        super(i, i2, j, timeUnit, blockingQueue, new a(str));
        boolean z2;
        if (z) {
            if (getKeepAliveTime(timeUnit) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            allowCoreThreadTimeOut(z2);
        }
    }

    public e(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, String str, boolean z) {
        super(i, i2, j, timeUnit, blockingQueue, new a(threadFactory, str), rejectedExecutionHandler);
        boolean z2;
        if (z) {
            if (getKeepAliveTime(timeUnit) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            allowCoreThreadTimeOut(z2);
        }
    }
}
