package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h extends com.xunmeng.pinduoduo.activity.a.a.a {
    private static Method c;
    private static Field d;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements Runnable {
        private static Field b;

        /* renamed from: a  reason: collision with root package name */
        WeakReference<Object> f6035a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object obj = this.f6035a.get();
                if (obj != null) {
                    if (b == null) {
                        b = com.xunmeng.pinduoduo.activity.a.b.g.b(obj.getClass(), "this$0");
                    }
                    b.set(obj, null);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mk", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071MN", "0");
            } catch (Throwable th) {
                Logger.e("LeakFixes", th);
            }
        }

        public a(WeakReference<Object> weakReference) {
            this.f6035a = weakReference;
        }
    }

    private static Method e() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (c == null) {
            c = com.xunmeng.pinduoduo.activity.a.b.g.c(View.class, "getViewRootImpl", new Class[0]);
        }
        return c;
    }

    public void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29 && activity != null && activity.getWindow() != null) {
            try {
                View peekDecorView = activity.getWindow().peekDecorView();
                if (peekDecorView == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ml", "0");
                    return;
                }
                Object invoke = e().invoke(peekDecorView, new Object[0]);
                if (invoke == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071ME", "0");
                    return;
                }
                if (d == null) {
                    d = com.xunmeng.pinduoduo.activity.a.b.g.b(invoke.getClass(), "mInputEventReceiver");
                }
                Object obj = d.get(invoke);
                if (obj != null) {
                    ThreadPool.getInstance().postDelayTaskWithView(peekDecorView, ThreadBiz.PddUI, "WindowInputEventReceiverLeak#fix", new a(new WeakReference(obj)), com.xunmeng.pinduoduo.activity.a.b.a.y());
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071MM", "0");
                }
            } catch (Throwable th) {
                Logger.e("LeakFixes", th);
            }
        }
    }
}
