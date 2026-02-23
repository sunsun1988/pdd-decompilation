package com.xunmeng.pinduoduo.power_monitor.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_monitor.data.i;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double E(int i) {
        return super.E(1) / 2.0d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double K(int i) {
        return super.K(1) / 2.0d;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.e
    public int N(i iVar) {
        double d = iVar.f19542a;
        double d2 = iVar.b;
        int i = iVar.d;
        if (d > iVar.c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ym", "0");
            return 4;
        } else if (i > 0 && com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && !com.xunmeng.pinduoduo.power_monitor.e.a.a().k() && (3600000 / i) * iVar.q >= com.xunmeng.pinduoduo.power_monitor.e.a.a().r()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yn", "0");
            iVar.h = 3;
            return 3;
        } else if (iVar.r > i * 1000 && !iVar.s && com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && !com.xunmeng.pinduoduo.power_monitor.e.a.a().k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yo", "0");
            iVar.h = 4;
            return 3;
        } else if (d > d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yp", "0");
            return 3;
        } else if (d > this.i * d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yq\u0005\u0007%s", "0", Double.valueOf(this.i));
            return 2;
        } else if (d > d2 * this.j) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yr\u0005\u0007%s", "0", Double.valueOf(this.j));
            return 1;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ys", "0");
            return 0;
        }
    }
}
