package com.xunmeng.pinduoduo.web;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26121a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f26121a, true, 18538).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "FastJsActivityLifecycleListener#registerActivityLifecycleCallback", u.f26123a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_fastjs_activity_lifecycle_listener_5260", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QS", "0");
        } else {
            com.xunmeng.pinduoduo.a.a.a().d(new com.xunmeng.pinduoduo.a.b() { // from class: com.xunmeng.pinduoduo.web.t.1
                @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    com.xunmeng.pinduoduo.fastjs.precreate.a.e(activity);
                    com.xunmeng.pinduoduo.web.prerender.l.g().t(activity);
                }

                @Override // com.xunmeng.pinduoduo.a.b
                public String e() {
                    return "Uno.FastJsActivityLifeCycleListener";
                }
            });
        }
    }
}
