package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9 && (n.az instanceof HashMap)) {
            ar.h((com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.L((HashMap) n.az, Integer.valueOf(ar.n(1, fVar).bt())), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9 && (n.az instanceof HashMap)) {
            int bt = ar.n(1, fVar).bt();
            com.xunmeng.pinduoduo.aop_defensor.l.K((HashMap) n.az, Integer.valueOf(bt), ar.n(2, fVar));
        }
        ar.k(fVar);
    }

    public static void a(com.xunmeng.el.v8.core.f fVar) {
        HashMap hashMap = new HashMap();
        if (ar.m(fVar) < 1) {
            ar.j(hashMap, fVar);
            return;
        }
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 5) {
            ar.j(hashMap, fVar);
            return;
        }
        while (true) {
            int i2 = i + 1;
            if (i2 < n.aJ) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Integer.valueOf(((com.xunmeng.pinduoduo.m2.core.ah) n.aE[i]).bt()), (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i2]);
                i += 2;
            } else {
                ar.j(hashMap, fVar);
                return;
            }
        }
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        boolean z = true;
        if (ar.m(fVar) < 1) {
            ar.f(false, fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.f((n.aF == 9 && (n.az instanceof HashMap)) ? false : false, fVar);
    }
}
