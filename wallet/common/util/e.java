package com.xunmeng.pinduoduo.wallet.common.util;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private interface b {
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Class<?> returnType = method.getReturnType();
            if (returnType.equals(Integer.TYPE)) {
                return 0;
            }
            if (returnType.equals(Long.TYPE)) {
                return 0L;
            }
            if (returnType.equals(Double.TYPE)) {
                return Double.valueOf(0.0d);
            }
            if (returnType.equals(Float.TYPE)) {
                return Float.valueOf(0.0f);
            }
            if (returnType.equals(Short.TYPE) || returnType.equals(Byte.TYPE) || returnType.equals(Character.TYPE)) {
                return 0;
            }
            if (returnType.equals(Boolean.TYPE)) {
                return false;
            }
            return null;
        }

        private a() {
        }
    }

    public static <T> T a(Class<T> cls) {
        if (!cls.isInterface()) {
            Logger.logE("DDPay.DummyHelper", com.xunmeng.pinduoduo.aop_defensor.h.h("the class(%s) is not a interface", cls), "0");
            return null;
        }
        try {
            T t = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls, b.class}, new a());
            Logger.logI("DDPay.DummyHelper", String.format("dummy instance(%s) for class(%s)", t, cls), "0");
            return t;
        } catch (Throwable th) {
            Logger.logE("DDPay.DummyHelper", Log.getStackTraceString(th), "0");
            return null;
        }
    }
}
