package com.xunmeng.pinduoduo.effect.e_component.f;

import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements a {
    private d g;
    private final Map<String, d> f = new HashMap();
    private final Set<e> h = new HashSet();

    @Override // com.xunmeng.pinduoduo.effect.e_component.f.a
    public void b(String str) {
        synchronized (this.f) {
            d dVar = (d) l.h(this.f, str);
            if (dVar == null) {
                dVar = new d();
                l.I(this.f, str, dVar);
            }
            this.g = dVar;
            dVar.b(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.f.a
    public String c() {
        d dVar = this.g;
        if (dVar != null) {
            return dVar.c();
        }
        return EBizType.UNKNOWN_BIZCODE;
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.f.a
    public void d(e eVar) {
        d dVar = this.g;
        if (dVar != null) {
            synchronized (this.h) {
                if (!this.h.isEmpty()) {
                    for (e eVar2 : this.h) {
                        dVar.d(eVar2);
                    }
                }
            }
            dVar.d(eVar);
            return;
        }
        synchronized (this.h) {
            this.h.add(eVar);
        }
    }

    static {
        b.b();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.f.a
    public void e(String str, e eVar) {
        b.a(this, str, eVar);
    }
}
