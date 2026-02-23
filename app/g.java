package com.xunmeng.pinduoduo.app;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.aimi.android.common.util.p;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aj;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g implements Printer {
    private long j;
    private long k;
    private int l;
    private final Map<String, String> i = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f6784a = false;
    private Runnable m = new Runnable() { // from class: com.xunmeng.pinduoduo.app.g.1
        @Override // java.lang.Runnable
        public void run() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xj", "0");
            if (g.this.f6784a) {
                return;
            }
            g.this.d();
            g.this.f();
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final g f6788a = new g();
    }

    public static long e() {
        if (Build.VERSION.SDK_INT >= 24) {
            return Process.getStartElapsedRealtime();
        }
        return com.aimi.android.common.build.b.f884a;
    }

    public static boolean h(Map<String, String> map, Map<String, Long> map2) {
        if (!TextUtils.equals("0", (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "splash_advert_visible"))) {
            PLog.logI("MainLooperMonitor", "checkInvalid, SHOW_SPLASH_ADVERT is " + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "splash_advert_visible")), "0");
            return true;
        }
        return false;
    }

    private void n() {
        this.i.clear();
    }

    private void o(Map<String, String> map, HashMap<String, Long> hashMap) {
        if (com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.bridge.a.e()) {
            PLog.logI("MainLooperMonitor", "report main loop, payload.size =" + (hashMap.size() + com.xunmeng.pinduoduo.aop_defensor.l.M(map)), "0");
            for (Map.Entry<String, Long> entry : hashMap.entrySet()) {
                PLog.logI("MainLooperMonitor", "key = " + entry.getKey() + ", value = " + entry.getValue(), "0");
            }
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                PLog.logI("MainLooperMonitor", "key = " + entry2.getKey() + ", value = " + entry2.getValue(), "0");
            }
        }
    }

    private HashMap<String, Long> p(Map<String, Long> map) {
        HashMap<String, Long> hashMap = new HashMap<>();
        q(map, hashMap, "splash_finish");
        q(map, hashMap, "home_activity_create_start");
        q(map, hashMap, "home_default_fragment_execute_begin");
        q(map, hashMap, "home_fragment_onResume_end");
        q(map, hashMap, "home_default_fragment_onResume_end");
        q(map, hashMap, "home_activity_visible");
        r(map, hashMap, "splash_finish_to_home_start_ct", "home_activity_create_start", "splash_finish");
        r(map, hashMap, "home_fragment_draw_ui_ct", "home_default_fragment_execute_begin", "home_fragment_onResume_end");
        r(map, hashMap, "home_ui_ct", "home_activity_visible", "home_default_fragment_onResume_end");
        return hashMap;
    }

    public void c() {
        if (!com.xunmeng.pinduoduo.e.e.c("main_looper_5410", false)) {
            return;
        }
        long e = e();
        this.j = e;
        if (e > 0) {
            aj.a().b(this);
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).postDelayed("MainLooperMonitor#mainLoop", this.m, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        }
    }

    public void g() {
        Object obj;
        Object obj2;
        String str = "0";
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071XJ", "0");
        Map<String, String> e = com.xunmeng.pinduoduo.q.b.a().e();
        Map<String, Long> d = com.xunmeng.pinduoduo.q.b.a().d();
        if (h(e, d)) {
            n();
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.i);
        if (!com.aimi.android.common.util.d.c(NewBaseApplication.getContext())) {
            obj = "0";
        } else {
            obj = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isFirstOpen", obj);
        if (!com.aimi.android.common.util.d.g()) {
            obj2 = "0";
        } else {
            obj2 = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_upgrade", obj2);
        if (com.aimi.android.common.build.a.p) {
            str = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_patch_apk", str);
        HashMap<String, Long> p = p(d);
        ITracker.cmtKV().G(10762L, hashMap, p);
        n();
        o(hashMap, p);
    }

    @Override // android.util.Printer
    public void println(String str) {
        if (this.f6784a) {
            return;
        }
        if (!p.f1125a) {
            d();
            f();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.i) > 100) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xn", "0");
            d();
            n();
        } else if (str.startsWith(">>>>> Dispatching")) {
            PLog.logI("MainLooperMonitor", str, "0");
            this.k = SystemClock.elapsedRealtime();
        } else if (str.startsWith("<<<<< Finished")) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.k;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.j;
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            this.l++;
            String str2 = str + ", consume = " + elapsedRealtime + ", total = " + elapsedRealtime2 + ", currentThreadTimeMillis = " + currentThreadTimeMillis;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, Integer.toString(this.l), str2);
            PLog.logI("MainLooperMonitor", str2, "0");
        }
    }

    private void q(Map<String, Long> map, HashMap<String, Long> hashMap, String str) {
        Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (l != null && com.xunmeng.pinduoduo.aop_defensor.p.c(l) > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, str, Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c(l) - this.j));
        }
    }

    private void r(Map<String, Long> map, HashMap<String, Long> hashMap, String str, String str2, String str3) {
        Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2);
        Long l2 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str3);
        if (l != null && com.xunmeng.pinduoduo.aop_defensor.p.c(l) > 0 && l2 != null && com.xunmeng.pinduoduo.aop_defensor.p.c(l2) > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, str, Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c(l) - com.xunmeng.pinduoduo.aop_defensor.p.c(l2)));
        }
    }

    public void d() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).post("MainLooperMonitor#mainLoop", new Runnable() { // from class: com.xunmeng.pinduoduo.app.g.2
            @Override // java.lang.Runnable
            public void run() {
                aj.a().c(g.this);
            }
        });
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).removeCallbacks(this.m);
        this.f6784a = true;
    }

    public void f() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).post("MainLooperMonitor#mainLoop", new Runnable() { // from class: com.xunmeng.pinduoduo.app.g.3
            @Override // java.lang.Runnable
            public void run() {
                g.this.g();
            }
        });
    }

    public static g b() {
        return a.f6788a;
    }
}
