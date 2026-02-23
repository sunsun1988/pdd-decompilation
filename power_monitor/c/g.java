package com.xunmeng.pinduoduo.power_monitor.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.PTActiveRecord;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.PTActiveStats;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends a {
    private long n(PTActiveRecord pTActiveRecord) {
        if (pTActiveRecord == null) {
            return 0L;
        }
        return pTActiveRecord.getTotal();
    }

    private long p(List<Long> list, long j) {
        Logger.logI("OtherPowerFeature", "list == " + list + ", duration == " + j, "0");
        if (l.u(list) == 0 || j <= 0) {
            return 0L;
        }
        long c = p.c((Long) l.y(list, 0));
        Logger.logI("OtherPowerFeature", "ret == " + c + ", duration == " + j, "0");
        for (int i = 1; i < l.u(list); i++) {
            if (c < j) {
                c += (1 - (c / j)) * p.c((Long) l.y(list, i));
                Logger.logI("OtherPowerFeature", "ret == " + c, "0");
            } else {
                return j;
            }
        }
        return c;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public double m(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2, PowerRecord powerRecord) {
        Map<String, PTActiveRecord> map = hVar.g.j;
        Map<String, PTActiveRecord> map2 = hVar2.g.j;
        if (map != null && map2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, PTActiveRecord> entry : map.entrySet()) {
                long total = entry.getValue().getTotal() - n((PTActiveRecord) l.h(map2, entry.getKey()));
                if (total > 0) {
                    Logger.logI("OtherPowerFeature", entry.getKey() + " => " + entry.getValue().getName() + ", wakelock : " + entry.getValue().getTotal() + " inc : " + total, "0");
                    arrayList.add(Long.valueOf(total));
                }
            }
            Logger.logI("OtherPowerFeature", "originalWakeLockTimeList == " + arrayList, "0");
            double g = this.b.g("cpu.idle");
            long p = p(arrayList, (hVar.f19541a - hVar2.f19541a) * 1000);
            double i = i(g, p);
            Logger.logI("OtherPowerFeature", "powerMa == " + g + ", curResultTime == " + p + ", power == " + i, "0");
            powerRecord.wakelockPower = i;
            return i;
        }
        return 0.0d;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean o(com.xunmeng.pinduoduo.power_monitor.data.h hVar) {
        PTActiveStats pTActiveStats = new PTActiveStats();
        hVar.g.j = pTActiveStats.getWakelockActiveStats();
        Logger.logI("OtherPowerFeature", "cur otherPowerData == " + hVar.g, "0");
        return true;
    }

    public g(com.xunmeng.pinduoduo.power.base.a aVar) {
        super(aVar);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a
    protected String j() {
        return "OtherPowerFeature";
    }
}
