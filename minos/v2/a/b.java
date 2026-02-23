package com.xunmeng.pinduoduo.minos.v2.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b {
    public abstract float a(List<Float> list);

    /* JADX INFO: Access modifiers changed from: protected */
    public float b(List<Float> list) {
        float f = 0.0f;
        if (l.u(list) == 0) {
            return 0.0f;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            f += p.d((Float) V.next());
        }
        return f / l.u(list);
    }
}
