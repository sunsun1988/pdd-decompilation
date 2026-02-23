package com.xunmeng.pinduoduo.power_monitor.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.event.Event;
import com.xunmeng.pinduoduo.power_monitor.event.IEventListener;
import com.xunmeng.pinduoduo.power_monitor.event.a;
import com.xunmeng.pinduoduo.power_monitor.event.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a implements IEventListener {
    AtomicBoolean n;
    private final boolean p;

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public int[] getEventIds() {
        return new int[]{4};
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a
    protected String j() {
        return b.class.getSimpleName();
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean o(com.xunmeng.pinduoduo.power_monitor.data.h hVar) {
        long j;
        long c;
        long a2 = com.xunmeng.pinduoduo.power_monitor.utils.a.a(NewBaseApplication.getContext());
        for (Map.Entry<String, Long> entry : this.d.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            Long l = (Long) l.h(this.c, key);
            if (!this.p && this.n.get()) {
                l.I(this.d, key, -1L);
                j = 0;
            } else {
                if (value != null && p.c(value) > 0) {
                    Logger.logI("BatteryPowerFeature", "battery collectData, now == " + a2, "0");
                    j = a2 - p.c(value);
                } else {
                    j = 0;
                }
                l.I(this.d, key, Long.valueOf(a2));
            }
            Logger.logI("BatteryPowerFeature", "flag == " + key + ", lastChargeValue == " + value + ", newCharge == " + j, "0");
            Map<String, Long> map = hVar.e.b;
            if (l == null) {
                c = 0;
            } else {
                c = p.c(l);
            }
            l.I(map, key, Long.valueOf(c + j));
            hVar.e.f19536a = true;
        }
        this.c.clear();
        hVar.e.c = com.xunmeng.pinduoduo.power_monitor.utils.a.c();
        if (com.xunmeng.pinduoduo.power_monitor.utils.c.g()) {
            hVar.e.d = b.a.f19561a.c();
            hVar.e.e = b.a.f19561a.b();
            hVar.e.f = b.a.f19561a.d();
            Logger.logI("BatteryPowerFeature", "cur emergencyCnt == " + hVar.e.d + ", criticalCnt ==" + hVar.e.e + ", serveCnt == " + hVar.e.f, "0");
        }
        Logger.logI("BatteryPowerFeature", "battery collect temperature == " + hVar.e.c + ", chargeDiff == " + hVar.e.b, "0");
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public void onEvent(Event event) {
        boolean z;
        if (event.id != 4 || this.p) {
            return;
        }
        Logger.logI("BatteryPowerFeature", "onEvent == " + event, "0");
        AtomicBoolean atomicBoolean = this.n;
        if (event.iValue == 0) {
            z = true;
        } else {
            z = false;
        }
        atomicBoolean.set(z);
        long a2 = com.xunmeng.pinduoduo.power_monitor.utils.a.a(NewBaseApplication.getContext());
        for (Map.Entry<String, Long> entry : this.d.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (this.n.get()) {
                Long l = (Long) l.h(this.c, key);
                if (value != null) {
                    long j = 0;
                    if (p.c(value) > 0) {
                        Map<String, Long> map = this.c;
                        if (l != null) {
                            j = p.c(l);
                        }
                        l.I(map, key, Long.valueOf((j + a2) - p.c(value)));
                    }
                }
            } else {
                l.I(this.d, key, Long.valueOf(a2));
            }
        }
    }

    public b(com.xunmeng.pinduoduo.power.base.a aVar) {
        super(aVar);
        this.n = new AtomicBoolean();
        this.p = com.xunmeng.pinduoduo.power.base.a.b.h();
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void e(Map<String, String> map) {
        super.e(map);
        a.C0792a.f19559a.e(this);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void f(Map<String, String> map) {
        super.f(map);
        a.C0792a.f19559a.f(this);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void k(String str) {
        super.k(str);
        this.n.set(com.xunmeng.pinduoduo.power_monitor.utils.a.b());
        if (!this.p && this.n.get()) {
            l.I(this.d, str, -1L);
        } else {
            long a2 = com.xunmeng.pinduoduo.power_monitor.utils.a.a(NewBaseApplication.getContext());
            Logger.logI("BatteryPowerFeature", "curCharge == " + a2, "0");
            l.I(this.d, str, Long.valueOf(a2));
        }
        Logger.logI("BatteryPowerFeature", "addScene == " + str + ", isCharging == " + this.n.get(), "0");
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void l(String str) {
        super.l(str);
        this.d.remove(str);
        this.c.remove(str);
    }
}
