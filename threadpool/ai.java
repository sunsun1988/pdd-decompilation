package com.xunmeng.pinduoduo.threadpool;

import android.os.SystemClock;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class ai extends ap {
    private final Runnable p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ai(ThreadBiz threadBiz, String str, Runnable runnable, TaskPriority taskPriority, q qVar, ThreadType threadType) {
        super(threadBiz, taskPriority, str, qVar, threadType);
        this.p = runnable;
        if (runnable instanceof ab) {
            this.j = true;
            this.d = ((ab) runnable).f22805a;
        }
        if (runnable instanceof an) {
            this.h.c = ((an) runnable).getSubName();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ai(ThreadBiz threadBiz, String str, Runnable runnable, ThreadType threadType) {
        this(threadBiz, str, runnable, TaskPriority.Normal, null, threadType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ai(ThreadBiz threadBiz, String str, Runnable runnable, q qVar, ThreadType threadType) {
        this(threadBiz, str, runnable, TaskPriority.Normal, qVar, threadType);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        Runnable runnable = this.p;
        if (!(runnable instanceof NoLogRunnable) && (!(runnable instanceof an) || !((an) runnable).isNoLog())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            w.i("TP.Rt", o(), this.i);
        } else {
            w.f("TP.Rt", o(), this.i);
        }
        n().r = z;
        long uptimeMillis = SystemClock.uptimeMillis();
        Thread thread = null;
        if (this.g != null) {
            thread = Thread.currentThread();
            this.g.d(thread, this);
        }
        try {
            this.p.run();
            long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
            if (this.g != null) {
                if (thread == null) {
                    thread = Thread.currentThread();
                }
                this.g.e(thread, this, uptimeMillis2);
            }
            if (z) {
                if (uptimeMillis2 >= 100) {
                    w.h("TP.Rt", o(), this.i, uptimeMillis2);
                    return;
                } else {
                    w.j("TP.Rt", o(), this.i, uptimeMillis2);
                    return;
                }
            }
            w.h("TP.Rt", o(), this.i, uptimeMillis2);
        } catch (Throwable th) {
            long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis;
            if (this.g != null) {
                if (thread == null) {
                    thread = Thread.currentThread();
                }
                this.g.e(thread, this, uptimeMillis3);
            }
            if (z) {
                if (uptimeMillis3 >= 100) {
                    w.h("TP.Rt", o(), this.i, uptimeMillis3);
                } else {
                    w.j("TP.Rt", o(), this.i, uptimeMillis3);
                }
            } else {
                w.h("TP.Rt", o(), this.i, uptimeMillis3);
            }
            throw th;
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.as
    Object a() {
        return this.p;
    }
}
