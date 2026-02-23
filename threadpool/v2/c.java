package com.xunmeng.pinduoduo.threadpool.v2;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.NoLogCallable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.bb;
import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c<V> extends g implements Callable<V> {
    private final Callable<V> b;

    public c(ThreadBiz threadBiz, String str, Callable<V> callable, ThreadType threadType) {
        super(threadBiz, str, threadType);
        this.b = callable;
        this.r = callable instanceof NoLogCallable;
        if (this.n != null) {
            this.n.r = this.r;
        }
        if (!this.r) {
            this.q = bb.e(this.h, this.l, this.g);
        }
    }

    @Override // java.util.concurrent.Callable
    public V call() throws Exception {
        long uptimeMillis = SystemClock.uptimeMillis();
        y();
        V call = this.b.call();
        z(uptimeMillis);
        return call;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    public Object a() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    Object e() {
        return this.b;
    }
}
