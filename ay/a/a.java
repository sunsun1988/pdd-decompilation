package com.xunmeng.pinduoduo.ay.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final String f8653a;
    private final AtomicInteger b;
    private final ThreadGroup c;
    private final ThreadFactory d;

    public a(String str) {
        this(null, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadFactory threadFactory = this.d;
        if (threadFactory == null) {
            ThreadGroup threadGroup = this.c;
            Thread thread = new Thread(threadGroup, runnable, this.f8653a + "#" + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
        return d.a(threadFactory.newThread(runnable), this.f8653a);
    }

    public a(ThreadFactory threadFactory, String str) {
        this.b = new AtomicInteger(1);
        this.d = threadFactory;
        this.f8653a = str;
        this.c = Thread.currentThread().getThreadGroup();
    }
}
