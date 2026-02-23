package com.xunmeng.pinduoduo.timeline.work;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final /* synthetic */ class e implements Callable {
    private final Worker b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Callable a(Worker worker) {
        return new e(worker);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.b.startWork();
    }

    private e(Worker worker) {
        this.b = worker;
    }
}
