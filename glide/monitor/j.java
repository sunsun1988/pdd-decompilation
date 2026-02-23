package com.xunmeng.pinduoduo.glide.monitor;

import com.bumptech.glide.load.b.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static void a(com.xunmeng.basiccomponent.cdn.i.a aVar, com.bumptech.glide.load.b.b bVar) {
        com.xunmeng.basiccomponent.cdn.i.c cVar;
        if (aVar != null && bVar != null) {
            bVar.ay = aVar.W();
            bVar.az = aVar.s();
            bVar.aB = aVar.ab();
            bVar.aC = aVar.ac();
            bVar.aD = aVar.P();
            bVar.aE = aVar.Y();
            List<com.xunmeng.basiccomponent.cdn.i.c> t = aVar.t();
            if (t == null || (cVar = (com.xunmeng.basiccomponent.cdn.i.c) com.xunmeng.pinduoduo.aop_defensor.l.y(t, com.xunmeng.pinduoduo.aop_defensor.l.u(t) - 1)) == null) {
                return;
            }
            bVar.aF = cVar.i();
            bVar.aH = cVar.f();
            bVar.aI = cVar.s();
            bVar.aJ = cVar.u();
            bVar.aK = cVar.ab();
            bVar.aL = cVar.K();
            bVar.aM = cVar.O();
            bVar.aN = cVar.S();
            bVar.aO = cVar.l();
            bVar.aP = cVar.W();
            bVar.aQ = cVar.aa();
            bVar.aR = cVar.w();
            bVar.aS = cVar.z();
            bVar.au = cVar.ai();
            bVar.av = cVar.D();
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(t);
            while (V.hasNext()) {
                com.xunmeng.basiccomponent.cdn.i.c cVar2 = (com.xunmeng.basiccomponent.cdn.i.c) V.next();
                if (cVar2 != null) {
                    b.a aVar2 = new b.a();
                    aVar2.f1518a = cVar2.b();
                    aVar2.b = cVar2.K();
                    aVar2.c = cVar2.O();
                    aVar2.d = cVar2.W();
                    aVar2.e = cVar2.ag();
                    aVar2.f = cVar2.z();
                    aVar2.g = cVar2.s();
                    aVar2.h = cVar2.i();
                    arrayList.add(aVar2);
                }
            }
            bVar.bf = arrayList;
        }
    }
}
