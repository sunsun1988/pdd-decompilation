package com.xunmeng.pinduoduo.almighty.e;

import android.os.Bundle;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends cc.suitalk.ipcinvoker.event.a<Bundle> {
    private static final c f = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(boolean z) {
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putString("userId", com.aimi.android.common.auth.b.g());
            bundle.putString("accountStatus", "login");
            bundle.putString("username", com.aimi.android.common.auth.b.v());
            bundle.putString("gender", com.aimi.android.common.auth.b.A());
            bundle.putString("avatar", com.aimi.android.common.auth.b.p());
            bundle.putString("city", com.aimi.android.common.auth.b.G());
            bundle.putString("province", com.aimi.android.common.auth.b.F());
            bundle.putString("birthday", com.aimi.android.common.auth.b.C());
        } else {
            bundle.putString("userId", com.aimi.android.common.auth.b.o());
            bundle.putString("accountStatus", "logout");
        }
        f.c(bundle);
    }

    public static void d(final boolean z) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#OnABChanged", new Runnable(z) { // from class: com.xunmeng.pinduoduo.almighty.e.d

            /* renamed from: a  reason: collision with root package name */
            private final boolean f6331a;

            @Override // java.lang.Runnable
            public void run() {
                c.e(this.f6331a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6331a = z;
            }
        });
    }
}
