package com.xunmeng.pinduoduo.c;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements g {
    private Method e;
    private Method f;
    private Field g;
    private Field h;
    private boolean j;
    public final Set<Integer> b = new HashSet();
    private boolean i = false;

    private void k(boolean z, String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        e.d("oppo", z, str);
    }

    private Method l() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (this.e == null) {
            this.e = com.xunmeng.pinduoduo.pdd_bandage.c.b.b(View.class, "getViewRootImpl", new Class[0]);
        }
        return this.e;
    }

    private Method m(Object obj) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (this.f == null) {
            this.f = com.xunmeng.pinduoduo.pdd_bandage.c.b.b(obj.getClass(), "getAccessibilityInteractionController", new Class[0]);
        }
        return this.f;
    }

    public void c(final Activity activity) {
        if (activity != null && activity.getWindow() != null && activity.getWindow().peekDecorView() != null) {
            ThreadPool.getInstance().postTaskWithView(activity.getWindow().peekDecorView(), ThreadBiz.HX, "AntiRecognition#postAnti", new Runnable() { // from class: com.xunmeng.pinduoduo.c.d.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
                        d.this.d(activity);
                    }
                }
            });
        }
    }

    public void d(Activity activity) {
        Handler.Callback callback;
        try {
            if (activity == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071V9", "0");
                return;
            }
            Integer valueOf = Integer.valueOf(activity.hashCode());
            if (this.b.contains(valueOf)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Va", "0");
                return;
            }
            Logger.logI("AntiRecognition", "start anti activity:" + activity.toString(), "0");
            this.b.add(valueOf);
            View peekDecorView = activity.getWindow().peekDecorView();
            if (peekDecorView == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vf", "0");
                return;
            }
            Object invoke = l().invoke(peekDecorView, new Object[0]);
            if (invoke == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vg", "0");
                return;
            }
            Object invoke2 = m(invoke).invoke(invoke, new Object[0]);
            if (this.g == null) {
                this.g = com.xunmeng.pinduoduo.pdd_bandage.c.b.a(invoke2.getClass(), "mHandler");
            }
            Object obj = this.g.get(invoke2);
            if (this.h == null) {
                this.h = com.xunmeng.pinduoduo.pdd_bandage.c.b.a(Handler.class, "mCallback");
            }
            Object obj2 = this.h.get(obj);
            Field field = this.h;
            if (obj2 == null) {
                callback = null;
            } else {
                callback = (Handler.Callback) obj2;
            }
            field.set(obj, new f(callback, this.j));
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vh", "0");
            k(true, com.pushsdk.a.d);
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            k(false, stackTraceString);
            Logger.logE("AntiRecognition", stackTraceString, "0");
        }
    }

    public d(boolean z) {
        this.j = z;
    }

    @Override // com.xunmeng.pinduoduo.c.g
    public boolean a() {
        if (!RomOsUtil.d() && !a.d()) {
            return false;
        }
        if (DeviceUtil.enableAccessibility()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071UH", "0");
            return false;
        } else if (com.xunmeng.pinduoduo.pdd_bandage.c.a.a(NewBaseApplication.getContext())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071UI", "0");
            return false;
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071UR", "0");
            com.xunmeng.pinduoduo.a.a.a().d(new com.xunmeng.pinduoduo.a.b() { // from class: com.xunmeng.pinduoduo.c.d.1
                @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    Integer valueOf;
                    super.onActivityDestroyed(activity);
                    if (activity == null) {
                        valueOf = null;
                    } else {
                        valueOf = Integer.valueOf(l.q(activity));
                    }
                    if (valueOf != null) {
                        d.this.b.remove(valueOf);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPostCreated(Activity activity, Bundle bundle) {
                    if (a.b() && !com.xunmeng.pinduoduo.pdd_bandage.c.a.a(NewBaseApplication.getContext())) {
                        d.this.c(activity);
                    }
                }

                @Override // com.xunmeng.pinduoduo.a.b
                public String e() {
                    return "AntiOppoRecognition";
                }
            });
            c(com.xunmeng.pinduoduo.util.a.f().g());
            return true;
        }
    }
}
