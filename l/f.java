package com.xunmeng.pinduoduo.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class f {
    public abstract void b(Thread thread, Throwable th);

    protected abstract boolean c(Thread thread, Throwable th);

    protected abstract void d(Thread thread, Throwable th);

    protected abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean f(Thread thread, Throwable th) {
        try {
            return c(thread, th);
        } catch (Throwable th2) {
            g(th2);
            return false;
        }
    }

    protected void g(Throwable th) {
        c.d(th);
        b(Thread.currentThread(), th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h(Thread thread, Throwable th) {
        try {
            d(thread, th);
        } catch (Throwable th2) {
            g(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i() {
        try {
            e();
        } catch (Throwable th) {
            g(th);
        }
    }
}
