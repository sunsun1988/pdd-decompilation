package com.xunmeng.pinduoduo.safemode;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ac {
    private static ScheduledThreadPoolExecutor c;

    private static synchronized ScheduledThreadPoolExecutor d() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        int i;
        synchronized (ac.class) {
            if (c == null) {
                if (com.aimi.android.common.build.b.m()) {
                    i = 5;
                } else {
                    i = 1;
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(i, new ThreadFactory() { // from class: com.xunmeng.pinduoduo.safemode.ac.1

                    /* renamed from: a  reason: collision with root package name */
                    private final AtomicInteger f20082a = new AtomicInteger(0);

                    @Override // java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        return new Thread(runnable, "SM#default-" + this.f20082a.incrementAndGet());
                    }
                });
                c = scheduledThreadPoolExecutor2;
                scheduledThreadPoolExecutor2.setKeepAliveTime(60L, TimeUnit.SECONDS);
                c.allowCoreThreadTimeOut(true);
            }
            scheduledThreadPoolExecutor = c;
        }
        return scheduledThreadPoolExecutor;
    }

    public static void a(Runnable runnable) {
        d().execute(runnable);
    }

    public static void b(Runnable runnable, long j, TimeUnit timeUnit) {
        d().schedule(runnable, j, timeUnit);
    }
}
