package com.xunmeng.pinduoduo.threadpool;

import android.os.SystemClock;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class ac<V> extends i<V> {
    private final Callable<V> p;

    ac(ThreadBiz threadBiz, String str, Callable<V> callable, TaskPriority taskPriority, q qVar, ThreadType threadType) {
        super(threadBiz, taskPriority, str, qVar, threadType);
        this.p = callable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ac(ThreadBiz threadBiz, String str, Callable<V> callable, q qVar, ThreadType threadType) {
        this(threadBiz, str, callable, TaskPriority.Normal, qVar, threadType);
    }

    @Override // java.util.concurrent.Callable
    public V call() throws Exception {
        if (this.p instanceof NoLogCallable) {
            w.i("TP.Ct", o(), this.i);
        } else {
            w.f("TP.Ct", o(), this.i);
        }
        n().r = this.p instanceof NoLogCallable;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.g != null) {
            this.g.d(Thread.currentThread(), this);
        }
        try {
            V call = this.p.call();
            long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
            if (this.g != null) {
                this.g.e(Thread.currentThread(), this, uptimeMillis2);
            }
            if (this.p instanceof NoLogCallable) {
                if (uptimeMillis2 >= 100) {
                    w.h("TP.Ct", o(), this.i, uptimeMillis2);
                } else {
                    w.j("TP.Ct", o(), this.i, uptimeMillis2);
                }
            } else {
                w.h("TP.Ct", o(), this.i, uptimeMillis2);
            }
            return call;
        } catch (Throwable th) {
            long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis;
            if (this.g != null) {
                this.g.e(Thread.currentThread(), this, uptimeMillis3);
            }
            if (this.p instanceof NoLogCallable) {
                if (uptimeMillis3 >= 100) {
                    w.h("TP.Ct", o(), this.i, uptimeMillis3);
                } else {
                    w.j("TP.Ct", o(), this.i, uptimeMillis3);
                }
            } else {
                w.h("TP.Ct", o(), this.i, uptimeMillis3);
            }
            throw th;
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.as
    Object a() {
        return this.p;
    }
}
