package com.xunmeng.pinduoduo.minos.v2.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends b {
    @Override // com.xunmeng.pinduoduo.minos.v2.a.b
    public float a(List<Float> list) {
        Collections.sort(list);
        double u = l.u(list);
        Double.isNaN(u);
        double u2 = l.u(list);
        Double.isNaN(u2);
        return b(list.subList((int) (u * 0.1d), (int) (u2 * 0.9d)));
    }
}
