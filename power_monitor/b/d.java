package com.xunmeng.pinduoduo.power_monitor.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.f;
import com.xunmeng.pinduoduo.power_monitor.data.h;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.AlarmInfo;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.PTActiveRecord;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.PTActiveStats;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.PowerTrack;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.SensorInfo;
import com.xunmeng.pinduoduo.power_stats_sdk.power_track.WakelockInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b {
    private final PowerTrack d = new PowerTrack();

    private void e(h hVar, h hVar2) {
        long j;
        Iterator<Map.Entry<String, PTActiveRecord>> it;
        long j2 = (hVar.f19541a - hVar2.f19541a) * 1000;
        PTActiveStats pTActiveStats = new PTActiveStats();
        Map<String, WakelockInfo> allWakeLock = this.d.getAllWakeLock();
        if (allWakeLock != null) {
            for (Map.Entry<String, WakelockInfo> entry : allWakeLock.entrySet()) {
                l.I(hVar.g.m, entry.getKey(), Integer.valueOf(entry.getValue().getCount()));
            }
        }
        if (hVar.g.k != null) {
            for (Map.Entry<String, AlarmInfo> entry2 : hVar.g.k.entrySet()) {
                l.I(hVar.g.n, entry2.getKey(), Integer.valueOf(entry2.getValue().getTotal()));
            }
        }
        Map<String, SensorInfo> allSensor = this.d.getAllSensor();
        if (allSensor != null) {
            for (Map.Entry<String, SensorInfo> entry3 : allSensor.entrySet()) {
                l.I(hVar.g.o, entry3.getKey(), Integer.valueOf(entry3.getValue().getHitCount()));
            }
        }
        ArrayList arrayList = new ArrayList();
        Map<String, PTActiveRecord> sensorActiveStats = pTActiveStats.getSensorActiveStats();
        hVar.g.l = sensorActiveStats;
        Iterator<Map.Entry<String, PTActiveRecord>> it2 = sensorActiveStats.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, PTActiveRecord> next = it2.next();
            long total = next.getValue().getTotal() - g((PTActiveRecord) l.h(hVar2.g.l, next.getKey()));
            if (total > 0) {
                StringBuilder sb = new StringBuilder();
                it = it2;
                sb.append(next.getKey());
                sb.append(" => ");
                sb.append(next.getValue().getName());
                sb.append(", sensor : ");
                sb.append(next.getValue().getTotal());
                sb.append(" inc : ");
                sb.append(total);
                Logger.logI("OthersCollector", sb.toString(), "0");
                arrayList.add(Long.valueOf(total));
            } else {
                it = it2;
            }
            it2 = it;
        }
        long f = f(arrayList, j2);
        hVar.g.f = hVar2.g.f + Long.valueOf(f).intValue();
        int i = 0;
        ArrayList arrayList2 = new ArrayList();
        Map<String, PTActiveRecord> wakelockActiveStats = pTActiveStats.getWakelockActiveStats();
        hVar.g.j = wakelockActiveStats;
        Iterator<Map.Entry<String, PTActiveRecord>> it3 = wakelockActiveStats.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry<String, PTActiveRecord> next2 = it3.next();
            i += next2.getValue().getActiveCount();
            Iterator<Map.Entry<String, PTActiveRecord>> it4 = it3;
            long total2 = next2.getValue().getTotal() - g((PTActiveRecord) l.h(hVar2.g.j, next2.getKey()));
            if (total2 > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(next2.getKey());
                sb2.append(" => ");
                sb2.append(next2.getValue().getName());
                sb2.append(", wakelock : ");
                j = j2;
                sb2.append(next2.getValue().getTotal());
                sb2.append(" inc : ");
                sb2.append(total2);
                Logger.logI("OthersCollector", sb2.toString(), "0");
                arrayList2.add(Long.valueOf(total2));
            } else {
                j = j2;
            }
            it3 = it4;
            j2 = j;
        }
        long j3 = j2;
        hVar.g.e = hVar2.g.e + f(arrayList2, j3);
        hVar.g.d = i;
    }

    private long g(PTActiveRecord pTActiveRecord) {
        if (pTActiveRecord == null) {
            return 0L;
        }
        return pTActiveRecord.getTotal();
    }

    public d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074z8", "0");
    }

    private long f(List<Long> list, long j) {
        if (l.u(list) == 0 || j <= 0) {
            return 0L;
        }
        long c = p.c((Long) l.y(list, 0));
        for (int i = 1; i < l.u(list); i++) {
            if (c < j) {
                c += (1 - (c / j)) * p.c((Long) l.y(list, i));
            } else {
                return j;
            }
        }
        return c;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public boolean c(h hVar, h hVar2) {
        long b = com.xunmeng.pinduoduo.power_monitor.utils.c.b();
        f fVar = hVar2.g;
        hVar.g.h = this.d.getTotalAccuracyChangedCount();
        hVar.g.g = this.d.getTotalSensorChangedCount();
        hVar.g.k = this.d.getAllAlarm();
        hVar.g.f19539a = this.d.getTotalAlarmSetUp();
        hVar.g.b = this.d.getTotalAlarmCancel();
        hVar.g.c = this.d.getLatestAlarmTime();
        e(hVar, hVar2);
        Logger.logI("OthersCollector", "got pt data cost %s, wakelock sz %s holding(ms) %s/%s, alarm sz %s setup %s/%s, sensor sz %s hit(ms) %s/%s", "0", Long.valueOf(com.xunmeng.pinduoduo.power_monitor.utils.c.b() - b), Integer.valueOf(l.M(hVar.g.j)), Long.valueOf(hVar.g.e), Long.valueOf(fVar.e), Integer.valueOf(l.M(hVar.g.k)), Integer.valueOf(hVar.g.f19539a), Integer.valueOf(fVar.f19539a), Integer.valueOf(l.M(hVar.g.l)), Integer.valueOf(hVar.g.f), Integer.valueOf(fVar.f));
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public void a() {
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public void b() {
    }
}
