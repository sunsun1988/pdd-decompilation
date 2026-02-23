package com.xunmeng.pinduoduo.lego.v8.list;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static com.alibaba.android.vlayout.a.b a(int i, com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (i != 19) {
            if (i != 24) {
                if (i != 21) {
                    if (i != 22) {
                        return null;
                    }
                    return c(aVar);
                }
                return b(aVar);
            }
            return d(aVar);
        }
        return b(aVar);
    }

    private static com.xunmeng.pinduoduo.lego.a.a b(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        com.xunmeng.pinduoduo.lego.a.a aVar2 = new com.xunmeng.pinduoduo.lego.a.a(1);
        if (aVar != null) {
            if (aVar.bE > 0) {
                aVar2.B(Math.min(aVar.bE, 16384));
            }
            if (aVar.bF == Integer.MAX_VALUE) {
                aVar2.C(0);
            } else {
                aVar2.C(aVar.bF);
            }
            if (aVar.bG == Integer.MAX_VALUE) {
                aVar2.E(0);
            } else {
                aVar2.E(aVar.bG);
            }
            e(aVar2, aVar);
        }
        aVar2.A(false);
        return aVar2;
    }

    private static com.xunmeng.pinduoduo.lego.a.d c(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        com.xunmeng.pinduoduo.lego.a.d dVar = new com.xunmeng.pinduoduo.lego.a.d();
        e(dVar, aVar);
        dVar.A((int) aVar.E);
        return dVar;
    }

    private static com.alibaba.android.vlayout.a.n d(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        com.alibaba.android.vlayout.a.n nVar = new com.alibaba.android.vlayout.a.n();
        if (aVar != null) {
            if (aVar.bE > 0) {
                nVar.F(aVar.bE);
            }
            nVar.B = aVar.bF;
            nVar.A = aVar.bG;
            e(nVar, aVar);
        }
        return nVar;
    }

    private static void e(com.alibaba.android.vlayout.a.b bVar, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar == null) {
            return;
        }
        bVar.ab = (int) aVar.z;
        bVar.ad = (int) aVar.A;
        bVar.ac = (int) aVar.B;
        bVar.ae = (int) aVar.C;
        bVar.af = (int) aVar.v;
        bVar.ah = (int) aVar.w;
        bVar.ag = (int) aVar.x;
        bVar.ai = (int) aVar.y;
        if (aVar.fO.d(16)) {
            bVar.O(aVar.u);
        }
    }
}
