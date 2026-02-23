package com.xunmeng.pinduoduo.aa;

import android.app.Activity;
import android.os.Bundle;
import com.aimi.android.common.g.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_status.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends com.xunmeng.pinduoduo.a.b {
    private static volatile a j;
    private final List<b> k = Collections.synchronizedList(new ArrayList());
    private WeakReference<Activity> l = new WeakReference<>(null);
    private WeakReference<Activity> m = new WeakReference<>(null);
    private List<WeakReference<Activity>> n = new ArrayList();
    private int o = 0;

    public void f(b bVar) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00073NO\u0005\u0007%s", "0", bVar);
        this.k.add(bVar);
    }

    public void g(b bVar) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00073NP\u0005\u0007%s", "0", bVar);
        this.k.remove(bVar);
    }

    public static a a() {
        if (j == null) {
            synchronized (a.class) {
                if (j == null) {
                    j = new a();
                }
            }
        }
        return j;
    }

    public Activity b() {
        return this.l.get();
    }

    public Activity c() {
        return this.m.get();
    }

    public boolean d() {
        if (this.o != 0) {
            return true;
        }
        return false;
    }

    public Object[] h() {
        Object[] objArr;
        synchronized (this.k) {
            if (l.u(this.k) > 0) {
                objArr = this.k.toArray();
            } else {
                objArr = null;
            }
        }
        return objArr;
    }

    public Activity i() {
        Iterator V = l.V(new ArrayList(this.n));
        while (V.hasNext()) {
            Activity activity = (Activity) ((WeakReference) V.next()).get();
            if (activity != null) {
                return activity;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        boolean z;
        if (this.l.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.l = new WeakReference<>(activity);
        if (!(activity instanceof com.aimi.android.common.interfaces.b) && !l.R(activity.getClass().getSimpleName(), "MainFrameActivity")) {
            this.m = new WeakReference<>(activity);
        }
        this.n.add(new WeakReference<>(activity));
        Object[] h = h();
        if (h != null) {
            if (z) {
                for (Object obj : h) {
                    ((b) obj).g();
                }
            }
            for (Object obj2 : h) {
                ((b) obj2).onActivityCreated(activity, bundle);
            }
            for (Object obj3 : h) {
                ((b) obj3).f(activity);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        boolean z;
        if (this.l.get() == activity) {
            this.l = new WeakReference<>(null);
            z = true;
        } else {
            z = false;
        }
        if (this.m.get() == activity) {
            this.m = new WeakReference<>(null);
        }
        Iterator V = l.V(this.n);
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) V.next();
            if (weakReference.get() == activity) {
                this.n.remove(weakReference);
                break;
            }
        }
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivityDestroyed(activity);
            }
            if (z) {
                for (Object obj2 : h) {
                    ((b) obj2).h();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        boolean z;
        if (this.l.get() != activity) {
            z = true;
        } else {
            z = false;
        }
        this.l = new WeakReference<>(activity);
        if (!(activity instanceof com.aimi.android.common.interfaces.b) && !l.R(activity.getClass().getSimpleName(), "MainFrameActivity")) {
            this.m = new WeakReference<>(activity);
        }
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivityResumed(activity);
            }
            if (z) {
                for (Object obj2 : h) {
                    ((b) obj2).f(activity);
                }
            }
        }
    }

    private a() {
        com.xunmeng.pinduoduo.a.a.a().d(this);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073NH", "0");
        c.f(new e() { // from class: com.xunmeng.pinduoduo.aa.a.1
            @Override // com.aimi.android.common.g.e
            public void a() {
                Object[] h = a.this.h();
                if (h != null) {
                    for (Object obj : h) {
                        ((b) obj).n_();
                    }
                }
            }

            @Override // com.aimi.android.common.g.e
            public void b() {
                Object[] h = a.this.h();
                if (h != null) {
                    for (Object obj : h) {
                        ((b) obj).m_();
                    }
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivityPaused(activity);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivitySaveInstanceState(activity, bundle);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (!p(activity)) {
            this.o++;
        }
        if (!(activity instanceof com.aimi.android.common.interfaces.b) && !l.R(activity.getClass().getSimpleName(), "MainFrameActivity")) {
            this.m = new WeakReference<>(activity);
        }
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivityStarted(activity);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (!p(activity)) {
            this.o--;
        }
        Object[] h = h();
        if (h != null) {
            for (Object obj : h) {
                ((b) obj).onActivityStopped(activity);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.a.b
    public String e() {
        return "LifecycleManager";
    }

    private boolean p(Activity activity) {
        return activity instanceof com.aimi.android.common.interfaces.a;
    }
}
