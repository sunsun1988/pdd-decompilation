package com.xunmeng.pinduoduo.apm.risk.a;

import android.util.Pair;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements InvocationHandler {
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().equals("open")) {
            if (objArr.length != 1 || !(objArr[0] instanceof Throwable)) {
                return null;
            }
            com.xunmeng.pinduoduo.apm.risk.b.b.d(com.xunmeng.pinduoduo.apm.common.utils.b.e(com.xunmeng.pinduoduo.apm.risk.b.b.b((Throwable) objArr[0])), new Pair(Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
        }
        if (!method.getName().equals("close") || objArr.length != 1 || !(objArr[0] instanceof Throwable)) {
            return null;
        }
        com.xunmeng.pinduoduo.apm.risk.b.b.e(com.xunmeng.pinduoduo.apm.common.utils.b.e(com.xunmeng.pinduoduo.apm.risk.b.b.b((Throwable) objArr[0])));
        return null;
    }
}
