package com.xunmeng.pinduoduo.power_monitor.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_monitor.data.i;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double E(int i) {
        return super.E(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double K(int i) {
        return super.K(1);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.e
    public int N(i iVar) {
        double d = iVar.f19542a;
        double d2 = iVar.b;
        if (d > iVar.c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yb", "0");
            return 4;
        } else if (d > d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yc", "0");
            return 3;
        } else if (d > this.i * d2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yd\u0005\u0007%s", "0", Double.valueOf(this.i));
            return 2;
        } else if (d > d2 * this.j) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yj\u0005\u0007%s", "0", Double.valueOf(this.j));
            return 1;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yk", "0");
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double B() {
        return super.B() * 3.0d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    public double C() {
        return super.C() * 3.0d;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.a
    protected double D() {
        return 0.1d;
    }
}
