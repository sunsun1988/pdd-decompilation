package com.xunmeng.pinduoduo.bb;

import android.app.Activity;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static Map<Activity, a> f8849a = new WeakHashMap();
    private b d;

    static {
        com.xunmeng.pinduoduo.aa.a.a().f(new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.bb.a.1
            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00076ct", "0");
                a.f8849a.remove(activity);
            }
        });
    }

    public static synchronized a b(Activity activity) {
        synchronized (a.class) {
            if (activity == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00076cv", "0");
                return null;
            }
            a aVar = (a) l.h(f8849a, activity);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a(activity);
            l.I(f8849a, activity, aVar2);
            return aVar2;
        }
    }

    public void c(com.xunmeng.pinduoduo.bb.a.a aVar) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    private a(Activity activity) {
        Window.Callback callback = activity.getWindow().getCallback();
        if (callback != null) {
            this.d = new b(callback);
            activity.getWindow().setCallback(this.d);
        }
    }
}
