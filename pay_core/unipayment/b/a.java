package com.xunmeng.pinduoduo.pay_core.unipayment.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.d;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private b e;

    private void g() {
        this.e.h().clear();
        this.e.i().clear();
        if (this.e.d().isEmpty()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074iW", "0");
        } else if (this.e.g()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074iX", "0");
            this.e.h().addAll(this.e.d());
        } else {
            d dVar = this.e.f18914a;
            Iterator V = l.V(this.e.d());
            while (V.hasNext()) {
                d dVar2 = (d) V.next();
                if (dVar2.i && (dVar == null || !dVar.equals(dVar2))) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00074jw\u0005\u0007%s", "0", Integer.valueOf(dVar2.b));
                    this.e.i().add(dVar2);
                } else {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00074j1\u0005\u0007%s", "0", Integer.valueOf(dVar2.b));
                    this.e.h().add(dVar2);
                }
            }
        }
    }

    private void h(d dVar) {
        if (!dVar.i) {
            return;
        }
        dVar.i = false;
        this.e.i().remove(dVar);
        if (!this.e.h().contains(dVar)) {
            this.e.h().add(dVar);
        }
    }

    public void c(d dVar) {
        if (dVar != null && dVar.h) {
            Iterator V = l.V(this.e.h());
            while (V.hasNext()) {
                d dVar2 = (d) V.next();
                dVar2.j = dVar.equals(dVar2);
            }
            this.e.f(dVar);
            h(dVar);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074jx\u0005\u0007%s", "0", dVar);
    }

    public void d() {
        this.e.b = true;
        if (this.e.i().isEmpty()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jB", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074jC", "0");
        Iterator V = l.V(this.e.i());
        while (V.hasNext()) {
            d dVar = (d) V.next();
            dVar.i = false;
            this.e.h().add(dVar);
        }
        this.e.i().clear();
    }

    public a(b bVar) {
        this.e = bVar;
    }

    private d f(Integer num) {
        int b = com.xunmeng.pinduoduo.pay_core.a.b();
        Iterator V = l.V(this.e.d());
        d dVar = null;
        d dVar2 = null;
        d dVar3 = null;
        d dVar4 = null;
        d dVar5 = null;
        while (V.hasNext()) {
            d dVar6 = (d) V.next();
            if (dVar == null && num != null && dVar6.z(p.b(num))) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074ik\u0005\u0007%s", "0", dVar6);
                dVar = dVar6;
            }
            if (dVar2 == null && dVar6.k && dVar6.h) {
                dVar2 = dVar6;
            }
            if (dVar6.h && dVar6.z(b)) {
                dVar3 = dVar6;
            }
            if (dVar6.h && dVar6.z(2)) {
                dVar4 = dVar6;
            }
            if (dVar5 == null && dVar6.h) {
                dVar5 = dVar6;
            }
        }
        if (dVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074il\u0005\u0007%s", "0", dVar);
            return dVar;
        } else if (dVar2 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074im\u0005\u0007%s", "0", dVar2);
            return dVar2;
        } else if (dVar3 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074in\u0005\u0007%s", "0", dVar3);
            return dVar3;
        } else if (dVar4 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074is\u0005\u0007%s", "0", dVar4);
            return dVar4;
        } else if (dVar5 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074it\u0005\u0007%s", "0", dVar5);
            return dVar5;
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074iu\u0005\u0007%s", "0", this.e.d());
            return null;
        }
    }

    public void a(List<d> list, Integer num) {
        CollectionUtils.removeNull(list);
        this.e.e(list);
        this.e.f(f(num));
        g();
    }

    public void b(List<d> list) {
        CollectionUtils.removeNull(list);
        List<d> d = this.e.d();
        this.e.e(list);
        if (list != null) {
            d dVar = this.e.f18914a;
            Iterator V = l.V(list);
            boolean z = false;
            while (V.hasNext()) {
                d dVar2 = (d) V.next();
                if (dVar != null && !z && dVar.equals(dVar2)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074hM\u0005\u0007%s\u0005\u0007%s", "0", dVar, dVar2);
                    this.e.f(dVar2);
                    z = true;
                }
                if (dVar2.x()) {
                    Iterator V2 = l.V(d);
                    while (true) {
                        if (V2.hasNext()) {
                            d dVar3 = (d) V2.next();
                            if (dVar2.equals(dVar3)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hN\u0005\u0007%s\u0005\u0007%s", "0", dVar2, dVar3);
                                dVar2.y(dVar3);
                                break;
                            }
                        }
                    }
                }
            }
            if (!z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hO", "0");
                this.e.f(f(null));
            }
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074hS", "0");
            this.e.f(null);
        }
        g();
    }
}
