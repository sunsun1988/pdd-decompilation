package com.xunmeng.pinduoduo.volantis;

import com.xunmeng.app_upgrade.c;
import com.xunmeng.app_upgrade.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public final class b {
    private d h;
    private Map<Integer, com.xunmeng.pinduoduo.common_upgrade.e.a> i = new HashMap();
    private com.xunmeng.pinduoduo.common_upgrade.d.a.a j;

    public b a(d dVar, com.xunmeng.app_upgrade.a aVar, c cVar) {
        return b(dVar, aVar, null, cVar);
    }

    public b b(d dVar, com.xunmeng.app_upgrade.a aVar, com.xunmeng.app_upgrade.b bVar, c cVar) {
        this.h = dVar;
        if (dVar != null) {
            dVar.a(aVar);
            dVar.i(bVar);
            dVar.j(cVar);
        }
        return this;
    }

    public b e(Integer num, com.xunmeng.pinduoduo.common_upgrade.e.a aVar, com.xunmeng.pinduoduo.common_upgrade.c cVar, com.xunmeng.pinduoduo.common_upgrade.d.a.a aVar2) {
        if (aVar != null) {
            l.I(this.i, num, aVar);
            aVar.t(cVar);
            aVar.u(aVar2);
        }
        return this;
    }

    public b d(com.xunmeng.pinduoduo.common_upgrade.d.a.a aVar) {
        this.j = aVar;
        return this;
    }

    public d c() {
        return this.h;
    }

    public com.xunmeng.pinduoduo.common_upgrade.d.a.a f() {
        return this.j;
    }

    public Map<Integer, com.xunmeng.pinduoduo.common_upgrade.e.a> g() {
        return this.i;
    }
}
