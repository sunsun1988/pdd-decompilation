package com.xunmeng.pinduoduo.power_monitor.c;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import com.xunmeng.pinduoduo.power_monitor.data.e;
import com.xunmeng.pinduoduo.power_stats_sdk.network.NetInfo;
import com.xunmeng.pinduoduo.power_stats_sdk.network.NetInfoStats;
import com.xunmeng.pinduoduo.power_stats_sdk.network.ProcNetInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends a {
    com.xunmeng.pinduoduo.power_monitor.data.d n;
    double p;
    double q;
    double r;
    double s;
    private final int u;

    public static com.xunmeng.pinduoduo.power_monitor.data.d t(Context context) {
        long longValue;
        long longValue2;
        long longValue3;
        try {
            com.xunmeng.pinduoduo.power_monitor.data.d dVar = new com.xunmeng.pinduoduo.power_monitor.data.d();
            Pair<Long, Long> f = com.xunmeng.pinduoduo.power_monitor.utils.c.f(context, "WIFI");
            long j = 0;
            if (f.first == null) {
                longValue = 0;
            } else {
                longValue = ((Long) f.first).longValue();
            }
            dVar.f19537a = longValue;
            if (f.second == null) {
                longValue2 = 0;
            } else {
                longValue2 = ((Long) f.second).longValue();
            }
            dVar.b = longValue2;
            Pair<Long, Long> f2 = com.xunmeng.pinduoduo.power_monitor.utils.c.f(context, "MOBILE");
            if (f2.first == null) {
                longValue3 = 0;
            } else {
                longValue3 = ((Long) f2.first).longValue();
            }
            dVar.c = longValue3;
            if (f2.second != null) {
                j = ((Long) f2.second).longValue();
            }
            dVar.d = j;
            return dVar;
        } catch (Exception e) {
            Logger.logW("NetworkPowerFeature", "getBps err: " + l.s(e), "0");
            return null;
        }
    }

    private double v(double d, double d2, double d3, double d4, String str) {
        double d5;
        double d6;
        String str2;
        Logger.logI("NetworkPowerFeature", "calcNetBytesPower type: " + str + " rxBytes == " + d + ", txBytes == " + d2 + ", rxBps == " + d3 + ", txBps == " + d4, "0");
        StringBuilder sb = new StringBuilder();
        sb.append("speedScale == ");
        sb.append(this.u);
        Logger.logI("NetworkPowerFeature", sb.toString(), "0");
        int i = this.u;
        double d7 = (double) i;
        Double.isNaN(d7);
        long j = (long) ((d / ((d3 / 8.0d) / d7)) * 1000.0d);
        double d8 = (double) i;
        Double.isNaN(d8);
        long j2 = (long) ((d2 / ((d4 / 8.0d) / d8)) * 1000.0d);
        if (l.R("WIFI", str)) {
            d5 = this.p;
        } else {
            d5 = this.r;
        }
        double i2 = i(d5, j);
        Logger.logI("NetworkPowerFeature", str + " rx average == " + d5 + " time == " + j + " power == " + i2, "0");
        double d9 = i2 + 0.0d;
        if (l.R("WIFI", str)) {
            d6 = this.q;
        } else {
            d6 = this.s;
        }
        double i3 = i(d6, j2);
        Logger.logI("NetworkPowerFeature", str + " tx average == " + d6 + " time == " + j2 + " power == " + i3, "0");
        double d10 = i3 + d9;
        com.xunmeng.pinduoduo.power.base.a aVar = this.b;
        if (l.R("WIFI", str)) {
            str2 = "wifi.controller.idle";
        } else {
            str2 = "modem.controller.idle";
        }
        double g = aVar.g(str2);
        double i4 = i(g, j2 + j);
        Logger.logI("NetworkPowerFeature", str + " idle average == " + g + " power == " + i4, "0");
        return d10 + i4;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean h() {
        if (this.p > 0.0d && this.q > 0.0d && this.r > 0.0d && this.s > 0.0d) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public double m(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2, PowerRecord powerRecord) {
        boolean f = com.xunmeng.pinduoduo.power.base.a.b.f();
        Logger.logI("NetworkPowerFeature", "checkCalcAvailableAb == " + f, "0");
        if (f && !h()) {
            return 0.0d;
        }
        com.xunmeng.pinduoduo.power_monitor.data.e eVar = hVar.d;
        com.xunmeng.pinduoduo.power_monitor.data.e eVar2 = hVar2.d;
        if (eVar.f19536a && eVar2.f19536a) {
            if (Build.VERSION.SDK_INT >= 21) {
                this.n = t(NewBaseApplication.getContext());
            }
            if (this.n == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074zT", "0");
                return 0.0d;
            }
            e.a aVar = eVar.r;
            e.a aVar2 = eVar2.r;
            double v = v(aVar.b - aVar2.b, aVar.f19538a - aVar2.f19538a, this.n.f19537a, this.n.b, "WIFI");
            powerRecord.wifiPower = v;
            double d = v + 0.0d;
            e.a aVar3 = eVar.q;
            e.a aVar4 = eVar2.q;
            double v2 = v(aVar3.b - aVar4.b, aVar3.f19538a - aVar4.f19538a, this.n.c, this.n.d, "MOBILE");
            powerRecord.mobilePower = v2;
            double d2 = d + v2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074A5\u0005\u0007%s", "0", Double.valueOf(d2));
            powerRecord.netPower = d2;
            return d2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zg", "0");
        return 0.0d;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean o(com.xunmeng.pinduoduo.power_monitor.data.h hVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074yh", "0");
        boolean e = com.xunmeng.pinduoduo.power.base.a.b.e();
        Logger.logI("NetworkPowerFeature", "checkCollectAvailableAb == " + e, "0");
        if (e && !g()) {
            return false;
        }
        hVar.d.f19536a = w(hVar.d);
        Logger.logI("NetworkPowerFeature", "net collect result == " + hVar.d, "0");
        return hVar.d.f19536a;
    }

    public f(com.xunmeng.pinduoduo.power.base.a aVar) {
        super(aVar);
        this.u = com.xunmeng.pinduoduo.power_monitor.utils.b.f();
        this.p = aVar.g("wifi.controller.rx");
        this.q = aVar.g("wifi.controller.tx");
        this.r = aVar.g("modem.controller.rx");
        this.s = aVar.g("modem.controller.tx");
        Logger.logI("NetworkPowerFeature", "wifiPowerByRxByte == " + this.p + ", wifiPowerByTxByte == " + this.q + ", mobilePowerByRxByte == " + this.r + ", mobilePowerByTxByte == " + this.s, "0");
    }

    private boolean w(com.xunmeng.pinduoduo.power_monitor.data.e eVar) {
        Map<String, ProcNetInfo> allNetInfo = NetInfoStats.getAllNetInfo();
        if (allNetInfo.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, ProcNetInfo> entry : allNetInfo.entrySet()) {
            if (entry.getValue() != null) {
                eVar.b = entry.getValue().getNetChangeCount();
                eVar.c += entry.getValue().getLongLinkConnectCount();
                Map<Integer, NetInfo> netInfoMap = entry.getValue().getNetInfoMap();
                if (netInfoMap == null) {
                    return false;
                }
                NetInfo netInfo = (NetInfo) l.h(netInfoMap, 2);
                if (netInfo != null) {
                    eVar.q.b += netInfo.getRx();
                    eVar.q.f19538a += netInfo.getTx();
                    x(eVar, netInfo);
                }
                NetInfo netInfo2 = (NetInfo) l.h(netInfoMap, 1);
                if (netInfo2 != null) {
                    eVar.r.b += netInfo2.getRx();
                    eVar.r.f19538a += netInfo2.getTx();
                    x(eVar, netInfo2);
                }
            }
        }
        return true;
    }

    private void x(com.xunmeng.pinduoduo.power_monitor.data.e eVar, NetInfo netInfo) {
        for (Map.Entry<String, Integer> entry : netInfo.getUrlMap().entrySet()) {
            String key = entry.getKey();
            int b = p.b(entry.getValue());
            if (b < 0) {
                Logger.logE("NetworkPowerFeature", "wrong req data: " + key + " => " + b, "0");
            } else {
                Integer num = (Integer) l.h(eVar.n, key);
                if (num == null) {
                    l.I(eVar.n, key, Integer.valueOf(b));
                } else {
                    l.I(eVar.n, key, Integer.valueOf(b + p.b(num)));
                }
            }
        }
        for (Map.Entry<String, Integer> entry2 : netInfo.getInnerMap().entrySet()) {
            String key2 = entry2.getKey();
            int b2 = p.b(entry2.getValue());
            if (b2 < 0) {
                Logger.logE("NetworkPowerFeature", "wrong lli req data: " + key2 + " => " + b2, "0");
            } else {
                Integer num2 = (Integer) l.h(eVar.p, key2);
                if (num2 == null) {
                    l.I(eVar.p, key2, Integer.valueOf(b2));
                } else {
                    l.I(eVar.p, key2, Integer.valueOf(b2 + p.b(num2)));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a
    protected String j() {
        return "NetworkPowerFeature";
    }
}
