package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String ahVar = ar.n(0, fVar).toString();
        int m = ar.m(fVar);
        int bt = m >= 2 ? ar.n(1, fVar).bt() : 0;
        if (bt == 0) {
            cVar.bw().i("lego:", ahVar);
        } else if (bt == 1) {
            cVar.bw().w("lego:", ahVar);
        } else if (m == 2) {
            cVar.bw().e("lego:", ahVar);
        }
        ar.k(fVar);
    }
}
