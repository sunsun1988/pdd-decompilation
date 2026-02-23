package com.xunmeng.pinduoduo.web.resourceprefetch;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import meco.util.PreloadHelper;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends a {
    @Override // com.xunmeng.pinduoduo.web.resourceprefetch.a
    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765D", "0");
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        if (this.f26110a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765E", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765F", "0");
        this.f26110a = true;
        c(null);
    }

    @Override // com.xunmeng.pinduoduo.web.resourceprefetch.a
    public void b() {
        if (!FastJS.useMecoKernel()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764G", "0");
        } else if (!com.xunmeng.pinduoduo.fastjs.e.a.a().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764T", "0");
            super.b();
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("ResourcePrefetchConsumerV2#tryPrefetchResource", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.resourceprefetch.e

                /* renamed from: a  reason: collision with root package name */
                private final d f26114a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26114a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26114a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.web.resourceprefetch.a
    protected void d(mecox.provider.b bVar) {
        ResourcePrefetchItemQueue a2 = g.b().a();
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000765b", "0");
            return;
        }
        f poll = a2.poll();
        if (poll == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765c", "0");
            return;
        }
        Logger.logI("Uno.ResourcePrefetchConsumerV2", "execPrefetchResource: use meco preload url : " + poll.c() + " , " + poll.a(), "0");
        PreloadHelper.preloadUrl(poll.c(), null, null);
        ResourcePrefetchItemQueue a3 = g.b().a();
        a3.setConsumeRecord(poll.d(), Integer.valueOf(poll.e()));
        if (a3.isJsonLoaded(poll.d())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765C\u0005\u0007%s", "0", poll.d());
            a3.removeJsonStringRecord(poll.d());
        }
        j.c(poll.a(), poll.d(), poll.c());
    }
}
