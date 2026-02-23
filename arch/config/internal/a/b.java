package com.xunmeng.pinduoduo.arch.config.internal.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f8165a = new AtomicBoolean(false);
    protected T d;

    public void e(boolean z) {
        this.f8165a.compareAndSet(!z, z);
    }

    public boolean f() {
        return this.f8165a.get();
    }

    public b(T t) {
        this.d = t;
    }
}
