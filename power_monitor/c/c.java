package com.xunmeng.pinduoduo.power_monitor.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import com.xunmeng.pinduoduo.process_stats.PowerIpcManager;
import com.xunmeng.pinduoduo.process_stats.utils.PowerProcessUtils;
import com.xunmeng.pinduoduo.process_stats.utils.ProcInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends a {
    int[] n;
    private final boolean p;
    private final boolean q;

    private double r(Map<Integer, List<long[]>> map, Map<Integer, List<long[]>> map2, long j) {
        Iterator<Integer> it;
        Iterator<Integer> it2;
        HashMap hashMap = new HashMap();
        Iterator<Integer> it3 = map.keySet().iterator();
        while (it3.hasNext()) {
            int b = p.b(it3.next());
            List list = (List) l.h(map, Integer.valueOf(b));
            List list2 = (List) l.h(map2, Integer.valueOf(b));
            ArrayList arrayList = new ArrayList();
            if (list != null && list2 != null) {
                int i = 0;
                while (i < l.u(list)) {
                    long[] jArr = (long[]) l.y(list, i);
                    long[] jArr2 = (long[]) l.y(list2, i);
                    if (jArr != null && jArr2 != null && jArr.length == jArr2.length) {
                        long[] jArr3 = new long[jArr.length];
                        it2 = it3;
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            long c = l.c(jArr, i2);
                            long c2 = l.c(jArr2, i2);
                            if (c >= c2) {
                                jArr3[i2] = c - c2;
                            }
                        }
                        l.C(arrayList, i, jArr3);
                    } else {
                        it2 = it3;
                        Logger.logI("CpuPowerFeature", "pid " + b + " cluster " + i + " data error", "0");
                    }
                    i++;
                    it3 = it2;
                }
                it = it3;
                l.I(hashMap, Integer.valueOf(b), arrayList);
            } else {
                it = it3;
                Logger.logI("CpuPowerFeature", "pid " + b + " clusterData empty", "0");
            }
            it3 = it;
        }
        double d = 0.0d;
        long j2 = 0;
        for (Map.Entry entry : hashMap.entrySet()) {
            List list3 = (List) entry.getValue();
            for (int i3 = 0; i3 < l.u(list3); i3++) {
                long[] jArr4 = (long[]) l.y(list3, i3);
                int length = jArr4.length;
                for (int i4 = 0; i4 < length; i4++) {
                    j2 += l.c(jArr4, i4);
                }
            }
        }
        Logger.logI("CpuPowerFeature", " jiffySum == " + j2, "0");
        if (j2 <= 0) {
            return 0.0d;
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            d += s(j, j2, p.b((Integer) entry2.getKey()), (List) entry2.getValue());
            j2 = j2;
        }
        return d;
    }

    private double s(long j, long j2, int i, List<long[]> list) {
        long[] jArr;
        int i2 = i;
        double d = 0.0d;
        if (list.isEmpty()) {
            Logger.logI("CpuPowerFeature", i2 + " dlt data error", "0");
            return 0.0d;
        }
        Logger.logI("CpuPowerFeature", i2 + " jiffySum == " + j2, "0");
        if (j2 <= 0) {
            return 0.0d;
        }
        int i3 = 0;
        while (i3 < l.u(list)) {
            long[] jArr2 = (long[]) l.y(list, i3);
            Logger.logI("CpuPowerFeature", i2 + " cluster " + i3 + " perClusterStepJiffies == " + Arrays.toString(jArr2), "0");
            int i4 = 0;
            long j3 = 0;
            while (i4 < jArr2.length) {
                double d2 = d;
                long c = l.c(jArr2, i4);
                if (c <= 0) {
                    jArr = jArr2;
                    d = d2;
                } else {
                    j3 += c;
                    long j4 = ((((float) c) * 1.0f) / ((float) j2)) * ((float) j);
                    jArr = jArr2;
                    double q = this.b.q(i3, i4);
                    double i5 = i(q, j4);
                    Logger.logI("CpuPowerFeature", "process: %s cluster: %s step: %s average == %s time == %s power == %s", "0", Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4), Double.valueOf(q), Long.valueOf(j4), Double.valueOf(i5));
                    d = d2 + i5;
                }
                i4++;
                jArr2 = jArr;
            }
            double d3 = d;
            long j5 = ((((float) j3) * 1.0f) / ((float) j2)) * ((float) j);
            double p = this.b.p(i3);
            double i6 = i(p, j5);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Az\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i3), Double.valueOf(p), Long.valueOf(j5), Double.valueOf(i6));
            d = d3 + i6;
            i3++;
            i2 = i;
        }
        return d;
    }

    private String[] t() {
        HashSet hashSet = new HashSet();
        hashSet.add("com.xunmeng.pinduoduo:titan");
        List<ProcInfo> fastGetRunningAppProcess = PowerProcessUtils.fastGetRunningAppProcess();
        if (fastGetRunningAppProcess != null) {
            Iterator V = l.V(fastGetRunningAppProcess);
            while (V.hasNext()) {
                ProcInfo procInfo = (ProcInfo) V.next();
                if (!TextUtils.isEmpty(procInfo.name)) {
                    hashSet.add(procInfo.name);
                }
            }
        }
        new com.xunmeng.pinduoduo.power_monitor.e.e().a(fastGetRunningAppProcess);
        return (String[]) hashSet.toArray(new String[0]);
    }

    private boolean v() {
        int[] iArr = this.n;
        if (iArr != null && iArr.length > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean g() {
        if (this.p) {
            return v();
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean h() {
        boolean z;
        if (this.b.g("cpu.active") > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("CpuPowerFeature", "cpuAverageAvailable == " + z, "0");
        if (!z) {
            return false;
        }
        if (!this.p) {
            return true;
        }
        return v();
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public double m(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2, PowerRecord powerRecord) {
        boolean f = com.xunmeng.pinduoduo.power.base.a.b.f();
        Logger.logI("CpuPowerFeature", "checkCalcAvailableAb == " + f, "0");
        if (f && !h()) {
            return 0.0d;
        }
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.power_monitor.data.c cVar = hVar.c;
        com.xunmeng.pinduoduo.power_monitor.data.c cVar2 = hVar2.c;
        if (cVar.f19536a && cVar2.f19536a) {
            Long valueOf = Long.valueOf(cVar.b);
            Long valueOf2 = Long.valueOf(cVar2.b);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zW\u0005\u0007%s\u0005\u0007%s", "0", valueOf, valueOf2);
            long c = p.c(valueOf) - p.c(valueOf2);
            double g = this.b.g("cpu.active");
            double i = i(g, c);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zX\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Double.valueOf(g), Long.valueOf(c), Double.valueOf(i));
            if (this.p) {
                if (c <= 0) {
                    return 0.0d;
                }
                i += r(cVar.c, cVar2.c, c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074A1\u0005\u0007%s\u0005\u0007%s", "0", Double.valueOf(i), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
            double d = i;
            powerRecord.cpuPower = d;
            return d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ze", "0");
        return 0.0d;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean o(com.xunmeng.pinduoduo.power_monitor.data.h hVar) {
        int[] iArr;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074z5", "0");
        boolean e = com.xunmeng.pinduoduo.power.base.a.b.e();
        Logger.logI("CpuPowerFeature", "checkCollectAvailableAb == " + e, "0");
        boolean z = false;
        if (e && !g()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long u = u();
        if (u > 0) {
            hVar.c.f19536a = true;
            hVar.c.b = u;
            if (this.p && (iArr = this.n) != null && iArr.length > 0) {
                Map<Integer, List<long[]>> processCpuClusterStepsJiffiesInfo = PowerIpcManager.getInstance().getProcessCpuClusterStepsJiffiesInfo();
                hVar.c.c.clear();
                hVar.c.c.putAll(processCpuClusterStepsJiffiesInfo);
                Logger.logI("CpuPowerFeature", "cpu collect jiffies == " + hVar.c.i(), "0");
            }
            z = true;
        }
        Logger.logI("CpuPowerFeature", "cpu collect cpuTime == " + u + ", cost == " + (System.currentTimeMillis() - currentTimeMillis), "0");
        return z;
    }

    public c(com.xunmeng.pinduoduo.power.base.a aVar) {
        super(aVar);
        boolean d = com.xunmeng.pinduoduo.power.base.a.b.d();
        this.p = d;
        this.q = com.xunmeng.pinduoduo.power.base.a.b.x();
        Logger.logI("CpuPowerFeature", "enableAddCpuClusterPowerAb == " + d, "0");
        if (d) {
            this.n = new int[aVar.m()];
            int i = 0;
            while (true) {
                int[] iArr = this.n;
                if (i < iArr.length) {
                    iArr[i] = aVar.o(i);
                    i++;
                } else {
                    Logger.logI("CpuPowerFeature", "clusterSteps == " + Arrays.toString(this.n), "0");
                    return;
                }
            }
        }
    }

    private long u() {
        long[] processCpuTime = PowerIpcManager.getInstance().getProcessCpuTime(t());
        int length = processCpuTime.length;
        long j = 0;
        for (int i = 0; i < length; i++) {
            j += l.c(processCpuTime, i);
        }
        return j;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void e(Map<String, String> map) {
        super.e(map);
        if (!this.q) {
            PowerIpcManager.getInstance().startStatsCpuTasks(t());
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a, com.xunmeng.pinduoduo.power_monitor.c.d
    public void f(Map<String, String> map) {
        super.f(map);
        if (!this.q) {
            PowerIpcManager.getInstance().stopStatsCpuTasks(t());
        }
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.a
    protected String j() {
        return "CpuPowerFeature";
    }
}
