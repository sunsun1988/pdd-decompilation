package com.xunmeng.pinduoduo.app_default_home.a.a;

import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements com.xunmeng.almighty.eventbus.a.a {
    private WeakReference<i> c;
    private WeakReference<com.xunmeng.pinduoduo.app_default_home.a.b.d> d;
    private g e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0182  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.xunmeng.almighty.eventbus.event.AlmightyEvent r17) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.a.a.e.b(com.xunmeng.almighty.eventbus.event.AlmightyEvent):void");
    }

    public e(i iVar, g gVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.c = new WeakReference<>(iVar);
        this.d = new WeakReference<>(dVar);
        this.e = gVar;
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "ARecUpdateUnImprListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.a.f

            /* renamed from: a  reason: collision with root package name */
            private final e f7097a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7097a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7097a = this;
                this.b = almightyEvent;
            }
        });
    }
}
