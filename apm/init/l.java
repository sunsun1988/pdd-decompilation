package com.xunmeng.pinduoduo.apm.init;

import android.app.Activity;
import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l implements com.xunmeng.pinduoduo.apm.common.b.a {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f6643a = false;

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        if (!this.f6643a) {
            this.f6643a = true;
            final long Y = com.xunmeng.pinduoduo.apm.common.c.h().o().Y() - com.xunmeng.pinduoduo.apm.common.c.h().s();
            PapmThreadPool.b().h().postDelayed("PapmCrashTask#reportStartTimeDate", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.l.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HashMap hashMap = new HashMap();
                        hashMap.put("start_cost_time_millis", Long.valueOf(Y));
                        ITracker.PMMReport().customReport(new c.a().q(91473L).o(hashMap).v());
                    } catch (Throwable th) {
                        Logger.w("Papm.PddPapmActivityLifecycleCallback", "report start time error!", th);
                    }
                }
            }, 3000L);
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.xunmeng.pinduoduo.apm.common.b.b.a(this, activity, bundle);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        com.xunmeng.pinduoduo.apm.common.b.b.g(this, activity, bundle);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        com.xunmeng.pinduoduo.apm.common.b.b.h(this, activity);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        com.xunmeng.pinduoduo.apm.common.b.b.e(this, activity);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        com.xunmeng.pinduoduo.apm.common.b.b.c(this, activity);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        com.xunmeng.pinduoduo.apm.common.b.b.b(this, activity);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        com.xunmeng.pinduoduo.apm.common.b.b.f(this, activity);
    }
}
