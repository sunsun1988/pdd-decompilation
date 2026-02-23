package com.xunmeng.pinduoduo.arch.config.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l {
    private AtomicReference<a> c = new AtomicReference<>();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        boolean cancel(a aVar);

        void start(l lVar);
    }

    public void a(a aVar) {
        a aVar2;
        do {
            aVar2 = this.c.get();
            if (aVar2 != null && !aVar2.cancel(aVar)) {
                return;
            }
        } while (!this.c.compareAndSet(aVar2, aVar));
        aVar.start(this);
    }

    public void b(a aVar) {
        while (this.c.get() == aVar && !this.c.compareAndSet(aVar, null)) {
        }
    }
}
