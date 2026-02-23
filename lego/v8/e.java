package com.xunmeng.pinduoduo.lego.v8;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e<T> implements Future<T> {
    private final CountDownLatch b = new CountDownLatch(1);
    private T c;
    private Exception d;

    private void e() {
        if (this.b.getCount() != 0) {
            return;
        }
        throw new RuntimeException("Result has already been set!");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        this.b.await();
        if (this.d == null) {
            return this.c;
        }
        throw new ExecutionException(this.d);
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (this.b.await(j, timeUnit)) {
            if (this.d == null) {
                return this.c;
            }
            throw new ExecutionException(this.d);
        }
        throw new TimeoutException("Timed out waiting for result");
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (this.b.getCount() == 0) {
            return true;
        }
        return false;
    }

    public void a(T t) {
        e();
        this.c = t;
        this.b.countDown();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }
}
