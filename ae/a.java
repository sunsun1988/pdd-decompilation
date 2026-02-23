package com.xunmeng.pinduoduo.ae;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static boolean g = true;

    /* renamed from: a  reason: collision with root package name */
    public volatile long f6167a;
    public b b;
    public final LinkedBlockingQueue<Runnable> c;
    private volatile boolean f;
    private Runnable h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ae.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0332a {

        /* renamed from: a  reason: collision with root package name */
        static a f6169a = new a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    static class b {
        @SerializedName("interval_time")

        /* renamed from: a  reason: collision with root package name */
        long f6170a = 5000;
        @SerializedName("cold_time")
        long b = 30000;

        b() {
        }
    }

    private a() {
        this.f = false;
        this.h = new Runnable() { // from class: com.xunmeng.pinduoduo.ae.a.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        long currentTimeMillis = a.this.b.f6170a - (System.currentTimeMillis() - a.this.f6167a);
                        if (currentTimeMillis > 0) {
                            Logger.logI("MRS.ResourceManagerQueue", "sleep: " + currentTimeMillis, "0");
                            SystemClock.sleep(currentTimeMillis);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ZR", "0");
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("ResourceManagerQueue", a.this.c.take());
                        a.this.f6167a = System.currentTimeMillis();
                    } catch (Throwable th) {
                        Logger.logE("MRS.ResourceManagerQueue", l.r(th), "0");
                    }
                }
            }
        };
        this.c = new LinkedBlockingQueue<>();
        b bVar = (b) JSONFormatUtils.fromJson(m.j().t("notify.config_float_window_show_interval_5630", null), b.class);
        this.b = bVar;
        if (bVar == null) {
            this.b = new b();
        }
    }

    private void i() {
        boolean z;
        if (!TextUtils.equals("true", m.j().y("ab_enable_change_resource_queue_6100", "false")) && !com.aimi.android.common.build.a.f883a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ThreadPool.getInstance().getSmartExecutor(SubThreadBiz.FloatWindow).execute("MRS#startLoopThread2", this.h);
        } else {
            ThreadPool.getInstance().obtainSubExecutor(SubThreadBiz.FloatWindow).execute(ThreadBiz.CS, "MRS#startLoopThread", this.h);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007458", "0");
    }

    public int e(Runnable runnable) {
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.y("notification.skip_float_window_queue", false))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ZS", "0");
            runnable.run();
            return 0;
        } else if (!g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000740r", "0");
            return 2;
        } else {
            Logger.logI("MRS.ResourceManagerQueue", "process: " + PddActivityThread.currentProcessName(), "0");
            synchronized (this) {
                if (!AbTest.instance().isFlowControl("ab_manage_float_window_with_queue", true)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007412", "0");
                    if (System.currentTimeMillis() - this.f6167a >= this.b.b) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("ResourceManagerQueue#enqueue", runnable);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000741C", "0");
                        this.f6167a = System.currentTimeMillis();
                        return 0;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007429", "0");
                    return 2;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000742K", "0");
                if (this.c.isEmpty() && System.currentTimeMillis() - this.f6167a >= this.b.f6170a) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("ResourceManagerQueue#enqueue", runnable);
                    this.f6167a = System.currentTimeMillis();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000741C", "0");
                    return 0;
                }
                Logger.logI("MRS.ResourceManagerQueue", "invalid time to run, enqueue, cur size: " + this.c.size(), "0");
                this.c.put(runnable);
                if (!this.f) {
                    i();
                    this.f = true;
                }
                return 1;
            }
        }
    }

    public static a d() {
        return C0332a.f6169a;
    }
}
