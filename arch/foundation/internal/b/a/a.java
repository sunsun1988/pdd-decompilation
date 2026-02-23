package com.xunmeng.pinduoduo.arch.foundation.internal.b.a;

import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<T> f8304a = new AtomicReference<>(null);

    protected abstract T b();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
    public T get() {
        while (true) {
            T t = this.f8304a.get();
            if (t != null) {
                return t;
            }
            T b = b();
            if (b != null && this.f8304a.compareAndSet(null, b)) {
                return b;
            }
        }
    }
}
