package com.xunmeng.pinduoduo.popup.q;

import android.app.Activity;
import android.os.Bundle;
import com.xunmeng.pinduoduo.popup.j;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static volatile b f;

    /* renamed from: a  reason: collision with root package name */
    public boolean f19460a = false;
    private List<String> g = null;

    public void d() {
        this.f19460a = false;
    }

    public static b b() {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = new b();
                }
            }
        }
        return f;
    }

    private b() {
    }

    public void e() {
        com.xunmeng.pinduoduo.a.a.a().d(new com.xunmeng.pinduoduo.a.b() { // from class: com.xunmeng.pinduoduo.popup.q.b.1
            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                b.this.f19460a = false;
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                boolean z;
                b bVar = b.this;
                if (!j.o().a(activity) && !com.xunmeng.pinduoduo.popup.config.b.d().contains(activity.getClass().getSimpleName())) {
                    z = false;
                } else {
                    z = true;
                }
                bVar.f19460a = z;
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }

            @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // com.xunmeng.pinduoduo.a.b
            public String e() {
                return "PopupWatcher";
            }
        });
    }

    public boolean c() {
        return this.f19460a;
    }
}
