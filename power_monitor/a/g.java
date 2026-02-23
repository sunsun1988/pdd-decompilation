package com.xunmeng.pinduoduo.power_monitor.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_monitor.data.i;
import com.xunmeng.pinduoduo.process_stats.PowerIpcManager;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends a {
    private final boolean O;

    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public boolean J(i iVar) {
        if (iVar.g < 4 || iVar.i) {
            return false;
        }
        if (com.xunmeng.pinduoduo.power_monitor.utils.c.a() - com.xunmeng.pinduoduo.power_monitor.e.a.a().s() < 600) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zR", "0");
            return true;
        } else if (iVar.m) {
            return true;
        } else {
            if (!this.O) {
                if (!PowerIpcManager.getInstance().isLiveOn()) {
                    return false;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074zS", "0");
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074A6", "0");
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.e
    public int N(i iVar) {
        double d = iVar.f19542a;
        double d2 = iVar.b;
        int i = iVar.d;
        if (d > iVar.c) {
            if (this.p <= 1 && com.xunmeng.pinduoduo.power_monitor.e.a.a().o()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074yv", "0");
                return 3;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yt", "0");
            if (!com.xunmeng.pinduoduo.power.base.a.b.n() || !com.xunmeng.pinduoduo.power_monitor.utils.c.j()) {
                return 4;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yu", "0");
            return 3;
        } else if (i > 0 && com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && !com.xunmeng.pinduoduo.power_monitor.e.a.a().k() && (3600000 / i) * iVar.q >= com.xunmeng.pinduoduo.power_monitor.e.a.a().r()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yw", "0");
            iVar.h = 3;
            return 3;
        } else if (iVar.r > i * 1000 && !iVar.s && com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && !com.xunmeng.pinduoduo.power_monitor.e.a.a().k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074z0", "0");
            iVar.h = 4;
            return 3;
        } else if (d > d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074z1", "0");
            return 3;
        } else if (d > this.i * d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074z2\u0005\u0007%s", "0", Double.valueOf(this.i));
            return 2;
        } else if (d > d2 * this.j) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zh\u0005\u0007%s", "0", Double.valueOf(this.j));
            return 1;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zi", "0");
            return 0;
        }
    }

    public g() {
        boolean z = com.xunmeng.pinduoduo.power_monitor.e.b.a().b("hpnOnCritical", 0) != 0;
        this.O = z;
        Logger.logI("VvCalculator", "init, hpn def " + z + " on critical", "0");
    }
}
