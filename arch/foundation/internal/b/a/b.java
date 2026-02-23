package com.xunmeng.pinduoduo.arch.foundation.internal.b.a;

import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b<T> implements e<T>, Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Callable<T> f8306a;
    private T c;
    private final CountDownLatch d = new CountDownLatch(1);

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
    public T get() {
        while (true) {
            try {
                this.d.await();
                return this.c;
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            T call = this.f8306a.call();
            this.c = call;
            if (call != null) {
                this.f8306a = null;
                this.d.countDown();
                b(this.c);
                return;
            }
            throw new NullPointerException("callable return's null: " + this.f8306a.toString());
        } catch (Exception unused) {
        }
    }

    public b(Callable<T> callable) {
        this.f8306a = callable;
    }

    protected void b(T t) {
    }
}
