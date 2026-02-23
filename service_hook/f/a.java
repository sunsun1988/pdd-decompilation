package com.xunmeng.pinduoduo.service_hook.f;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.c;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements c.a {
    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public com.xunmeng.pinduoduo.service_hook.d a(String str, String str2, com.xunmeng.pinduoduo.service_hook.d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        com.xunmeng.pinduoduo.service_hook.d dVar2 = new com.xunmeng.pinduoduo.service_hook.d();
        if (method == null) {
            return dVar2;
        }
        Logger.logI(SystemServiceHooker.TAG, "PhoneSubInfoInvocationHandler invoke " + method.getName() + " args " + SystemServiceHooker.arrayToString(objArr), "0");
        String name = method.getName();
        char c = 65535;
        if (l.i(name) == -17940360 && l.R(name, "getSubscriberIdForSubscriber")) {
            c = 0;
        }
        if (c == 0 && !com.xunmeng.pinduoduo.service_hook.e.d()) {
            dVar2.b(true);
            dVar2.d(com.pushsdk.a.d);
        }
        return dVar2;
    }
}
