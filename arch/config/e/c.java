package com.xunmeng.pinduoduo.arch.config.e;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static int f = -1;
    private Boolean g = null;
    private final AtomicInteger k = new AtomicInteger(1);
    private final AtomicBoolean l = new AtomicBoolean(false);
    private final AtomicInteger m = new AtomicInteger(0);
    private static final boolean h = a.v();

    /* renamed from: a  reason: collision with root package name */
    public static List<com.xunmeng.pinduoduo.arch.config.bean.b> f8152a = new ArrayList();
    private static volatile c i = null;
    private static long j = -1;

    private synchronized boolean t() {
        if (!h) {
            return true;
        }
        if (this.g == null) {
            this.g = Boolean.valueOf(m.j().x("ab_report_mango_core_cost_5510", false));
        }
        return !p.g(this.g);
    }

    public synchronized void d(long j2, long j3, String str) {
        if (t()) {
            return;
        }
        if (this.k.get() > 10) {
            return;
        }
        p();
        q(SystemClock.elapsedRealtime() - j2, SystemClock.currentThreadTimeMillis() - j3, str, this.k.get());
        if (this.k.incrementAndGet() > 10) {
            n();
        }
    }

    public synchronized void e(long j2) {
        if (t()) {
            return;
        }
        if (this.m.get() >= 100) {
            this.m.set(0);
        }
        if (this.m.incrementAndGet() % 100 != 1) {
            return;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072qa\u0005\u0007%s", "0", Integer.valueOf(this.m.get()));
        s(j2);
    }

    public static c b() {
        if (i == null) {
            synchronized (c.class) {
                if (i == null) {
                    i = new c();
                }
            }
        }
        return i;
    }

    private void p() {
        if (this.l.get()) {
            return;
        }
        this.l.set(true);
        HashMap hashMap = new HashMap(1);
        HashMap hashMap2 = new HashMap(4);
        long j2 = j;
        if (j2 > 0) {
            l.I(hashMap, "cost_sdk_init", Long.valueOf(j2));
            l.I(hashMap2, "type_cost", "sdk_init");
            l.I(hashMap2, "performance_improvement_version", "1");
            int i2 = f;
            if (i2 > -1) {
                l.I(hashMap2, "data_init", String.valueOf(i2));
            }
            HashMap hashMap3 = new HashMap();
            l.I(hashMap3, "is_process_start_by_user", String.valueOf(m.d().l()));
            r(hashMap3, hashMap2, hashMap);
        }
    }

    private void q(long j2, long j3, String str, int i2) {
        HashMap hashMap = new HashMap(1);
        HashMap hashMap2 = new HashMap(7);
        if (j2 >= 0) {
            l.I(hashMap, "cost_read_first_config", Long.valueOf(j2));
            l.I(hashMap, "threadCpuCostTime", Long.valueOf(j3));
            if (!TextUtils.isEmpty(str)) {
                l.I(hashMap2, "first_config_key", str);
            }
            int i3 = f;
            if (i3 > -1) {
                l.I(hashMap2, "data_init", String.valueOf(i3));
            }
            l.I(hashMap2, "type_cost", "read_first_config");
            l.I(hashMap2, "first_config_num", String.valueOf(i2));
            l.I(hashMap2, "performance_improvement_version", "1");
            HashMap hashMap3 = new HashMap();
            if (i2 >= 0) {
                l.I(hashMap3, "count", String.valueOf(i2));
            }
            l.I(hashMap3, "is_process_start_by_user", String.valueOf(m.d().l()));
            r(hashMap3, hashMap2, hashMap);
        }
        Logger.logD("PinRC.CoreCostMonitor", "reportReadConfig. initType: %s; sdkInitCost: %sms; readFirstConfigCost: %sms; firstConfigNum: %s, firstConfigKey: %s, threadCpuCost: %d. ", "0", Integer.valueOf(f), Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i2), str, Long.valueOf(j3));
    }

    private static void r(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        com.xunmeng.pinduoduo.arch.config.bean.b bVar = new com.xunmeng.pinduoduo.arch.config.bean.b();
        bVar.e(map);
        bVar.i(map2);
        bVar.g(map3);
        f8152a.add(bVar);
    }

    private void s(long j2) {
        HashMap hashMap = new HashMap(1);
        l.I(hashMap, "cost_gateway", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        HashMap hashMap2 = new HashMap(2);
        l.I(hashMap2, "type_cost", "gateway");
        l.I(hashMap2, "performance_improvement_version", "1");
        m.d().c(10177L, null, hashMap2, hashMap);
    }

    private void o() {
        ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#CoreCostReport", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.e.c.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator V = l.V(c.f8152a);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.arch.config.bean.b bVar = (com.xunmeng.pinduoduo.arch.config.bean.b) V.next();
                    if (bVar != null) {
                        Logger.logD("PinRC.CoreCostMonitor", "report tagMap: " + bVar.d() + " extraMap: " + bVar.h() + " costTimeMap: " + bVar.f(), "0");
                        m.d().c(10177L, bVar.d(), bVar.h(), bVar.f());
                    }
                }
                c.f8152a.clear();
            }
        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
    }

    private void n() {
        o();
    }

    public static void c(long j2) {
        j = j2;
    }
}
