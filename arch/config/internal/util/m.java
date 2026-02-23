package com.xunmeng.pinduoduo.arch.config.internal.util;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8244a;
    private static PddHandler h;
    private static Runnable i;
    private static long j;
    private static long k;
    private static String l;
    private static boolean m;
    private static long n;
    private static AtomicBoolean o = new AtomicBoolean(false);
    private static Object p = new Object();
    private static int q;

    public static void d() {
        h.removeCallbacks(i);
    }

    public static synchronized void e() {
        synchronized (m.class) {
            long currentTimeMillis = System.currentTimeMillis();
            if (r()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072pb", "0");
                return;
            }
            d();
            if (f8244a) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072pc", "0");
                return;
            }
            try {
            } catch (Exception e) {
                Logger.e("PinRC.TimeTask", "getUpdateTaskInterval exception", e);
            }
            if (!g()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072pg", "0");
                return;
            }
            String t = com.xunmeng.pinduoduo.arch.config.m.j().t("config.gateway_update_time_check", "{\"gatewayUpdateCheckInterval\":300000,\"localTaskCheckInterval\":5000,\"openTimeCheck\":true}");
            if (n == 0 || !l.equals(t)) {
                n = new JSONObject(t).optInt("gatewayUpdateCheckInterval", 300000);
            }
            int t2 = t();
            double random = Math.random();
            double d = n - t2;
            Double.isNaN(d);
            double d2 = random * d;
            double d3 = t2;
            Double.isNaN(d3);
            long j2 = (long) (d2 + d3);
            s(j2);
            Logger.logI("PinRC.TimeTask", "startTime delayTime: " + n + " random time: " + j2 + " cost time: " + (System.currentTimeMillis() - currentTimeMillis), "0");
        }
    }

    public static boolean g() {
        String t = com.xunmeng.pinduoduo.arch.config.m.j().t("config.gateway_update_time_check", "{\"gatewayUpdateCheckInterval\":300000,\"localTaskCheckInterval\":5000,\"openTimeCheck\":true}");
        String str = l;
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, t)) {
            return m;
        }
        try {
            m = com.xunmeng.pinduoduo.aop_defensor.k.a(t).optBoolean("openTimeCheck", false);
            Logger.logI("PinRC.TimeTask", "isOpenTimeCheck openTimeCheck: " + m, "0");
            if (!m) {
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("time_task_has_init", false);
            }
            l = t;
            return m;
        } catch (JSONException e) {
            Logger.e("PinRC.TimeTask", "isOpenTimeCheck exception", e);
            return false;
        }
    }

    private static boolean r() {
        if (h == null) {
            return true;
        }
        return false;
    }

    private static void s(long j2) {
        h.postDelayed("RemoteConfig#postDelay", i, j2);
    }

    private static int t() {
        if (q == 0) {
            try {
                q = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.arch.config.m.j().t("config.gateway_update_time_check", "{\"gatewayUpdateCheckInterval\":300000,\"localTaskCheckInterval\":5000,\"openTimeCheck\":true}")).optInt("localTaskCheckInterval", 5000);
            } catch (JSONException e) {
                Logger.e("PinRC.TimeTask", "getUpdateTaskInterval exception", e);
                q = 5000;
            }
        }
        return q;
    }

    public static void f() {
        long currentTimeMillis = System.currentTimeMillis();
        if (!f8244a && com.xunmeng.pinduoduo.arch.config.internal.d.b().h("time_task_has_init", true) && o.get() && currentTimeMillis - j > t() && com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            synchronized (p) {
                j = currentTimeMillis;
            }
            e();
        }
    }

    public void b() {
        k = (long) (Math.random() * 300000.0d);
        ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#initConfigAsync", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.util.m.1
            @Override // java.lang.Runnable
            public void run() {
                m.this.c();
            }
        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + k, TimeUnit.MILLISECONDS);
        Logger.logI("PinRC.TimeTask", "initAsync startRandomTime : " + k, "0");
    }

    public void c() {
        try {
            if (!g()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072pa", "0");
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("time_task_has_init", false);
                return;
            }
            if (!com.xunmeng.pinduoduo.arch.config.internal.d.b().h("time_task_has_init", true)) {
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("time_task_has_init", true);
            }
            h = ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS);
            i = new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.util.m.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!m.f8244a && com.xunmeng.pinduoduo.arch.config.m.d().o()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072oX", "0");
                        com.xunmeng.pinduoduo.arch.config.m.j().O();
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "config_check_update");
                        HashMap hashMap2 = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "queryCvvRequest");
                        com.xunmeng.pinduoduo.arch.config.m.d().c(10880L, hashMap2, hashMap, null);
                        m.e();
                    } else if (m.f8244a) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pn", "0");
                        m.d();
                    }
                }
            };
            e();
            o.compareAndSet(false, true);
        } catch (Exception e) {
            Logger.e("PinRC.TimeTask", "init exception", e);
        }
    }
}
