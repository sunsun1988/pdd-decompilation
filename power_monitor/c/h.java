package com.xunmeng.pinduoduo.power_monitor.c;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import com.xunmeng.pinduoduo.power_monitor.data.m;
import com.xunmeng.pinduoduo.power_monitor.event.Event;
import com.xunmeng.pinduoduo.power_monitor.event.IEventListener;
import com.xunmeng.pinduoduo.power_monitor.event.a;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends a implements IEventListener {
    boolean n;

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public int[] getEventIds() {
        return new int[]{1};
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean h() {
        boolean z;
        if (this.b.g("screen.on") > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("ScreenPowerFeature", "screenAverageAvailable == " + z, "0");
        return z;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a
    protected String j() {
        return h.class.getSimpleName();
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean o(com.xunmeng.pinduoduo.power_monitor.data.h hVar) {
        long j;
        long c;
        long j2;
        Logger.logI("ScreenPowerFeature", "screen collectData, sceneLastData == " + this.d, "0");
        boolean e = com.xunmeng.pinduoduo.power.base.a.b.e();
        Logger.logI("ScreenPowerFeature", "checkCollectAvailableAb == " + e, "0");
        if (e && !g()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, Long> entry : this.d.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            Long l = (Long) l.h(this.c, key);
            if (!this.n) {
                if (value != null && p.c(value) > 0) {
                    j2 = currentTimeMillis - p.c(value);
                } else {
                    j2 = 0;
                }
                l.I(this.d, key, Long.valueOf(currentTimeMillis));
                j = j2;
            } else {
                l.I(this.d, key, -1L);
                j = 0;
            }
            Logger.logI("ScreenPowerFeature", "flag == " + key + ", lastFgTime == " + value + ", newFgTime == " + j + ", diffData == " + l, "0");
            Map<String, Long> map = hVar.f.b;
            if (l == null) {
                c = 0;
            } else {
                c = p.c(l);
            }
            l.I(map, key, Long.valueOf(c + j));
            hVar.f.f19536a = true;
        }
        this.c.clear();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074z3\u0005\u0007%s", "0", hVar.f.b);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.event.IEventListener
    public void onEvent(Event event) {
        boolean z = true;
        if (event.id == 1) {
            if (event.iValue != 1) {
                z = false;
            }
            this.n = z;
            Logger.logI("ScreenPowerFeature", "switch isBg == " + this.n, "0");
            long currentTimeMillis = System.currentTimeMillis();
            for (Map.Entry<String, Long> entry : this.d.entrySet()) {
                String key = entry.getKey();
                Long value = entry.getValue();
                if (this.n) {
                    Long l = (Long) l.h(this.c, key);
                    if (value != null) {
                        long j = 0;
                        if (p.c(value) > 0) {
                            Map<String, Long> map = this.c;
                            if (l != null) {
                                j = p.c(l);
                            }
                            l.I(map, key, Long.valueOf((j + currentTimeMillis) - p.c(value)));
                        }
                    }
                } else {
                    l.I(this.d, key, Long.valueOf(currentTimeMillis));
                }
            }
        }
    }

    public h(com.xunmeng.pinduoduo.power.base.a aVar) {
        super(aVar);
        this.n = false;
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
        this.n = !AppUtils.a(PddActivityThread.getApplication());
        Logger.logI("ScreenPowerFeature", "addScene == " + str + ", isBg == " + this.n, "0");
        if (!this.n) {
            l.I(this.d, str, Long.valueOf(System.currentTimeMillis()));
        } else {
            l.I(this.d, str, -1L);
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void l(String str) {
        super.l(str);
        this.d.remove(str);
        this.c.remove(str);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public double m(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2, PowerRecord powerRecord) {
        double d;
        boolean f = com.xunmeng.pinduoduo.power.base.a.b.f();
        Logger.logI("ScreenPowerFeature", "checkCalcAvailableAb == " + f, "0");
        double d2 = 0.0d;
        if (f && !h()) {
            return 0.0d;
        }
        m mVar = hVar.f;
        if (!mVar.f19536a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074z4", "0");
            return 0.0d;
        }
        double g = this.b.g("screen.on");
        Long l = (Long) l.h(mVar.b, powerRecord.getSceneFlag());
        if (l != null) {
            double c = p.c(l);
            Double.isNaN(c);
            d2 = (c / 1000.0d) / 3600.0d;
            d = g * d2;
            powerRecord.screenPower = d;
        } else {
            d = 0.0d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Double.valueOf(g), Double.valueOf(d2), Double.valueOf(d));
        return d;
    }
}
