package com.xunmeng.pinduoduo.power_monitor.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.h;
import com.xunmeng.pinduoduo.power_monitor.data.o;
import com.xunmeng.pinduoduo.power_monitor.e.e;
import com.xunmeng.pinduoduo.process_stats.PowerIpcManager;
import com.xunmeng.pinduoduo.process_stats.TaskRecord;
import com.xunmeng.pinduoduo.process_stats.utils.PowerProcessUtils;
import com.xunmeng.pinduoduo.process_stats.utils.ProcInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements b {
    private final HashMap<String, Long> d = new HashMap<>();
    private final HashMap<String, Long> e = new HashMap<>();
    private final Map<String, Long> f = new HashMap();
    private final Map<String, Integer> g = new HashMap();
    private final Map<String, Integer> h = new HashMap();
    private final Map<String, o> i = new HashMap();

    private String[] j() {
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
        new e().a(fastGetRunningAppProcess);
        return (String[]) hashSet.toArray(new String[0]);
    }

    private Map<String, Integer> m(Map<String, Map<String, Long>> map) {
        Integer valueOf;
        if (map != null) {
            for (Map.Entry<String, Map<String, Long>> entry : map.entrySet()) {
                for (Map.Entry<String, Long> entry2 : entry.getValue().entrySet()) {
                    int intValue = entry2.getValue().intValue();
                    Integer num = (Integer) l.h(this.h, entry2.getKey());
                    if (num != null) {
                        valueOf = Integer.valueOf(p.b(num) + intValue);
                    } else {
                        valueOf = Integer.valueOf(intValue);
                    }
                    l.I(this.h, entry2.getKey(), valueOf);
                }
            }
        }
        return new HashMap(this.h);
    }

    private Map<String, Map<String, Long>> n(String[] strArr) {
        HashMap hashMap = new HashMap();
        List<TaskRecord>[] taskStats = PowerIpcManager.getInstance().getTaskStats(strArr);
        if (taskStats != null) {
            for (int i = 0; i < strArr.length; i++) {
                List<TaskRecord> list = taskStats[i];
                if (list != null && !list.isEmpty()) {
                    Boolean bool = null;
                    HashMap hashMap2 = new HashMap();
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        TaskRecord taskRecord = (TaskRecord) V.next();
                        if (taskRecord.getTimes() == 0) {
                            l.I(hashMap2, taskRecord.getName(), Long.valueOf(taskRecord.getCount()));
                        } else if (taskRecord.getTimes() > 0) {
                            if (bool == null) {
                                bool = Boolean.valueOf(TextUtils.equals(strArr[i], com.aimi.android.common.build.a.b));
                            }
                            if (p.g(bool)) {
                                o(taskRecord);
                            }
                        }
                    }
                    l.I(hashMap, strArr[i], hashMap2);
                }
            }
        }
        return hashMap;
    }

    private void o(TaskRecord taskRecord) {
        o oVar = (o) l.h(this.i, taskRecord.getName());
        if (oVar == null) {
            oVar = new o(taskRecord.getName());
            l.I(this.i, oVar.f19546a, oVar);
        }
        oVar.b += taskRecord.getCount();
        oVar.c += taskRecord.getTimes();
    }

    private Map<String, o> p() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, o> entry : this.i.entrySet()) {
            l.I(hashMap, entry.getKey(), new o(entry.getValue()));
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public boolean c(h hVar, h hVar2) {
        Object obj;
        Object obj2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074yl", "0");
        long currentTimeMillis = System.currentTimeMillis();
        String[] j = j();
        hVar.c.d.putAll(k(j));
        boolean z = !hVar.c.d.isEmpty();
        hVar.c.g.putAll(l());
        if (com.xunmeng.pinduoduo.power.base.a.b.m()) {
            hVar.c.h.putAll(n(j));
            hVar.c.f.putAll(m(hVar.c.h));
            hVar.c.e.putAll(p());
        }
        boolean F = com.xunmeng.pinduoduo.power.base.a.b.F();
        Logger.logI("CpuCollector", "enablePrintLogConsumerAb == " + F, "0");
        int M = l.M(hVar.c.g);
        StringBuilder sb = new StringBuilder();
        sb.append("mecoPages == ");
        if (M > 10) {
            obj = Integer.valueOf(M);
        } else {
            obj = hVar.c.g;
        }
        sb.append(obj);
        Logger.logI("CpuCollector", sb.toString(), "0");
        if (F && M > 10) {
            Logger.logI("CpuCollector", "mecoPages == " + hVar.c.g, "0");
        }
        int M2 = l.M(hVar.c.f);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("taskStats == ");
        if (M2 > 10) {
            obj2 = Integer.valueOf(M2);
        } else {
            obj2 = hVar.c.f;
        }
        sb2.append(obj2);
        Logger.logI("CpuCollector", sb2.toString(), "0");
        if (F && M2 > 10) {
            Logger.logI("CpuCollector", "taskStats == " + hVar.c.f, "0");
        }
        Logger.logI("CpuCollector", "cpu collect cpuTime == " + hVar.c.d + ", cost == " + (System.currentTimeMillis() - currentTimeMillis), "0");
        return z;
    }

    private Map<String, Long> k(String[] strArr) {
        long j;
        long[] processCpuTime = PowerIpcManager.getInstance().getProcessCpuTime(strArr);
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            long c = l.c(processCpuTime, i);
            Long l = (Long) l.L(this.d, str);
            if (l != null && p.c(l) <= c) {
                j = c - p.c(l);
            } else {
                j = c;
            }
            Long l2 = (Long) l.L(this.e, str);
            if (l2 != null) {
                j += p.c(l2);
            }
            l.K(this.e, str, Long.valueOf(j));
            l.K(this.d, str, Long.valueOf(c));
        }
        return new HashMap(this.e);
    }

    private Map<String, Integer> l() {
        Map<String, Long> mecoPageCpuTime = PowerIpcManager.getInstance().getMecoPageCpuTime();
        if (mecoPageCpuTime != null) {
            for (Map.Entry<String, Long> entry : mecoPageCpuTime.entrySet()) {
                long j = (Long) l.h(this.f, entry.getKey());
                if (j == null) {
                    j = 0L;
                }
                int c = (int) (p.c(entry.getValue()) - p.c(j));
                if (c < 0) {
                    Logger.logI("CpuCollector", "wrong meco page time " + entry.getValue() + ", delta " + c + ", set to " + entry.getValue(), "0");
                    c = entry.getValue().intValue();
                }
                Integer num = (Integer) l.h(this.g, entry.getKey());
                Map<String, Integer> map = this.g;
                String key = entry.getKey();
                if (num != null) {
                    c += p.b(num);
                }
                l.I(map, key, Integer.valueOf(c));
            }
            this.f.putAll(mecoPageCpuTime);
        }
        return new HashMap(this.g);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public void a() {
        PowerIpcManager.getInstance().startStatsCpuTasks(j());
        this.i.clear();
        this.g.clear();
        this.f.clear();
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.b.b
    public void b() {
        PowerIpcManager.getInstance().stopStatsCpuTasks(j());
    }
}
