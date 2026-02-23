package com.xunmeng.pinduoduo.meepo.core.event.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.UndeclaredThrowableException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static Object a(InvocationHandler invocationHandler, Object obj, Method method) {
        return b(invocationHandler, obj, method, null);
    }

    public static Method c(Class<? extends c> cls, String str) {
        return d(cls, str, null);
    }

    public static Method d(Class<? extends c> cls, String str, Class[] clsArr) {
        try {
            if (clsArr == null) {
                return cls.getMethod(str, new Class[0]);
            }
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            Logger.e("Uno.EventProxyUtil", "methodInit: error is ", e);
            throw new NoSuchMethodError(e.getMessage());
        }
    }

    public static Object b(InvocationHandler invocationHandler, Object obj, Method method, Object[] objArr) {
        try {
            return invocationHandler.invoke(obj, method, objArr);
        } catch (Throwable th) {
            Logger.e("Uno.EventProxyUtil", "invoke: error is ", th);
            throw new UndeclaredThrowableException(th);
        }
    }
}
