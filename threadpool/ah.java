package com.xunmeng.pinduoduo.threadpool;

import android.os.HandlerThread;
import android.os.Process;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class ah extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    ThreadBiz f22808a;

    public ah(ThreadBiz threadBiz, String str) {
        super(bb.c(threadBiz, str));
        this.f22808a = threadBiz;
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        bb.j(getId(), Process.myTid(), getName());
        super.run();
    }
}
