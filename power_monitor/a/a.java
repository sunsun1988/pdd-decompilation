package com.xunmeng.pinduoduo.power_monitor.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.power_monitor.data.k;
import com.xunmeng.pinduoduo.power_monitor.data.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements e {
    private boolean O;
    protected double i;
    protected double j;
    protected double k;
    protected int p;

    /* renamed from: a  reason: collision with root package name */
    protected String f19528a = "BaseCalculator";
    protected double b = 60.0d;
    protected double c = 70.0d;
    protected double d = 60.0d;
    protected double e = 18.0d;
    protected double f = 10.0d;
    protected double g = 0.0d;
    protected double h = 4.0E8d;
    protected double l = 0.04d;
    protected double m = 0.04d;
    protected double n = 0.4d;
    protected long q = 20971520;
    protected final int o = com.xunmeng.pinduoduo.power_monitor.e.b.a().b("mpcPowerThreshold", 1);
    private final double P = com.xunmeng.pinduoduo.power_monitor.e.b.a().d("pushScrOnRatio", 1.0d);

    /* JADX INFO: Access modifiers changed from: protected */
    public double E(int i) {
        if (i != 1) {
            if (i != 2) {
                return 0.0d;
            }
            return this.n;
        }
        return this.m;
    }

    protected List<com.xunmeng.pinduoduo.power_monitor.data.g> G(double d, Map<String, Integer> map, Map<String, Integer> map2, double d2, int i) {
        ArrayList arrayList = null;
        if (map != null && map2 != null) {
            if (!com.xunmeng.pinduoduo.power_monitor.data.g.c(d, this.o)) {
                return null;
            }
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, Integer>> it = map2.entrySet().iterator();
            while (true) {
                int i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                Integer num = (Integer) l.h(map, next.getKey());
                int b = p.b(next.getValue());
                if (num != null) {
                    i2 = p.b(num);
                }
                int i3 = b - i2;
                if (i3 > 0) {
                    double d3 = i3;
                    Double.isNaN(d3);
                    com.xunmeng.pinduoduo.power_monitor.data.g b2 = com.xunmeng.pinduoduo.power_monitor.data.g.b(next.getKey(), i3, Math.min(d, d3 * d2), this.o);
                    if (b2 != null) {
                        arrayList.add(b2);
                    }
                }
            }
            if (l.u(arrayList) > i) {
                Collections.sort(arrayList, c.f19530a);
                List<com.xunmeng.pinduoduo.power_monitor.data.g> subList = arrayList.subList(0, i);
                Logger.logI(this.f19528a, "mpc list size " + l.u(arrayList) + ", shrink to " + subList, "0");
                return subList;
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.e
    public void I() {
        this.p = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public double K(int i) {
        double d;
        if (i != 1) {
            if (i != 2) {
                return 0.0d;
            }
            d = this.l;
        } else {
            d = this.k;
        }
        return d / 1000.0d;
    }

    private void Q(k kVar, com.xunmeng.pinduoduo.power_monitor.data.c cVar, com.xunmeng.pinduoduo.power_monitor.data.c cVar2) {
        String str;
        int i;
        com.xunmeng.pinduoduo.power_monitor.data.c cVar3;
        com.xunmeng.pinduoduo.power_monitor.data.c cVar4;
        Iterator<Map.Entry<String, Long>> it;
        int i2;
        long j;
        a aVar = this;
        com.xunmeng.pinduoduo.power_monitor.data.c cVar5 = cVar2;
        StringBuilder sb = new StringBuilder();
        double t = t();
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<String, Long>> it2 = cVar.d.entrySet().iterator();
        String str2 = com.pushsdk.a.d;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        double d = 0.0d;
        int i3 = 0;
        while (it2.hasNext()) {
            Map.Entry<String, Long> next = it2.next();
            Long value = next.getValue();
            Long l = (Long) l.h(cVar5.d, next.getKey());
            if (l == null || p.c(l) == 0) {
                l = value;
            }
            if (p.c(l) > p.c(value)) {
                it = it2;
                Logger.logI(aVar.f19528a, "\u0005\u00074yi\u0005\u0007%s\u0005\u0007%s", "0", 0L, value);
                l = 0L;
            } else {
                it = it2;
            }
            long c = p.c(value) - p.c(l);
            String key = next.getKey();
            String m = k.m(key);
            double d2 = c;
            Double.isNaN(d2);
            double d3 = d2 * t;
            int l2 = k.l(m);
            double d4 = t;
            if (l2 == 11) {
                j2 += c;
                l.I(hashMap, key, Integer.valueOf((int) c));
                sb.append(i.a(key, key.indexOf(58) + 1));
                sb.append(" ");
                sb.append(c);
                sb.append("/");
                sb.append(value);
                sb.append(", ");
                i2 = l2;
                j = c;
            } else {
                i2 = l2;
                j = c;
                kVar.d(l2, c, d3);
                sb.append(m);
                sb.append(" ");
                sb.append(j);
                sb.append("/");
                sb.append(value);
                sb.append(", ");
                j2 = j2;
            }
            j4 += j;
            if (j > j3) {
                str2 = m;
                j3 = j;
                i3 = i2;
            }
            d += d3;
            aVar = this;
            cVar5 = cVar2;
            it2 = it;
            t = d4;
        }
        long j5 = j2;
        double d5 = t;
        ArrayList arrayList = new ArrayList();
        if (hashMap.isEmpty()) {
            str = "0";
            i = 2;
        } else {
            double d6 = j5;
            Double.isNaN(d6);
            i = 2;
            str = "0";
            kVar.d(11, j5, d6 * d5);
            if (j5 > j3) {
                str2 = "CpuOthers";
                j3 = j5;
                i3 = 11;
            }
            List<com.xunmeng.pinduoduo.power_monitor.data.g> G = G(d, new HashMap(), hashMap, d5, 5);
            if (G != null) {
                arrayList.addAll(G);
            }
        }
        String str3 = str2;
        int i4 = i3;
        double e = kVar.e(16);
        if (e > 0.0d) {
            cVar4 = cVar2;
            cVar3 = cVar;
            List<com.xunmeng.pinduoduo.power_monitor.data.g> F = F(e, cVar4.g, cVar3.g, d5);
            if (F != null) {
                arrayList.addAll(F);
                kVar.b.addAll(F);
            }
        } else {
            cVar3 = cVar;
            cVar4 = cVar2;
        }
        List<com.xunmeng.pinduoduo.power_monitor.data.g> F2 = F(d, cVar4.f, cVar3.f, d5);
        if (F2 != null) {
            arrayList.addAll(F2);
        }
        kVar.f(i4, arrayList);
        if (!cVar4.e.isEmpty() && !cVar3.e.isEmpty() && i4 == i) {
            List arrayList2 = new ArrayList();
            for (Map.Entry<String, o> entry : cVar3.e.entrySet()) {
                o oVar = (o) l.h(cVar4.e, entry.getKey());
                if (oVar == null) {
                    arrayList2.add(new o(entry.getValue()));
                } else {
                    o value2 = entry.getValue();
                    if (value2.c > oVar.c || value2.b > oVar.b) {
                        arrayList2.add(new o(value2.f19546a, value2.b - oVar.b, value2.c - oVar.c));
                        if (l.u(arrayList2) > 10) {
                            Collections.sort(arrayList2, b.f19529a);
                            arrayList2 = arrayList2.subList(0, 10);
                            cVar4 = cVar2;
                        }
                    }
                }
                cVar4 = cVar2;
            }
            kVar.c.addAll(arrayList2);
        }
        int i5 = 100;
        if (j4 > 0) {
            i5 = (int) ((j3 * 100) / j4);
        }
        Logger.logI(this.f19528a, "proc cpu time " + ((Object) sb) + "and [" + str3 + "] consume " + i5 + "%", str);
    }

    private void R(k kVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar2) {
        double u;
        if (eVar != null && eVar2 != null) {
            long j = ((eVar.r.b - eVar2.r.b) + eVar.r.f19538a) - eVar2.r.f19538a;
            long j2 = ((eVar.q.b - eVar2.q.b) + eVar.q.f19538a) - eVar2.q.f19538a;
            double u2 = u();
            double d = j2;
            Double.isNaN(d);
            double d2 = u2 * d;
            double v = v();
            double d3 = j;
            Double.isNaN(d3);
            double d4 = d2 + (v * d3);
            long j3 = j2 + j;
            kVar.d(5, j3, d4);
            ArrayList arrayList = new ArrayList();
            String i = com.xunmeng.pinduoduo.power_monitor.utils.c.i(eVar.d);
            com.xunmeng.pinduoduo.power_monitor.data.g H = H(i, (int) j3, d4);
            if (H != null) {
                arrayList.add(H);
            }
            Map<String, Integer> map = eVar2.t;
            Map<String, Integer> map2 = eVar.t;
            if (l.R("wifi", i)) {
                u = v();
            } else {
                u = u();
            }
            List<com.xunmeng.pinduoduo.power_monitor.data.g> F = F(d4, map, map2, u);
            if (F != null) {
                arrayList.addAll(F);
            }
            if (!arrayList.isEmpty()) {
                kVar.f(5, arrayList);
            }
        }
    }

    protected void A(k kVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar2) {
        long j;
        double D = D();
        if (fVar.f19539a >= fVar2.f19539a) {
            j = fVar.f19539a - fVar2.f19539a;
        } else {
            j = 0;
        }
        double d = j;
        Double.isNaN(d);
        double d2 = D * d;
        kVar.d(8, j, d2);
        long j2 = j;
        kVar.f(8, F(d2, fVar2.n, fVar.n, D));
        if (j2 > 0) {
            Logger.logI(this.f19528a, "alarm set up count : " + j2 + ", power " + com.xunmeng.pinduoduo.power_monitor.utils.c.h(d2), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public double B() {
        return this.e / 3600000.0d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public double C() {
        return this.f / 3600000.0d;
    }

    protected double D() {
        return this.g / 3600000.0d;
    }

    protected List<com.xunmeng.pinduoduo.power_monitor.data.g> F(double d, Map<String, Integer> map, Map<String, Integer> map2, double d2) {
        return G(d, map, map2, d2, 10);
    }

    public com.xunmeng.pinduoduo.power_monitor.data.g H(String str, int i, double d) {
        return com.xunmeng.pinduoduo.power_monitor.data.g.b(str, i, d, this.o);
    }

    public boolean J(com.xunmeng.pinduoduo.power_monitor.data.i iVar) {
        if (iVar.g < 4 || iVar.i || iVar.m) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.a.e
    public com.xunmeng.pinduoduo.power_monitor.data.i r(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2) {
        boolean z;
        double d;
        Logger.logI(this.f19528a, "\u0005\u00074ye", "0");
        boolean z2 = true;
        this.p++;
        int t = com.xunmeng.pinduoduo.power_monitor.e.a.a().t();
        if (com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && hVar.h == hVar2.h) {
            z = false;
        } else {
            z = true;
        }
        this.O = z;
        int i = (int) (hVar.f19541a - hVar2.f19541a);
        com.xunmeng.pinduoduo.power_monitor.data.i iVar = new com.xunmeng.pinduoduo.power_monitor.data.i();
        k kVar = iVar.p;
        s(kVar, hVar, hVar2);
        Logger.logI(this.f19528a, "C " + this.p + ", power: " + kVar.j().toString() + " @" + i, "0");
        String str = this.f19528a;
        StringBuilder sb = new StringBuilder();
        sb.append("powerSource: ");
        sb.append(kVar);
        Logger.logI(str, sb.toString(), "0");
        iVar.m = this.O;
        iVar.d = i;
        iVar.e = t;
        iVar.f = hVar.d.d;
        if (kVar.e(5) <= (this.q * iVar.d) / 3600) {
            z2 = false;
        }
        iVar.s = z2;
        iVar.f19542a = kVar.h();
        iVar.h = kVar.i();
        double f = com.xunmeng.pinduoduo.power_monitor.e.a.a().f();
        double d2 = t;
        Double.isNaN(d2);
        iVar.b = (f * d2) / 3600.0d;
        if (com.xunmeng.pinduoduo.power.base.a.b.y()) {
            boolean z3 = com.xunmeng.pinduoduo.power.base.a.b.z();
            if (!com.xunmeng.pinduoduo.power.base.a.b.A()) {
                i = com.xunmeng.pinduoduo.power_monitor.e.a.a().u();
            }
            if (com.xunmeng.pinduoduo.power_monitor.e.a.a().k()) {
                d = 0.03d;
            } else {
                d = 0.007d;
            }
            if (z3) {
                t = i;
            }
            double d3 = t;
            Double.isNaN(d3);
            iVar.c = d * d3;
        } else {
            iVar.c = iVar.b * 5.0d;
        }
        iVar.q = (int) kVar.e(3);
        iVar.r = kVar.e(4);
        iVar.n = hVar;
        iVar.o = hVar2;
        iVar.g = N(iVar);
        iVar.k = J(iVar);
        return iVar;
    }

    public double t() {
        return this.b / 3600000.0d;
    }

    public double u() {
        return this.c / this.h;
    }

    protected double v() {
        return this.d / this.h;
    }

    protected void w(k kVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar2) {
        double d;
        StringBuilder sb = new StringBuilder();
        long j = 0;
        long j2 = 0;
        String str = com.pushsdk.a.d;
        for (Map.Entry<String, Long> entry : eVar.s.entrySet()) {
            Long l = (Long) l.h(eVar2.s, entry.getKey());
            if (l == null) {
                l = Long.valueOf(j);
            }
            long c = p.c(entry.getValue()) - p.c(l);
            if (c < j) {
                Logger.logI(this.f19528a, "wrong net req density " + c + ", and set to " + entry.getValue(), "0");
                c = p.c(entry.getValue());
            }
            if (c > j2) {
                str = entry.getKey();
                j2 = c;
            }
            j = 0;
            if (c > 0) {
                sb.append(entry.getKey());
                sb.append(" ");
                sb.append(c);
                sb.append(", ");
            }
        }
        double d2 = j2;
        double K = K(eVar.d);
        Double.isNaN(d2);
        double d3 = d2 * K;
        kVar.d(4, j2, d3);
        int u = eVar.u() - eVar2.u();
        if (u > 0) {
            double d4 = u;
            Double.isNaN(d4);
            d = d3 / d4;
        } else {
            d = 0.0d;
        }
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.power_monitor.data.g H = H("llk", eVar.c - eVar2.c, d);
        if (H != null) {
            arrayList.add(H);
        }
        long j3 = j2;
        List<com.xunmeng.pinduoduo.power_monitor.data.g> G = G(d3, eVar2.p, eVar.p, d, 5);
        if (G != null) {
            arrayList.addAll(G);
        }
        List<com.xunmeng.pinduoduo.power_monitor.data.g> F = F(d3, eVar2.n, eVar.n, d);
        if (F != null) {
            arrayList.addAll(F);
        }
        kVar.f(4, arrayList);
        Logger.logI(this.f19528a, "net req density, " + ((Object) sb) + "and max [" + str + "] " + j3 + ", power " + d3, "0");
    }

    protected void x(k kVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar, com.xunmeng.pinduoduo.power_monitor.data.e eVar2) {
        double S = S(eVar.d, this.O);
        long max = Math.max(eVar.f - eVar2.f, 0);
        double d = max;
        Double.isNaN(d);
        double d2 = d * S;
        kVar.d(3, max, d2);
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.power_monitor.data.g H = H("ping", eVar.g - eVar2.g, S);
        if (H != null) {
            arrayList.add(H);
        }
        List<com.xunmeng.pinduoduo.power_monitor.data.g> F = F(d2, eVar2.o, eVar.o, S);
        if (F != null && !F.isEmpty()) {
            arrayList.addAll(F);
        }
        if (!arrayList.isEmpty()) {
            kVar.f(3, arrayList);
        }
    }

    protected void y(k kVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar2) {
        long j;
        double B = B();
        if (fVar.e >= fVar2.e) {
            j = fVar.e - fVar2.e;
        } else {
            j = 0;
        }
        double d = j;
        Double.isNaN(d);
        double d2 = B * d;
        kVar.d(6, j, d2);
        kVar.f(6, F(d2, fVar2.m, fVar.m, B));
        if (j > 0) {
            Logger.logI(this.f19528a, "wake lock consume time(ms) : " + j + ", power " + com.xunmeng.pinduoduo.power_monitor.utils.c.h(d2), "0");
        }
    }

    protected void z(k kVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar, com.xunmeng.pinduoduo.power_monitor.data.f fVar2) {
        long j;
        double C = C();
        if (fVar.f >= fVar2.f) {
            j = fVar.f - fVar2.f;
        } else {
            j = 0;
        }
        double d = j;
        Double.isNaN(d);
        double d2 = C * d;
        kVar.d(7, j, d2);
        long j2 = j;
        kVar.f(7, F(d2, fVar2.o, fVar.o, C));
        if (j2 > 0) {
            Logger.logI(this.f19528a, "sensor hit times : " + j2 + ", power " + com.xunmeng.pinduoduo.power_monitor.utils.c.h(d2), "0");
        }
    }

    public a() {
        this.i = 0.75d;
        this.j = 0.3d;
        this.k = 0.004d;
        this.i = com.xunmeng.pinduoduo.power_monitor.e.b.a().d("highLevelWeights", this.i);
        this.j = com.xunmeng.pinduoduo.power_monitor.e.b.a().d("lightLevelWeights", this.j);
        this.k = com.xunmeng.pinduoduo.power_monitor.e.b.a().d("wifiReqPower", this.k);
    }

    private double S(int i, boolean z) {
        double E = E(i);
        if (z) {
            return E * this.P;
        }
        return E;
    }

    protected void s(k kVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2) {
        boolean z;
        if (com.xunmeng.pinduoduo.power_monitor.e.a.a().g() && hVar.h == hVar2.h) {
            z = false;
        } else {
            z = true;
        }
        this.O = z;
        Q(kVar, hVar.c, hVar2.c);
        R(kVar, hVar.d, hVar2.d);
        if (!com.xunmeng.pinduoduo.power_monitor.e.a.a().k() && com.xunmeng.pinduoduo.power_monitor.e.a.a().g()) {
            w(kVar, hVar.d, hVar2.d);
            x(kVar, hVar.d, hVar2.d);
        }
        y(kVar, hVar.g, hVar2.g);
        z(kVar, hVar.g, hVar2.g);
        A(kVar, hVar.g, hVar2.g);
    }
}
