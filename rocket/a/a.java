package com.xunmeng.pinduoduo.rocket.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appinit.annotations.PRIORITY;
import com.xunmeng.pinduoduo.rocket.core.c;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends c {
    private CountDownLatch b;

    public a(String str, Set<String> set) {
        super(str, PRIORITY.MIN.priority, set);
        this.b = new CountDownLatch(1);
    }

    public void a() {
        this.b.countDown();
        String str = com.xunmeng.pinduoduo.rocket.a.f19975a;
        Logger.logI(str, "unlock Barrier[" + this.f + "].", "0");
    }

    @Override // com.xunmeng.pinduoduo.rocket.core.c
    public void d() {
        super.d();
        String str = com.xunmeng.pinduoduo.rocket.a.f19975a;
        Logger.logI(str, "arrive Barrier[" + this.f + "].", "0");
        try {
            this.b.await();
        } catch (InterruptedException e) {
            Logger.e(com.xunmeng.pinduoduo.rocket.a.f19975a, e);
        }
        String str2 = com.xunmeng.pinduoduo.rocket.a.f19975a;
        Logger.logI(str2, "pass Barrier[" + this.f + "].", "0");
    }
}
