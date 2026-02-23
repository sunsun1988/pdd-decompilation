package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    public static void a(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        ah bb = ah.bb(fVar);
        for (int i = 0; i < m; i += 2) {
            bb.f().m().put(BaseTValue.o(ar.n(i, fVar), fVar, false), ah.aM(ar.n(i + 1, fVar)));
        }
        bb.f17245a = fVar.i.r();
        ar.h(bb, fVar);
    }
}
