package com.xunmeng.pinduoduo.power_monitor.data;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public long b;
    public int d;
    public int e;
    public boolean f;
    public long i;
    public long j;
    public long k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public List<n> r;
    public List<n> s;
    public List<n> t;
    public List<n> u;
    public List<n> v;
    public List<n> w;
    public List<n> x;
    public List<n> y = new ArrayList();
    public boolean h = com.xunmeng.pinduoduo.power_monitor.e.a.a().g();
    public boolean g = com.xunmeng.pinduoduo.power_monitor.e.a.a().k();

    /* renamed from: a  reason: collision with root package name */
    public String f19543a = com.xunmeng.pinduoduo.power_monitor.utils.c.c();
    public int c = (int) com.xunmeng.pinduoduo.power_monitor.e.a.a().v();

    public static String B(List<n> list) {
        if (list == null) {
            return "[]";
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        if (!V.hasNext()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            sb.append(((n) V.next()).toString());
            if (!V.hasNext()) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(',');
            sb.append(' ');
        }
    }

    public static c.a D(Map<String, Object> map) {
        String str;
        HashMap hashMap;
        HashMap hashMap2;
        long j;
        long j2;
        try {
            hashMap = new HashMap();
            hashMap2 = new HashMap();
            hashMap2.put(Consts.DURATION, Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, Consts.DURATION))));
            hashMap2.put("pl", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "pl"))));
            hashMap2.put("tx", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "tx"))));
            hashMap2.put("rx", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "rx"))));
            hashMap2.put("cpuTime", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "cpuTime"))));
            hashMap2.put("request", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "request"))));
            hashMap2.put("pingWake", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "pingWake"))));
            hashMap2.put("pushWake", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "pushWake"))));
            hashMap2.put("llk", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "llk"))));
            hashMap2.put("netChanged", Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b(F(map, "netChanged"))));
            long j3 = 1;
            if (Boolean.parseBoolean(G(map, "charging"))) {
                j = 1;
            } else {
                j = 0;
            }
            hashMap2.put("charging", Long.valueOf(j));
            if (Boolean.parseBoolean(G(map, "screenOff"))) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            hashMap2.put("screenOff", Long.valueOf(j2));
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "hpn");
            if (h != null) {
                if (!Boolean.parseBoolean(h.toString())) {
                    j3 = 0;
                }
                hashMap2.put("hpn", Long.valueOf(j3));
            }
            hashMap.put("collTime", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "collTime"));
            hashMap.put("mp", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "mp"));
            hashMap.put("netType", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "netType"));
            hashMap.put("reqs", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "reqs"));
            hashMap.put("lliReqs", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "lliReqs"));
            hashMap.put("wakePushes", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "wakePushes"));
            hashMap.put("alarms", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "alarms"));
            hashMap.put("wakelocks", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "wakelocks"));
            hashMap.put("sensors", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "sensors"));
            hashMap.put("tasks", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "tasks"));
            str = "PowerRecord2";
        } catch (Throwable th) {
            th = th;
            str = "PowerRecord2";
        }
        try {
            Logger.logI(str, "tags == " + hashMap, "0");
            return new c.a().q(91418L).o(hashMap2).n(hashMap);
        } catch (Throwable th2) {
            th = th2;
            Logger.e(str, "buildReportParams failed", th);
            return null;
        }
    }

    private List<n> E(List<g>[] listArr, int i) {
        List<g> list;
        ArrayList arrayList = new ArrayList();
        if (i >= 0 && i < listArr.length && (list = listArr[i]) != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public void A(List<g>[] listArr) {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < listArr.length; i++) {
            List<g> list = listArr[i];
            if (list != null && !list.isEmpty() && k.n(i)) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    g gVar = (g) V.next();
                    g gVar2 = (g) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, gVar.f);
                    if (gVar2 == null) {
                        gVar2 = new g(gVar.f, 0, 0);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, gVar.f, gVar2);
                    }
                    gVar2.e(gVar);
                }
            }
        }
        this.x = new ArrayList(hashMap.values());
        this.t = new ArrayList();
        this.r = E(listArr, 4);
        this.s = E(listArr, 3);
        this.v = E(listArr, 8);
        this.w = E(listArr, 7);
        this.u = E(listArr, 6);
        this.y = E(listArr, 5);
    }

    public Map<String, Object> C() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "collTime", this.f19543a);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.DURATION, Long.valueOf(this.b));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pl", Integer.valueOf(this.d));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "titanAge", Integer.valueOf(this.c));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mp", k.k(this.e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hpn", Boolean.valueOf(this.f));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tx", Long.valueOf(this.j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rx", Long.valueOf(this.k));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cpuTime", Long.valueOf(this.i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request", Integer.valueOf(this.l));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pingWake", Integer.valueOf(this.m));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pushWake", Integer.valueOf(this.n));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "llk", Integer.valueOf(this.o));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "netChanged", Integer.valueOf(this.p));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "charging", Boolean.valueOf(this.g));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "screenOff", Boolean.valueOf(this.h));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "netType", com.xunmeng.pinduoduo.power_monitor.utils.c.i(this.q));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "reqs", B(this.r));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lliReqs", B(this.t));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wakePushes", B(this.s));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "alarms", B(this.v));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wakelocks", B(this.u));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sensors", B(this.w));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tasks", B(this.x));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "traffics", B(this.y));
        return hashMap;
    }

    public String toString() {
        return "{, time='" + this.f19543a + "', duration=" + this.b + ", titanAge=" + this.c + ", cpuTime=" + this.i + ", txBytes=" + this.j + ", rxBytes=" + this.k + ", request=" + this.l + ", pingWake=" + this.m + ", pushWake=" + this.n + ", longLink=" + this.o + ", netChanged=" + this.p + ", netType=" + this.q + ", charging=" + this.g + ", screenOff=" + this.h + ", reqs=" + this.r + ", wakePushes=" + this.s + '}';
    }

    public void z(i iVar) {
        this.d = iVar.g;
        this.e = iVar.h;
        this.f = iVar.k;
        this.b = iVar.d;
        this.f19543a = iVar.o.b;
        this.q = iVar.f;
        this.g = iVar.i;
        this.h = iVar.j;
    }

    private static String F(Map<String, Object> map, String str) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (h == null) {
            return "0L";
        }
        return h.toString();
    }

    private static String G(Map<String, Object> map, String str) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (h == null) {
            return "false";
        }
        return h.toString();
    }
}
