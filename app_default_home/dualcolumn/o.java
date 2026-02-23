package com.xunmeng.pinduoduo.app_default_home.dualcolumn;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    private static final AtomicBoolean f = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicLong f7181a = new AtomicLong(-1);
    private static AtomicBoolean g = new AtomicBoolean(true);

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f7183a;
        long b;
        long c;
        long d;
        boolean e;
    }

    public static boolean b() {
        boolean andSet = g.getAndSet(false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000721q\u0005\u0007%s", "0", Boolean.valueOf(andSet));
        return andSet;
    }

    public static void c(long j) {
        f.set(true);
        f7181a.set(j);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000721r", "0");
    }

    public static boolean d() {
        return f.get();
    }

    public static void e(final a aVar) {
        if (aVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.c(new com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.o.1
            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
            public void c(boolean z) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Home, "DefaultHomePresenter#reportReqParamsPerf", com.xunmeng.pinduoduo.home.base.util.g.f(new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.o.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Object obj;
                        Object[] objArr = new Object[4];
                        objArr[0] = "preload";
                        String str = "1";
                        if (com.xunmeng.pinduoduo.app_default_home.util.c.n()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        objArr[1] = obj;
                        objArr[2] = "hasPreloaded";
                        if (!a.this.e) {
                            str = "0";
                        }
                        objArr[3] = str;
                        Map<String, String> a2 = com.xunmeng.pinduoduo.home.base.util.j.a(objArr);
                        long j = o.f7181a.get();
                        Map<String, Long> a3 = com.xunmeng.pinduoduo.home.base.util.j.a("totalDur", Long.valueOf(a.this.b), "isHomeFirstLoadMmkvDur", Long.valueOf(a.this.c), "legoDur", Long.valueOf(a.this.d));
                        if (j >= 0) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(a3, "preloadDur", Long.valueOf(j));
                        }
                        ITracker.PMMReport().customReport(new c.a().q(90836L).l(a2).o(a3).v());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000721V\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", 90836L, a2, a3);
                    }
                }));
            }
        });
    }
}
