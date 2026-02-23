package com.xunmeng.pinduoduo.app_default_home.a.d.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.almighty.eventbus.a.a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(AlmightyEvent almightyEvent) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720N\u0005\u0007%s", "0", almightyEvent.a());
        com.xunmeng.pinduoduo.app_default_home.a.d.a.a().b(almightyEvent);
    }

    @Override // com.xunmeng.almighty.eventbus.a.a
    public void a(final AlmightyEvent almightyEvent) {
        if (!TextUtils.equals(almightyEvent.a(), "common_back")) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "BackEventObservable", new Runnable(almightyEvent) { // from class: com.xunmeng.pinduoduo.app_default_home.a.d.a.b

            /* renamed from: a  reason: collision with root package name */
            private final AlmightyEvent f7107a;

            @Override // java.lang.Runnable
            public void run() {
                a.b(this.f7107a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7107a = almightyEvent;
            }
        });
    }
}
