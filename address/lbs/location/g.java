package com.xunmeng.pinduoduo.address.lbs.location;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    int f6154a;
    private List<c_1> h = new CopyOnWriteArrayList();
    private final b i;

    private boolean k(c_1 c_1Var, c_1 c_1Var2) {
        if (c_1Var == null || c_1Var.f6151a == null) {
            return true;
        }
        if (c_1Var2 == null || c_1Var2.f6151a == null) {
            return false;
        }
        return p.c(TimeStamp.getRealLocalTime()) - c_1Var.f6151a.getTime() >= com.xunmeng.pinduoduo.address.lbs.h.l() || ((double) c_1Var.f6151a.getAccuracy()) <= 0.0d || c_1Var.f6151a.getAccuracy() > c_1Var2.f6151a.getAccuracy();
    }

    public int b() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.h);
    }

    public boolean d(c_1 c_1Var) {
        boolean add = this.h.add(c_1Var);
        this.i.g(this.h);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q9", "0");
        return add;
    }

    public c_1[] f() {
        c_1[] c_1VarArr;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.h) > 0) {
            c_1VarArr = (c_1[]) this.h.toArray(new c_1[0]);
        } else {
            c_1VarArr = null;
        }
        if (c_1VarArr == null) {
            return new c_1[0];
        }
        return c_1VarArr;
    }

    public void g() {
        this.i.h();
    }

    public g(int i) {
        b bVar = new b();
        this.i = bVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pw\u0005\u0007%s", "0", Integer.valueOf(i));
        this.f6154a = i;
        List<c_1> e = bVar.e();
        if (e != null) {
            Logger.logI("Pdd.LocationCacheStrategy", "LocationInfoCache list size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(e), "0");
            List<c_1> j = j(e);
            Logger.logI("Pdd.LocationCacheStrategy", "LocationInfoCache process list size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(j), "0");
            this.h.addAll(j);
        }
    }

    private List<c_1> j(List<c_1> list) {
        if (AbTest.instance().isFlowControl("ab_location_process_cache_6040", true)) {
            boolean isFlowControl = AbTest.instance().isFlowControl("ab_location_process_cache_write_6040", true);
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                int i = 0;
                if (!V.hasNext()) {
                    break;
                }
                c_1 c_1Var = (c_1) V.next();
                if (c_1Var != null && c_1Var.f6151a != null && p.c(TimeStamp.getRealLocalTime()) - c_1Var.f6151a.getTime() < com.xunmeng.pinduoduo.address.lbs.h.m() && !com.xunmeng.pinduoduo.aop_defensor.l.R("net_baidu_service", c_1Var.f6151a.getProvider())) {
                    if (isFlowControl && c_1Var.b != null) {
                        int n = com.xunmeng.pinduoduo.address.lbs.h.n();
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(c_1Var.b);
                        while (V2.hasNext()) {
                            if (((l_1) V2.next()) != null && i != n) {
                                i++;
                            } else {
                                V2.remove();
                            }
                        }
                    }
                    copyOnWriteArrayList.add(c_1Var);
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(copyOnWriteArrayList) > this.f6154a) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(copyOnWriteArrayList) - this.f6154a; u < com.xunmeng.pinduoduo.aop_defensor.l.u(copyOnWriteArrayList); u++) {
                    copyOnWriteArrayList2.add((c_1) com.xunmeng.pinduoduo.aop_defensor.l.y(copyOnWriteArrayList, u));
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PE\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(copyOnWriteArrayList)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(copyOnWriteArrayList2)));
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
            if (isFlowControl) {
                this.i.g(copyOnWriteArrayList);
            }
            return copyOnWriteArrayList;
        }
        return list;
    }

    public void c(int i) {
        if (AbTest.instance().isFlowControl("ab_location_remove_old_data_6020", true)) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.h);
            if (u > i) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = u - i; i2 < u; i2++) {
                    try {
                        arrayList.add(this.h.get(i2));
                    } catch (Exception e) {
                        Logger.e("Pdd.LocationCacheStrategy", e);
                    }
                }
                this.h = new CopyOnWriteArrayList(arrayList);
                Logger.logI("Pdd.LocationCacheStrategy", "remove oldest LocationAboutInfo cache, cur cacheInfoList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.h), "0");
            }
        } else {
            this.h.remove(0);
        }
        this.i.g(this.h);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q8", "0");
    }

    public void e(c_1 c_1Var, c_1 c_1Var2) {
        boolean k = k(c_1Var, c_1Var2);
        if (k) {
            this.h.remove(c_1Var);
            this.h.add(c_1Var2);
            this.i.g(this.h);
        }
        Logger.logI("Pdd.LocationCacheStrategy", "replace LocationAboutInfo:" + k, "0");
    }
}
