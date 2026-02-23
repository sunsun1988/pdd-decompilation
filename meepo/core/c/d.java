package com.xunmeng.pinduoduo.meepo.core.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements c {

    /* renamed from: a  reason: collision with root package name */
    protected Map<Class, b> f18128a = new ConcurrentHashMap();

    @Override // com.xunmeng.pinduoduo.meepo.core.c.c
    public <T extends b> T b(Class<T> cls) {
        T t;
        if (cls == null || (t = (T) l.h(this.f18128a, cls)) == null) {
            return null;
        }
        return t;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.c.c
    public <T extends b> void c(Class<T> cls, T t) {
        if (cls != null && t != null) {
            l.I(this.f18128a, cls, t);
        }
    }
}
