package com.xunmeng.pinduoduo.minos.v2.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends b {
    @Override // com.xunmeng.pinduoduo.minos.v2.a.b
    public float a(List<Float> list) {
        if (l.u(list) == 0) {
            return 0.0f;
        }
        return b(list.subList(l.u(list) / 2, l.u(list)));
    }
}
