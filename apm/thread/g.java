package com.xunmeng.pinduoduo.apm.thread;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.aw;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static long f6727a = 5000;
    public static final com.aimi.android.common.g.a b = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.apm.thread.g.2
        @Override // com.aimi.android.common.g.a
        public void onAppBackground() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VP", "0");
            aw.j(true);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppFront() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VQ", "0");
            aw.j(false);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppExit() {
        }

        @Override // com.aimi.android.common.g.a
        public void onAppStart() {
        }
    };
    private static long e = 60000;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static boolean j;

    public static void c(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VT", "0");
        p();
        k(context);
        l();
        m();
    }

    private static void l() {
        if (f) {
            d.c();
        }
        if (i) {
            ConcurrencyMonitor.d();
        }
        f.b();
    }

    private static void m() {
        Logger.logI("ThreadMonitorV2", "pollSchedule randomDelay:" + f6727a, "0");
        if (f || g || h) {
            ThreadPool.getInstance().periodTask(ThreadBiz.Papm, "ThreadMonitorV2#pollSchedule", h.f6728a, f6727a, e);
        }
    }

    private static void n() {
        if (f) {
            d.c();
        }
        if (g) {
            ThreadCountMonitor.c();
        }
        if (h) {
            com.xunmeng.pinduoduo.apm.thread.looper.b.b();
        }
    }

    private static void o() {
        if (j) {
            return;
        }
        j = true;
        ThreadCountMonitor.b();
        com.xunmeng.pinduoduo.apm.thread.looper.b.a();
    }

    private static void p() {
        com.xunmeng.pinduoduo.app_status.c.b(new com.xunmeng.pinduoduo.app_status.f() { // from class: com.xunmeng.pinduoduo.apm.thread.g.1
            @Override // com.xunmeng.pinduoduo.app_status.f
            public void b(boolean z) {
                Logger.logI("ThreadMonitorV2", "isAppForward " + z, "0");
                aw.j(z ^ true);
                com.xunmeng.pinduoduo.app_status.c.c(g.b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        o();
        n();
    }

    private static void k(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String configuration = Configuration.getInstance().getConfiguration("apm.thread_polling_config", null);
        Logger.logI("ThreadMonitorV2", "config =" + configuration, "0");
        Random random = new Random();
        int i3 = 60000;
        if (!TextUtils.isEmpty(configuration)) {
            try {
                JSONObject jSONObject = new JSONObject(configuration);
                i3 = jSONObject.optInt("polling_interval", 60000);
                int optInt = jSONObject.optInt("thread_task_sampling", 1);
                int optInt2 = jSONObject.optInt("thread_count_sampling", 1);
                jSONObject.optInt("thread_pool_sampling", 1);
                int optInt3 = jSONObject.optInt("thread_looper_sampling", 1);
                int optInt4 = jSONObject.optInt("concurrency_monitor_sampling", 1);
                boolean z4 = false;
                if (random.nextInt(optInt) == 1 && AbTest.instance().isFlowControl("ab_stat_threadpool_tasks_59900", false)) {
                    z = true;
                } else {
                    z = false;
                }
                f = z;
                if (!aw.e) {
                    if (com.aimi.android.common.build.b.i()) {
                        i2 = 1;
                    } else {
                        i2 = 3;
                    }
                    if (random.nextInt(i2 * optInt2) != 1 || !AbTest.instance().isFlowControl("ab_stat_thread_59700", true)) {
                        z2 = false;
                        g = z2;
                        if (random.nextInt(optInt3) != 1 && AbTest.instance().isFlowControl("ab_stat_thread_looper_59300", true)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        h = z3;
                        if (random.nextInt(optInt4) == 1 && AbTest.instance().isFlowControl("ab_concurrency_monitor_59300", true)) {
                            z4 = true;
                        }
                        i = z4;
                    }
                }
                z2 = true;
                g = z2;
                if (random.nextInt(optInt3) != 1) {
                }
                z3 = false;
                h = z3;
                if (random.nextInt(optInt4) == 1) {
                    z4 = true;
                }
                i = z4;
            } catch (Throwable th) {
                Logger.e("ThreadMonitorV2", "loadConfig", th);
            }
        }
        if (com.aimi.android.common.build.a.f883a) {
            f = true;
            g = true;
            h = true;
            i = true;
        }
        if (5000 <= i3 && i3 <= 600000) {
            e = i3;
        }
        if (aw.e) {
            e = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        }
        f6727a = (random.nextInt(10) + 1) * 5000;
        if (f) {
            d.b();
        }
        if (g) {
            ThreadCountMonitor.d(context);
        }
    }
}
