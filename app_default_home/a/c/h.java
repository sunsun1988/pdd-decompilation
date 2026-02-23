package com.xunmeng.pinduoduo.app_default_home.a.c;

import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h implements com.xunmeng.almighty.eventbus.a.a {
    public static com.android.efix.a b;
    private WeakReference<com.xunmeng.pinduoduo.app_default_home.i> d;
    private WeakReference<com.xunmeng.pinduoduo.app_default_home.a.b.d> e;
    private com.xunmeng.pinduoduo.app_default_home.g f;

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        if (com.android.efix.d.c(new Object[]{almightyEvent}, this, b, false, 20443).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "CommonTimeOutRefreshListener#onNotify", new Runnable(this, almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.c.i

            /* renamed from: a  reason: collision with root package name */
            private final h f7106a;
            private final AlmightyEvent b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7106a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7106a = this;
                this.b = almightyEvent;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void c(com.xunmeng.almighty.eventbus.event.AlmightyEvent r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.a.c.h.c(com.xunmeng.almighty.eventbus.event.AlmightyEvent):void");
    }

    public h(com.xunmeng.pinduoduo.app_default_home.i iVar, com.xunmeng.pinduoduo.app_default_home.g gVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.d = new WeakReference<>(iVar);
        this.e = new WeakReference<>(dVar);
        this.f = gVar;
    }
}
