package com.xunmeng.pinduoduo.rocket.core;

import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements d {
    private CountDownLatch c = new CountDownLatch(1);

    @Override // com.xunmeng.pinduoduo.rocket.core.d
    public void a() {
        this.c.countDown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() throws InterruptedException {
        this.c.await();
    }
}
