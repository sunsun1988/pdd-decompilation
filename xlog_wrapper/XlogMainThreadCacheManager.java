package com.xunmeng.pinduoduo.xlog_wrapper;

import android.os.Looper;
import com.tencent.mars.xlog.XLoggerInfo;
import com.tencent.mars.xlog.Xlog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogMainThreadCacheManager implements com.xunmeng.pinduoduo.be.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26262a;
    private static final AtomicBoolean e = new AtomicBoolean(false);
    private final Object f = new Object();
    private ArrayList<XLoggerInfo> g = new ArrayList<>();
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private long k = 0;
    private XlogMainThreadCacheConfig l = new XlogMainThreadCacheConfig();

    private void m() {
        if (com.android.efix.d.c(new Object[0], this, f26262a, false, 18997).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        XlogMainThreadCacheConfig xlogMainThreadCacheConfig = this.l;
        if (xlogMainThreadCacheConfig != null && this.j < xlogMainThreadCacheConfig.reportCountLimit && this.k + xlogMainThreadCacheConfig.reportInterval < currentTimeMillis) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076ed\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.h), Integer.valueOf(this.i), Long.valueOf(this.k), Integer.valueOf(this.j));
            this.k = currentTimeMillis;
            this.j++;
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            l.K(hashMap3, "flush_total_count", Long.valueOf(this.h));
            l.K(hashMap3, "consume_total_count", Long.valueOf(this.i));
            l.K(hashMap3, "report_count", Long.valueOf(this.j));
            ITracker.PMMReport().customReport(new c.a().q(91486L).l(hashMap).o(hashMap3).n(hashMap2).v());
        }
    }

    public void b() {
        if (!com.android.efix.d.c(new Object[0], this, f26262a, false, 18993).f1422a && e.compareAndSet(false, true)) {
            Xlog.setMainThreadCacheInterface(this);
            c(AbTest.getStringValue("exp_xlog_main_thread_cache_config_70000", com.pushsdk.a.d), true);
            AbTest.registerKeyChangeListener("exp_xlog_main_thread_cache_config_70000", false, new com.xunmeng.core.ab.api.d() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.XlogMainThreadCacheManager.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f26263a;

                @Override // com.xunmeng.core.ab.api.b
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f26263a, false, 18986).f1422a) {
                        return;
                    }
                    XlogMainThreadCacheManager.this.c(AbTest.getStringValue("exp_xlog_main_thread_cache_config_70000", com.pushsdk.a.d), false);
                }
            });
        }
    }

    public void c(String str, boolean z) {
        boolean z2;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f26262a, false, 18994).f1422a) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (str != null && !str.isEmpty()) {
            if (!z2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dB\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
            }
            XlogMainThreadCacheConfig xlogMainThreadCacheConfig = (XlogMainThreadCacheConfig) JSONFormatUtils.fromJson(str, XlogMainThreadCacheConfig.class);
            if (xlogMainThreadCacheConfig != null) {
                try {
                    this.l = xlogMainThreadCacheConfig;
                    Xlog.setWriterConcurrentThreshold(xlogMainThreadCacheConfig.writerCounterThreshold);
                } catch (NumberFormatException unused) {
                    if (!z2) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00076e5", "0");
                    }
                }
            } else if (!z2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00076e6", "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.be.a
    public void notifyCacheMainThreadLog(XLoggerInfo xLoggerInfo) {
        if (!com.android.efix.d.c(new Object[]{xLoggerInfo}, this, f26262a, false, 18995).f1422a && xLoggerInfo != null) {
            synchronized (this.f) {
                this.g.add(xLoggerInfo);
            }
            HandlerBuilder.shareHandler(ThreadBiz.BC).post("XlogMainThreadCacheManager#notifyCacheMainThreadLog", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.XlogMainThreadCacheManager.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f26264a;

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26264a, false, 18991);
                    if (c.f1422a) {
                        return (String) c.b;
                    }
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26264a, false, 18989);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    return z.a(this);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f26264a, false, 18988).f1422a) {
                        return;
                    }
                    XlogMainThreadCacheManager.this.d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class XlogMainThreadCacheConfig {
        public static com.android.efix.a efixTag;
        int reportCountLimit;
        int reportInterval;
        int writerCounterThreshold;

        private XlogMainThreadCacheConfig() {
            this.writerCounterThreshold = -1;
            this.reportInterval = 10000;
            this.reportCountLimit = 1000;
        }
    }

    public void d() {
        XlogMainThreadCacheManager xlogMainThreadCacheManager = this;
        if (com.android.efix.d.c(new Object[0], xlogMainThreadCacheManager, f26262a, false, 18996).f1422a) {
            return;
        }
        synchronized (xlogMainThreadCacheManager.f) {
            if (xlogMainThreadCacheManager.g.isEmpty()) {
                return;
            }
            int v = l.v(xlogMainThreadCacheManager.g);
            ArrayList<XLoggerInfo> arrayList = xlogMainThreadCacheManager.g;
            xlogMainThreadCacheManager.g = new ArrayList<>();
            Iterator V = l.V(arrayList);
            while (V.hasNext()) {
                XLoggerInfo xLoggerInfo = (XLoggerInfo) V.next();
                Xlog.logWriteMainLogFlush(xLoggerInfo.level, xLoggerInfo.time, xLoggerInfo.biz, xLoggerInfo.tag, xLoggerInfo.filename, xLoggerInfo.funcname, xLoggerInfo.line, xLoggerInfo.pid, xLoggerInfo.tid, xLoggerInfo.maintid, xLoggerInfo.log);
                xlogMainThreadCacheManager = this;
                v = v;
            }
            xlogMainThreadCacheManager.h += v;
            xlogMainThreadCacheManager.i++;
            m();
        }
    }
}
