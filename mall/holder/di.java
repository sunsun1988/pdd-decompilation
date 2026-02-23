package com.xunmeng.pinduoduo.mall.holder;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class di {
    private final Map<Integer, bb> d = new HashMap();

    public void a(int i, bb bbVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, Integer.valueOf(i), bbVar);
    }

    public void b(boolean z) {
        for (Map.Entry<Integer, bb> entry : this.d.entrySet()) {
            bb value = entry.getValue();
            if (value != null) {
                value.d(z);
            }
        }
    }

    public void c() {
        this.d.clear();
    }
}
