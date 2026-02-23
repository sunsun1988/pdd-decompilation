package com.xunmeng.pinduoduo.threadpool;

import android.os.Process;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class ak extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public ThreadBiz f22809a;

    @Override // java.lang.Thread
    public void interrupt() {
        if (b.f22821a) {
            d.a(this);
        }
        super.interrupt();
    }

    public ak(ThreadBiz threadBiz, Runnable runnable, String str) {
        super(runnable, bb.c(threadBiz, str));
        this.f22809a = threadBiz;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        bb.j(getId(), Process.myTid(), getName());
        super.run();
    }
}
