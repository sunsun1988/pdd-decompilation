package com.xunmeng.pinduoduo.app_push_empower.top.strategy;

import android.app.Notification;
import android.os.Message;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.helper.MonikaHelper;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements c {
    private volatile long p = 0;
    private final Map<Integer, com.xunmeng.pinduoduo.app_push_empower.top.d> o = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final PddHandler f7727a = ThreadPool.getInstance().newHandler(ThreadBiz.CS, com.xunmeng.pinduoduo.app_push_base.a.a.a().b("onTopThread").getLooper(), new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_push_empower.top.strategy.a.1
        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            String str;
            Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "handleMessage:" + message.obj, "0");
            if (message.what == 10001) {
                if (!(message.obj instanceof com.xunmeng.pinduoduo.app_push_empower.top.d)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072eX", "0");
                    return;
                }
                com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) message.obj;
                a.this.f7727a.removeCallbacksAndMessages(dVar);
                if (!a.this.i(dVar.a())) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072eY", "0");
                    a.this.l(dVar.a());
                    return;
                }
                if (com.xunmeng.pinduoduo.app_push_empower.b.a.o()) {
                    boolean isScreenLocked = ScreenUtil.isScreenLocked();
                    if (isScreenLocked || com.xunmeng.pinduoduo.app_push_base.utils.a.a()) {
                        Object[] objArr = new Object[1];
                        if (isScreenLocked) {
                            str = "device locked";
                        } else {
                            str = "app on foreground";
                        }
                        objArr[0] = str;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072fr\u0005\u0007%s", "0", objArr);
                        long n = a.n();
                        a aVar = a.this;
                        if (isScreenLocked) {
                            n *= 2;
                        }
                        aVar.k(dVar, n);
                        return;
                    }
                } else if (!a.this.b()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fs", "0");
                    a.this.k(dVar, a.n() * 2);
                    return;
                }
                dVar.k().b();
            }
        }
    });

    private synchronized void q() {
        if (l.M(this.o) <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fC", "0");
            return;
        }
        long c = p.c(com.xunmeng.pinduoduo.app_push_base.b.b());
        long j = c - this.p;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072g6\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(c), Long.valueOf(this.p), Long.valueOf(j));
        if (j < com.xunmeng.pinduoduo.app_push_empower.b.a.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072g7", "0");
            return;
        }
        this.p = c;
        r();
    }

    public static long n() {
        long b = p.b(MonikaHelper.getExpValue("pinduoduo_Android.on_top_interval", 0).get());
        if (b == 0) {
            b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("resident_notification.return_top_gap", "60"));
            if (b <= 0) {
                b = 60;
            }
            Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[returnTopGap] config value:" + b, "0");
        } else {
            Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[returnTopGap] monika value:" + b, "0");
        }
        return b * 1000;
    }

    private void r() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gi", "0");
        for (com.xunmeng.pinduoduo.app_push_empower.top.d dVar : this.o.values()) {
            if (dVar != null) {
                int a2 = dVar.a();
                if (i(a2) && dVar.g()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072gj\u0005\u0007%d", "0", Integer.valueOf(a2));
                    this.f7727a.removeCallbacksAndMessages(dVar);
                    k(dVar, 0L);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void f(int i) {
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.o, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.h();
        this.p = p.c(com.xunmeng.pinduoduo.app_push_base.b.b());
        this.f7727a.removeCallbacksAndMessages(dVar);
        k(dVar, n());
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void g(int i) {
        this.o.remove(Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void h(int i, boolean z) {
        Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[cancelOnTop] id:" + i, "0");
        l(i);
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.o, Integer.valueOf(i));
        if (dVar != null) {
            dVar.k().c();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public boolean i(int i) {
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.o, Integer.valueOf(i));
        if (dVar == null) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.j()) {
            Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[canOnTopNow] ab false, id:" + i, "0");
            return false;
        } else if (AbTest.instance().isFlowControl("ab_push_refresh_check_showing_5540", true) && !com.xunmeng.pinduoduo.app_push_base.utils.c.b(i)) {
            Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[canOnTopNow] not showing, id:" + i, "0");
            return false;
        } else if (dVar.b() <= System.currentTimeMillis() || dVar.d() || !com.xunmeng.pinduoduo.app_push_base.b.c.b().d(dVar.a(), dVar.i(), dVar.c(), dVar.f())) {
            return false;
        } else {
            return true;
        }
    }

    public void k(com.xunmeng.pinduoduo.app_push_empower.top.d dVar, long j) {
        this.f7727a.sendMessageDelayed("DefaultTimerStrategy#sendOnTopMsg", this.f7727a.obtainMessage("DefaultTimerStrategy#sendOnTopMsg", 10001, dVar), j);
        Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[sendOnTopMsg] id:" + dVar.a() + ", delay:" + j, "0");
    }

    public void l(int i) {
        Logger.logI("Pdd.OnTop.DefaultTimerStrategy", "[unregisterOnTop] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_base.b.c.b().e(i);
        com.xunmeng.pinduoduo.app_push_empower.top.d remove = this.o.remove(Integer.valueOf(i));
        if (remove != null) {
            remove.e();
            this.f7727a.removeCallbacksAndMessages(remove);
        }
    }

    public boolean b() {
        if (!ScreenUtil.isScreenLocked()) {
            return true;
        }
        if (!RomOsUtil.d() && !AbTest.instance().isFlowControl("ab_push_refresh_check_lock_5530", true)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public boolean c(com.xunmeng.pinduoduo.app_push_empower.top.d dVar) {
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.j()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072eZ", "0");
            return false;
        }
        l.I(this.o, Integer.valueOf(dVar.a()), dVar);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void e(int i, Notification notification) {
        notification.when = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void m() {
        boolean i = com.xunmeng.pinduoduo.app_push_empower.b.a.i();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072fo\u0005\u0007%b", "0", Boolean.valueOf(i));
        if (i) {
            q();
        } else if (com.xunmeng.pinduoduo.app_push_empower.b.a.o()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fp", "0");
        } else {
            for (com.xunmeng.pinduoduo.app_push_empower.top.d dVar : this.o.values()) {
                if (dVar.g()) {
                    this.f7727a.removeCallbacksAndMessages(dVar);
                    k(dVar, 0L);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fq", "0");
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void d(int i, NotificationHelper.Builder builder) {
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public EOnTopStrategy j() {
        return EOnTopStrategy.DEFAULT_TIMER;
    }
}
