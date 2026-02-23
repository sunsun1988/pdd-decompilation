package com.xunmeng.pinduoduo.popup.p.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    protected Map<String, b> f19456a = new HashMap();

    public void b(String str) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074um\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.q(this)), str);
        if (!e(str)) {
            l.I(this.f19456a, str, new b(str, System.currentTimeMillis()));
        }
    }

    public Collection<b> c() {
        return this.f19456a.values();
    }

    public b d(String str) {
        return (b) l.h(this.f19456a, str);
    }

    public boolean e(String str) {
        return this.f19456a.containsKey(str);
    }

    @Override // 
    /* renamed from: f */
    public c clone() {
        c cVar = new c();
        cVar.f19456a = new HashMap(this.f19456a);
        return cVar;
    }
}
