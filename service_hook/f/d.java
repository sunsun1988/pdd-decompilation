package com.xunmeng.pinduoduo.service_hook.f;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.c;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements c.a {
    private boolean b;

    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public com.xunmeng.pinduoduo.service_hook.d a(String str, String str2, com.xunmeng.pinduoduo.service_hook.d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        com.xunmeng.pinduoduo.service_hook.d dVar2 = new com.xunmeng.pinduoduo.service_hook.d();
        if (method == null) {
            return dVar2;
        }
        Logger.logI(SystemServiceHooker.TAG, "TelephonyRegistryInvocationHandler invoke " + method.getName() + " args " + SystemServiceHooker.arrayToString(objArr), "0");
        if (!this.b) {
            return dVar2;
        }
        if (l.S("listenForSubscriber", method.getName()) && this.b && com.xunmeng.pinduoduo.service_hook.e.a()) {
            dVar2.b(true);
            dVar2.d(null);
        }
        return dVar2;
    }

    public d(boolean z) {
        this.b = z;
    }
}
