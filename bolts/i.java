package com.xunmeng.pinduoduo.bolts;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i<TResult> {
    private final h<TResult> h;

    public boolean b() {
        return this.h.o();
    }

    public boolean c(TResult tresult) {
        return this.h.p(tresult);
    }

    public boolean d(Exception exc) {
        return this.h.q(exc);
    }

    public i(ThreadBiz threadBiz, String str) {
        this.h = new h<>(threadBiz, str);
    }

    public void e() {
        if (b()) {
            return;
        }
        throw new IllegalStateException("Cannot cancel a completed task.");
    }

    public void f(TResult tresult) {
        if (c(tresult)) {
            return;
        }
        throw new IllegalStateException("Cannot set the result of a completed task.");
    }

    public void g(Exception exc) {
        if (d(exc)) {
            return;
        }
        throw new IllegalStateException("Cannot set the error on a completed task.");
    }

    public h<TResult> a() {
        return this.h;
    }
}
