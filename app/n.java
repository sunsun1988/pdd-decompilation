package com.xunmeng.pinduoduo.app;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.c(new com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i() { // from class: com.xunmeng.pinduoduo.app.n.1
            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
            public void a(boolean z) {
                String str;
                Object[] objArr = new Object[2];
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                objArr[0] = str;
                objArr[1] = com.aimi.android.common.build.b.c;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071XE\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
            public void b(boolean z) {
                String str;
                Object[] objArr = new Object[2];
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                objArr[0] = str;
                objArr[1] = com.aimi.android.common.build.b.c;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071XF\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                n.b();
                com.xunmeng.pinduoduo.apollo.a.l().w("coldStartUp.cold_startup_complete_component_delay_millis", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.app.n.1.1
                    @Override // com.xunmeng.pinduoduo.apollo.g.f
                    public void onConfigChanged(String str2, String str3, String str4) {
                        n.b();
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
            public void c(boolean z) {
                String str;
                Object[] objArr = new Object[2];
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                objArr[0] = str;
                objArr[1] = com.aimi.android.common.build.b.c;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071XV\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            }
        });
    }

    public static void b() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "StartupStageComponentConfigUpdater#refreshStartupComponentDelayConfig", new Runnable() { // from class: com.xunmeng.pinduoduo.app.n.2
            @Override // java.lang.Runnable
            public void run() {
                n.d();
                n.f();
                n.h();
            }
        });
    }

    public static long c() {
        return com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_complete_component_delay_millis", 5000L);
    }

    public static void d() {
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("coldStartUp.cold_startup_complete_component_delay_millis", String.valueOf(5000L)), 5000L);
        long j = com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_complete_component_delay_millis", 5000L);
        if (f != j) {
            PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_complete_component_delay_millis变化: " + j + " -> " + f, "0");
            com.xunmeng.pinduoduo.e.c.a().putLong("coldStartUp.cold_startup_complete_component_delay_millis", f);
            return;
        }
        PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_complete_component_delay_millis没有变化: " + j, "0");
    }

    public static long e() {
        return com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_idle_component_delay_millis", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    public static void f() {
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("coldStartUp.cold_startup_idle_component_delay_millis", String.valueOf((long) VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)), VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        long j = com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_idle_component_delay_millis", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        if (f != j) {
            PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_idle_component_delay_millis变化: " + j + " -> " + f, "0");
            com.xunmeng.pinduoduo.e.c.a().putLong("coldStartUp.cold_startup_idle_component_delay_millis", f);
            return;
        }
        PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_idle_component_delay_millis没有变化: " + j, "0");
    }

    public static long g() {
        return com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_user_idle_component_delay_millis", 30000L);
    }

    public static void h() {
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("coldStartUp.cold_startup_user_idle_component_delay_millis", String.valueOf(30000L)), 30000L);
        long j = com.xunmeng.pinduoduo.e.c.a().getLong("coldStartUp.cold_startup_user_idle_component_delay_millis", 30000L);
        if (f != j) {
            PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_user_idle_component_delay_millis变化: " + j + " -> " + f, "0");
            com.xunmeng.pinduoduo.e.c.a().putLong("coldStartUp.cold_startup_user_idle_component_delay_millis", f);
            return;
        }
        PLog.logI("StartupComponent.Config", "启动完成或者接收到Config回调, coldStartUp.cold_startup_user_idle_component_delay_millis没有变化: " + j, "0");
    }
}
