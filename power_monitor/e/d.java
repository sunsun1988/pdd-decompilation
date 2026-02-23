package com.xunmeng.pinduoduo.power_monitor.e;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_api.service.PowerSceneType;
import com.xunmeng.pinduoduo.power_monitor.c.f;
import com.xunmeng.pinduoduo.power_monitor.c.g;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import com.xunmeng.pinduoduo.power_monitor.data.h;
import com.xunmeng.pinduoduo.power_monitor.event.Event;
import com.xunmeng.pinduoduo.power_monitor.event.IEventListener;
import com.xunmeng.pinduoduo.power_monitor.event.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements IEventListener {

    /* renamed from: a  reason: collision with root package name */
    static final Lock f19548a = new ReentrantLock();
    private com.xunmeng.pinduoduo.power.base.a m;
    private ScheduledFuture<?> o;
    private c p;
    private final int[] n = {1, 2, 3, 4, 5};
    public final AtomicBoolean b = new AtomicBoolean();
    public final Map<String, com.xunmeng.pinduoduo.power_monitor.c.d> c = new ConcurrentHashMap();
    public final Map<String, h> d = new ConcurrentHashMap();
    private final boolean q = com.xunmeng.pinduoduo.power_monitor.utils.c.g();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f19552a = new d();
    }

    public void l(String str, String str2, h hVar, h hVar2) {
        Logger.logI("PowerStatsCore", "recordPowerData momentType == " + str + ", sceneFlag == " + str2, "0");
        PowerRecord powerRecord = new PowerRecord();
        powerRecord.setSceneInfo(str2);
        boolean f = com.xunmeng.pinduoduo.power.base.a.b.f();
        boolean i = com.xunmeng.pinduoduo.power.base.a.b.i();
        Logger.logI("PowerStatsCore", "checkCalcAvailableAb == " + f + ", enableCurrentReportAb == " + i, "0");
        double d = 0.0d;
        for (Map.Entry<String, com.xunmeng.pinduoduo.power_monitor.c.d> entry : this.c.entrySet()) {
            com.xunmeng.pinduoduo.power_monitor.c.d value = entry.getValue();
            if (f && !value.h()) {
                Logger.logI("PowerStatsCore", "return by calc not available " + value, "0");
                return;
            }
            d += value.m(hVar, hVar2, powerRecord);
        }
        powerRecord.createTime = hVar2.f19541a;
        powerRecord.duration = hVar.f19541a - hVar2.f19541a;
        powerRecord.totalPower = d;
        powerRecord.reportMoment = str;
        Long l = (Long) l.h(hVar.e.b, str2);
        if (l != null) {
            powerRecord.chargeDiff = p.c(l);
            if (i) {
                float f2 = ((((float) powerRecord.duration) * 1.0f) / 1000.0f) / 3600.0f;
                if (f2 > 0.0f) {
                    powerRecord.current = (((float) Math.abs(powerRecord.chargeDiff)) * 1.0f) / f2;
                }
            }
        }
        if (hVar.e.f19536a && hVar2.e.f19536a) {
            powerRecord.temperatureDiff = hVar.e.c - hVar2.e.c;
        }
        if (this.q) {
            powerRecord.serveCnt = hVar.e.f - hVar2.e.f;
            powerRecord.criticalCnt = hVar.e.e - hVar2.e.e;
            powerRecord.emergencyCnt = hVar.e.d - hVar2.e.d;
        }
        c cVar = this.p;
        if (cVar != null) {
            cVar.b(powerRecord);
        }
        boolean u = u();
        Logger.logI("PowerStatsCore", "reportPowerData result == " + u, "0");
    }

    private void r() {
        com.xunmeng.pinduoduo.power.base.a aVar;
        if (this.c.isEmpty() && (aVar = this.m) != null) {
            l.I(this.c, "cpu", new com.xunmeng.pinduoduo.power_monitor.c.c(aVar));
            l.I(this.c, "net", new f(this.m));
            l.I(this.c, "screen", new com.xunmeng.pinduoduo.power_monitor.c.h(this.m));
            l.I(this.c, "battery", new com.xunmeng.pinduoduo.power_monitor.c.b(this.m));
            if (com.xunmeng.pinduoduo.power.base.a.b.H()) {
                l.I(this.c, "other", new g(this.m));
            }
        }
    }

    private void s() {
        this.p = new c();
    }

    private String t(String str, String str2) {
        return str + "@" + str2;
    }

    private boolean u() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074B0", "0");
        c cVar = this.p;
        if (cVar == null) {
            return false;
        }
        return cVar.a();
    }

    public void f() {
        if (com.xunmeng.pinduoduo.power.base.a.b.a("PowerStatsCore")) {
            if (this.m == null) {
                this.m = new com.xunmeng.pinduoduo.power.base.a(NewBaseApplication.getContext());
            }
            r();
            this.o = ThreadPool.getInstance().periodTask(ThreadBiz.Papm, "PowerStatsCore#init", new Runnable() { // from class: com.xunmeng.pinduoduo.power_monitor.e.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.g();
                }
            }, com.xunmeng.pinduoduo.power_monitor.utils.b.a("PowerStatsCore"), com.xunmeng.pinduoduo.power_monitor.utils.b.b("PowerStatsCore"));
            a.C0792a.f19559a.e(this);
            s();
        }
    }

    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zP", "0");
        if (!com.xunmeng.pinduoduo.power.base.a.b.a("PowerStatsCore")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zQ", "0");
            return;
        }
        h k = k();
        for (Map.Entry<String, h> entry : this.d.entrySet()) {
            String key = entry.getKey();
            h value = entry.getValue();
            if (k != null && value != null) {
                l("timer", key, k, value);
                l.I(this.d, key, k);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public int[] getEventIds() {
        return (int[]) this.n.clone();
    }

    public void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074A7", "0");
        ScheduledFuture<?> scheduledFuture = this.o;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        a.C0792a.f19559a.f(this);
        this.c.clear();
    }

    public boolean i(PowerSceneType powerSceneType, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074A8", "0");
        if (!com.xunmeng.pinduoduo.power.base.a.b.a("PowerStatsCore")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074At", "0");
            return false;
        }
        synchronized (f19548a) {
            final String t = t(powerSceneType.getName(), str);
            if (!this.b.get()) {
                Logger.logI("PowerStatsCore", "START", "0");
                this.b.set(true);
                f();
                for (com.xunmeng.pinduoduo.power_monitor.c.d dVar : this.c.values()) {
                    dVar.e(null);
                    dVar.k(t);
                }
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.Papm, "PowerStatsCore#startRecord", new Runnable() { // from class: com.xunmeng.pinduoduo.power_monitor.e.d.2
                @Override // java.lang.Runnable
                public void run() {
                    h k = d.this.k();
                    Logger.logI("PowerStatsCore", "startRecord sceneFlag == " + t + ", startSnapShot == " + k, "0");
                    if (k != null) {
                        l.I(d.this.d, t, k);
                    }
                }
            });
        }
        return true;
    }

    public boolean j(PowerSceneType powerSceneType, String str) {
        if (!com.xunmeng.pinduoduo.power.base.a.b.a("PowerStatsCore")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074AL", "0");
            return false;
        }
        synchronized (f19548a) {
            final String t = t(powerSceneType.getName(), str);
            final h remove = this.d.remove(t);
            Logger.logI("PowerStatsCore", "stopRecord sceneFlag == " + t + ", startSnapShot == " + remove, "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.Papm, "PowerStatsCore#stopRecord", new Runnable() { // from class: com.xunmeng.pinduoduo.power_monitor.e.d.3
                @Override // java.lang.Runnable
                public void run() {
                    h k;
                    if (remove != null && (k = d.this.k()) != null) {
                        d.this.l("page_out", t, k, remove);
                    }
                    if (d.this.d.isEmpty()) {
                        d.this.b.set(false);
                        d.this.h();
                        for (com.xunmeng.pinduoduo.power_monitor.c.d dVar : d.this.c.values()) {
                            dVar.l(t);
                            dVar.f(null);
                        }
                    }
                }
            });
        }
        return true;
    }

    public h k() {
        if (!this.b.get()) {
            return null;
        }
        try {
            long b = com.xunmeng.pinduoduo.power_monitor.utils.c.b();
            Logger.logI("PowerStatsCore", "COLLECT, mCollectors == " + this.c, "0");
            h hVar = new h();
            hVar.b = com.xunmeng.pinduoduo.power_monitor.utils.c.c();
            boolean e = com.xunmeng.pinduoduo.power.base.a.b.e();
            Logger.logI("PowerStatsCore", "checkCollAvailableAb == " + e, "0");
            for (Map.Entry<String, com.xunmeng.pinduoduo.power_monitor.c.d> entry : this.c.entrySet()) {
                com.xunmeng.pinduoduo.power_monitor.c.d value = entry.getValue();
                if (e && !value.g()) {
                    Logger.logI("PowerStatsCore", "coll return by not available " + value, "0");
                    return null;
                } else if (!entry.getValue().o(hVar)) {
                    Logger.logI("PowerStatsCore", " failed to collect " + entry.getKey(), "0");
                }
            }
            Logger.logI("PowerStatsCore", "COLLECT cost " + (com.xunmeng.pinduoduo.power_monitor.utils.c.b() - b), "0");
            return hVar;
        } catch (Exception e2) {
            Logger.e("PowerStatsCore", e2);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public void onEvent(Event event) {
        Logger.logI("PowerStatsCore", "onEvent event == " + event.id, "0");
        int i = event.id;
        boolean z = false;
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    com.xunmeng.pinduoduo.power_monitor.e.a a2 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
                    if (event.iValue == 0) {
                        z = true;
                    }
                    a2.j(z);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.power_monitor.e.a a3 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
            if (event.iValue != 1) {
                z2 = false;
            }
            a3.b(z2);
            com.xunmeng.pinduoduo.power_monitor.e.a.a().e(0);
            return;
        }
        com.xunmeng.pinduoduo.power_monitor.e.a a4 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
        if (event.iValue != 1) {
            z2 = false;
        }
        a4.d(z2);
        com.xunmeng.pinduoduo.power_monitor.e.a.a().e(0);
    }

    public static d e() {
        return a.f19552a;
    }
}
