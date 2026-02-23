package com.xunmeng.pinduoduo.threadpool;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class y implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final ThreadBiz f22856a;
    private final String b;
    private final AtomicInteger c = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ThreadBiz threadBiz = this.f22856a;
        return new ak(threadBiz, runnable, this.b + "-" + this.c.getAndIncrement());
    }

    public y(ThreadBiz threadBiz, String str) {
        this.f22856a = threadBiz;
        this.b = str;
    }
}
