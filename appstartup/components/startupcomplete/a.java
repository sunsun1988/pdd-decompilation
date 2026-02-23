package com.xunmeng.pinduoduo.appstartup.components.startupcomplete;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8109a;
    private static boolean g;
    private static boolean h;
    private static Application.ActivityLifecycleCallbacks i;
    private static InterfaceC0444a j;
    private static boolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0444a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(boolean z) {
        k = z;
        if (!z) {
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal init disabled.", new Object[0]);
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            i = new b() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.1
                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.b, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (l.R("com.xunmeng.pinduoduo.ui.activity.HomeActivity", activity.getClass().getName())) {
                        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal监听到首页[HomeActivity]创建.", new Object[0]);
                        a.f8109a = true;
                    }
                }
            };
            e.d().registerActivityLifecycleCallbacks(i);
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal init enabled, 开始监听首页创建...", new Object[0]);
        } else {
            throw new IllegalStateException("HomeRenderInternal init must run in main thread.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        if (!k) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (h) {
                return;
            }
            h = true;
            if (i != null) {
                e.d().unregisterActivityLifecycleCallbacks(i);
                i = null;
            }
            j = null;
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal clean.", new Object[0]);
            return;
        }
        throw new IllegalStateException("HomeRenderInternal clean must run in main thread.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(InterfaceC0444a interfaceC0444a) {
        if (!k) {
            interfaceC0444a.a();
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            if (h) {
                return;
            }
            if (f8109a) {
                if (g) {
                    com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal监听到首页已经绘制，直接回调.", new Object[0]);
                    interfaceC0444a.a();
                    return;
                }
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal首页创建但未绘制，开始监听绘制...", new Object[0]);
                j = interfaceC0444a;
                return;
            }
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal没有首页，不监听直接回调.", new Object[0]);
            interfaceC0444a.a();
        } else {
            throw new IllegalStateException("HomeRenderInternal observeIdleWrapHomeRender must run in main thread.");
        }
    }

    public static void e() {
        if (!k) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f();
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Startup).post("HomeRenderInternal#notifyHomeRendered", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.f();
                }
            });
        }
    }

    public static void f() {
        if (h) {
            return;
        }
        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.HomeRender", "HomeRenderInternal收到外部通知首页绘制完成消息.", new Object[0]);
        g = true;
        InterfaceC0444a interfaceC0444a = j;
        if (interfaceC0444a != null) {
            interfaceC0444a.a();
        }
    }
}
