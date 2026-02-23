package com.xunmeng.pinduoduo.power_monitor.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.power_monitor.a.e;
import com.xunmeng.pinduoduo.power_monitor.a.g;
import com.xunmeng.pinduoduo.power_monitor.data.h;
import com.xunmeng.pinduoduo.power_monitor.data.i;
import com.xunmeng.pinduoduo.power_monitor.event.Event;
import com.xunmeng.pinduoduo.power_monitor.event.IEventListener;
import com.xunmeng.pinduoduo.power_monitor.event.a;
import com.xunmeng.pinduoduo.power_monitor.frame.d;
import com.xunmeng.pinduoduo.power_monitor.frame.f;
import com.xunmeng.pinduoduo.power_monitor.utils.c;
import com.xunmeng.pinduoduo.power_stats_sdk.network.NetInfoStats;
import com.xunmeng.pinduoduo.power_stats_sdk.timer.AbsTimer;
import com.xunmeng.pinduoduo.power_stats_sdk.timer.IAbsTimerCallback;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements IEventListener {
    static final Lock c = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public IAbsTimerCallback f19532a;
    public AbsTimer b;
    private b n;
    private h o;
    private long q;
    private long s;
    private long t;
    private int u;
    private int v;
    private f w;
    private final int[] k = {1, 2, 3, 4, 5};
    private final AtomicBoolean l = new AtomicBoolean();
    private final Map<String, com.xunmeng.pinduoduo.power_monitor.b.b> m = new ConcurrentHashMap();
    private final e p = y();
    private boolean r = true;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.power_monitor.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0791a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f19535a = new a();
    }

    private void A() {
        this.n = new b();
    }

    private h B() {
        if (!this.l.get()) {
            return null;
        }
        try {
            long b = c.b();
            h hVar = new h();
            hVar.b = c.c();
            if (this.o == null) {
                this.o = new h();
            }
            for (Map.Entry<String, com.xunmeng.pinduoduo.power_monitor.b.b> entry : this.m.entrySet()) {
                com.xunmeng.pinduoduo.power_monitor.b.b value = entry.getValue();
                String key = entry.getKey();
                if (value != null && !value.c(hVar, this.o)) {
                    Logger.logI("PowerLevelCore", " failed to collect " + key, "0");
                }
            }
            if (com.xunmeng.pinduoduo.power.base.a.b.w()) {
                com.xunmeng.pinduoduo.power_monitor.exceed.a.a().b(hVar);
            }
            Logger.logI("PowerLevelCore", "COLLECT cost " + (c.b() - b), "0");
            return hVar;
        } catch (Exception e) {
            Logger.e("PowerLevelCore", e);
            return null;
        }
    }

    private void C(h hVar) {
        h hVar2;
        i r;
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074AP", "0");
        if (!x() || (hVar2 = this.o) == null || (r = this.p.r(hVar, hVar2)) == null) {
            return;
        }
        Logger.logI("PowerLevelCore", "result level: " + r, "0");
        if (this.w != null && com.xunmeng.pinduoduo.power.base.a.b.p()) {
            this.w.a(r);
        }
        if (r.g >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (this.n != null) {
            Logger.logI("PowerLevelCore", "will check record interval, a == " + hVar.f19541a + ", b == " + this.t + ", c == " + com.xunmeng.pinduoduo.power_monitor.e.a.a().t(), "0");
            if (hVar.f19541a - this.t >= com.xunmeng.pinduoduo.power_monitor.e.a.a().t()) {
                boolean b = this.n.b(r);
                Logger.logI("PowerLevelCore", "recordPowerData result == " + b, "0");
                this.t = hVar.f19541a;
            }
        }
        D(hVar);
    }

    private void D(h hVar) {
        boolean isWifi;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074AV", "0");
        if (this.n == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074AW", "0");
            return;
        }
        long a2 = c.a();
        long j = a2 - this.s;
        if (j < 60) {
            Logger.logI("PowerLevelCore", "report return by expired " + j, "0");
            return;
        }
        boolean z = true;
        if (com.xunmeng.pinduoduo.power_monitor.e.a.a().l()) {
            if (j < this.u) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bm", "0");
                return;
            }
            if (a2 - hVar.f19541a < 10) {
                isWifi = hVar.i();
            } else {
                isWifi = NetInfoStats.isWifi();
            }
            if (!isWifi ? com.xunmeng.pinduoduo.power_monitor.e.a.a().m() || this.r ? j < this.v * 2 : j < this.v : this.r && j < this.v) {
                z = false;
            }
        }
        Logger.logI("PowerLevelCore", "report needUpdate == " + z, "0");
        if (!z) {
            return;
        }
        if (com.xunmeng.pinduoduo.power.base.a.b.p()) {
            d.b();
        }
        this.n.a();
        com.xunmeng.pinduoduo.power.base.a.d.b(this.s);
    }

    private void z() {
        if (this.m.isEmpty()) {
            l.I(this.m, "cpu", new com.xunmeng.pinduoduo.power_monitor.b.a());
            l.I(this.m, "net", new com.xunmeng.pinduoduo.power_monitor.b.c());
            l.I(this.m, "other", new com.xunmeng.pinduoduo.power_monitor.b.d());
        }
    }

    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zp", "0");
        a.C0792a.f19559a.f(this);
        this.m.clear();
    }

    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zq", "0");
        if (!this.l.get()) {
            Logger.logI("PowerLevelCore", "START", "0");
            this.l.set(true);
            this.r = true;
            for (com.xunmeng.pinduoduo.power_monitor.b.b bVar : this.m.values()) {
                bVar.a();
            }
            h B = B();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zD", "0");
            this.o = B;
            this.p.I();
            this.q = c.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public int[] getEventIds() {
        return (int[]) this.k.clone();
    }

    public boolean h() {
        if (!this.l.get()) {
            return false;
        }
        i();
        this.l.set(false);
        this.r = false;
        for (com.xunmeng.pinduoduo.power_monitor.b.b bVar : this.m.values()) {
            bVar.b();
        }
        if (!com.xunmeng.pinduoduo.power.base.a.b.C()) {
            f();
            return true;
        }
        return true;
    }

    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ad", "0");
        if (c.a() < this.q + 45) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ap", "0");
        try {
            h B = B();
            if (B != null) {
                if (this.o != null) {
                    C(B);
                }
                this.o = B;
            }
        } finally {
            this.q = c.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public void onEvent(Event event) {
        Logger.logI("PowerLevelCore", "onEvent event == " + event.id, "0");
        int i = event.id;
        boolean z = false;
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        com.xunmeng.pinduoduo.power_monitor.e.a.a().e(event.iValue);
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.power_monitor.e.a a2 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
                if (event.iValue == 0) {
                    z = true;
                }
                a2.j(z);
                return;
            }
            com.xunmeng.pinduoduo.power_monitor.e.a a3 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
            if (event.iValue != 1) {
                z2 = false;
            }
            a3.b(z2);
            com.xunmeng.pinduoduo.power_monitor.e.a.a().e(0);
            j();
            return;
        }
        com.xunmeng.pinduoduo.power_monitor.e.a a4 = com.xunmeng.pinduoduo.power_monitor.e.a.a();
        if (event.iValue != 1) {
            z2 = false;
        }
        a4.d(z2);
        com.xunmeng.pinduoduo.power_monitor.e.a.a().e(0);
        j();
    }

    private boolean x() {
        if (!RomOsUtil.n() && !com.xunmeng.pinduoduo.power.base.a.b.E()) {
            return false;
        }
        return true;
    }

    private e y() {
        e eVar;
        if (RomOsUtil.n()) {
            eVar = new g();
        } else {
            if (com.xunmeng.pinduoduo.power.base.a.b.E()) {
                if (RomOsUtil.m()) {
                    eVar = new com.xunmeng.pinduoduo.power_monitor.a.f();
                } else if (RomOsUtil.r()) {
                    eVar = new com.xunmeng.pinduoduo.power_monitor.a.h();
                }
            }
            eVar = null;
        }
        if (eVar == null) {
            return new com.xunmeng.pinduoduo.power_monitor.a.d();
        }
        return eVar;
    }

    public void e() {
        boolean l = com.xunmeng.pinduoduo.power.base.a.b.l();
        Logger.logI("PowerLevelCore", "enableLevelMonitorAb == " + l, "0");
        if (!l) {
            return;
        }
        if (!x() && !com.xunmeng.pinduoduo.power.base.a.b.w()) {
            return;
        }
        z();
        this.f19532a = new IAbsTimerCallback() { // from class: com.xunmeng.pinduoduo.power_monitor.d.a.1
            @Override // com.xunmeng.pinduoduo.power_stats_sdk.timer.IAbsTimerCallback
            public void onTimer() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074zc", "0");
                if (ScreenUtil.isScreenOn() && AppUtils.a(NewBaseApplication.getContext())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074zd", "0");
                    com.xunmeng.pinduoduo.power_monitor.e.a.a().d(false);
                    com.xunmeng.pinduoduo.power_monitor.e.a.a().e(0);
                    a.this.j();
                    return;
                }
                a.this.i();
            }
        };
        a.C0792a.f19559a.e(this);
        A();
        this.s = com.xunmeng.pinduoduo.power.base.a.d.c();
        long a2 = c.a();
        if (this.s > a2) {
            Logger.logW("PowerLevelCore", "last rp " + this.s + " > now " + a2, "0");
            this.s = a2;
            com.xunmeng.pinduoduo.power.base.a.d.b(a2);
        }
        this.u = com.xunmeng.pinduoduo.power_monitor.e.b.a().b("rp_min_interval", BotDateUtil.HOUR);
        this.v = Math.max(com.xunmeng.pinduoduo.power_monitor.e.b.a().b("rp_max_interval", 10800), this.u);
        this.w = new f();
    }

    public void j() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Papm, "PowerLevelCore#updatePSCalcTimer", new Runnable() { // from class: com.xunmeng.pinduoduo.power_monitor.d.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.c.lock();
                try {
                    if (!com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && !com.xunmeng.pinduoduo.power_monitor.e.a.a().l()) {
                        Logger.logI("PowerLevelCore", "mPSCalcTimer == " + a.this.b, "0");
                        if (a.this.b != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zZ", "0");
                            AbsTimer.unregister(a.this.b);
                            a.this.b = null;
                            a.this.h();
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074zb", "0");
                    if (a.this.b == null) {
                        a.this.g();
                        int u = com.xunmeng.pinduoduo.power_monitor.e.a.a().u();
                        Logger.logI("PowerLevelCore", "ps intervalTime == " + u, "0");
                        a aVar = a.this;
                        aVar.b = new AbsTimer(u, aVar.f19532a);
                        boolean register = AbsTimer.register(a.this.b);
                        Logger.logI("PowerLevelCore", "start ps timer, ret " + register, "0");
                        if (!register) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zY", "0");
                            a.this.b = null;
                        }
                    }
                } finally {
                    a.c.unlock();
                }
            }
        });
    }

    public static a d() {
        return C0791a.f19535a;
    }
}
