package com.xunmeng.pinduoduo.app;

import android.app.Application;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Application application, boolean z) {
        if (!z) {
            return;
        }
        ThreadPool.getInstance().singleTask(ThreadBiz.Startup, "ApplicationPreload#preload1", new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.1
            @Override // java.lang.Runnable
            public void run() {
                o.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Application application, boolean z) {
        if (!z) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("app_task_hybrid_init_start");
        f(application);
        com.xunmeng.pinduoduo.q.b.a().l("app_task_hybrid_init_end");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Application application, boolean z) {
        if (!z) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("app_task_async_preload_start");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.3
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.e.c.a().putLong(com.pushsdk.a.d, 0L);
                com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.Startup, "splash").f();
                f.getInt("privacy_policy_accepted_4801", 0);
                f.putBoolean(com.pushsdk.a.d, false);
                com.xunmeng.pinduoduo.sensitive_api.e.b.d();
                com.xunmeng.pinduoduo.e.i.b("exp_popup_switch_foreground_rule_6160", "true");
                com.xunmeng.pinduoduo.basekit.util.e.a();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071X0", "0");
            }
        });
        arrayList.add(new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.4
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apollo.a.l().y("operation.splash_materials", com.pushsdk.a.d);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xx", "0");
            }
        });
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "ApplicationPreload#preload3", (Runnable) V.next());
        }
        com.xunmeng.pinduoduo.q.b.a().l("app_task_async_preload_end");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Application application, boolean z) {
        if (!z) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(m.a(application));
        if (com.aimi.android.common.build.b.v() && !TextUtils.isEmpty(com.aimi.android.common.build.b.s())) {
            arrayList.add(new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.5
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.at.a.a().b(0);
                    g.b().c();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xw", "0");
                }
            });
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "ApplicationPreload#preloadOnCreate", (Runnable) V.next());
        }
    }

    private static void f(final Application application) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "ApplicationPreload#preloadStartup", new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.2
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.rocket.biz.a.a(application);
                com.xunmeng.pinduoduo.appstartup.components.startupcomplete.c.c();
                n.e();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071X2", "0");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(Application application, boolean z) {
        ThreadPool.getInstance().singleTask(ThreadBiz.Startup, "ApplicationPreload#asyncExecuteTaskBySequence", new Runnable() { // from class: com.xunmeng.pinduoduo.app.d.6
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.router.b.c();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xv", "0");
            }
        });
    }
}
