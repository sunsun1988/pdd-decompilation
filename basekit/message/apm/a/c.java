package com.xunmeng.pinduoduo.basekit.message.apm.a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements Application.ActivityLifecycleCallbacks {
    private Application b;
    private Map<Integer, List<Map.Entry<String, com.xunmeng.pinduoduo.basekit.message.d.a>>> c = new HashMap();
    private a d;

    public void a(Activity activity, com.xunmeng.pinduoduo.basekit.message.d.a aVar, String str) {
        synchronized (this) {
            int q = l.q(activity);
            if (this.c.containsKey(Integer.valueOf(q))) {
                List list = (List) l.h(this.c, Integer.valueOf(q));
                if (list != null) {
                    list.add(new AbstractMap.SimpleEntry(str, aVar));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new AbstractMap.SimpleEntry(str, aVar));
                l.I(this.c, Integer.valueOf(q), arrayList);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.b == null) {
            this.b = activity.getApplication();
        }
        int q = l.q(activity);
        if (this.c.containsKey(Integer.valueOf(q))) {
            this.d.a(this.b, (List) l.h(this.c, Integer.valueOf(q)));
            this.c.remove(Integer.valueOf(q));
        }
    }

    public c(a aVar) {
        this.d = aVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
