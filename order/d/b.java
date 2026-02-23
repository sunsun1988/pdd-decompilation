package com.xunmeng.pinduoduo.order.d;

import com.xunmeng.core.ab.api.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.order.utils.z;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private int f18723a;
    private WeakReference<com.xunmeng.pinduoduo.order.a.a> b;

    @Override // com.xunmeng.core.ab.api.b
    public void c() {
        com.xunmeng.pinduoduo.order.a.a aVar = this.b.get();
        if (aVar != null) {
            Logger.logI("OrderAbListener", "onAbChanged type:" + this.f18723a, "0");
            int i = this.f18723a;
            if (i == 1) {
                if (!com.xunmeng.pinduoduo.order.utils.c.s()) {
                    z.n(new HashMap(), z.i, "order banner ab change");
                    aVar.L();
                }
            } else if (i == 2) {
                if (com.xunmeng.pinduoduo.order.utils.c.v()) {
                    z.n(new HashMap(), z.h, "order lego ab change");
                    aVar.W();
                }
            } else if (i == 3 && !com.xunmeng.pinduoduo.order.utils.c.F()) {
                z.n(new HashMap(), z.j, "order notice lego ab change");
                aVar.Z();
            }
        }
    }

    public b(com.xunmeng.pinduoduo.order.a.a aVar, int i) {
        this.b = new WeakReference<>(aVar);
        this.f18723a = i;
    }
}
