package com.xunmeng.pinduoduo.meepo.core.f;

import com.xunmeng.pinduoduo.meepo.core.base.k;
import com.xunmeng.pinduoduo.meepo.core.f.c;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements c {
    @Override // com.xunmeng.pinduoduo.meepo.core.f.c
    public Object a(k kVar, Method method, Object[] objArr, c.a aVar) {
        try {
            return method.invoke(kVar, objArr);
        } catch (Exception e) {
            if (aVar != null) {
                aVar.b(kVar, e);
                return null;
            }
            return null;
        }
    }
}
