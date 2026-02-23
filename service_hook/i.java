package com.xunmeng.pinduoduo.service_hook;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class i implements InvocationHandler {
    private Object b;

    protected abstract d a(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Class<?> cls;
        if (method == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074P9", "0");
            return null;
        }
        d a2 = a(this.b, obj, method, objArr);
        if (a2 != null && a2.a() && SystemServiceHooker.isHookEnable()) {
            g.a(method);
            Logger.logD(SystemServiceHooker.TAG, "ServiceInvocationHandler hook method " + method.getName() + " args " + SystemServiceHooker.arrayToString(objArr) + " ret " + method.getReturnType(), "0");
            return a2.c();
        }
        try {
            Object invoke = method.invoke(this.b, objArr);
            if (!com.aimi.android.common.build.a.Y()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ServiceInvocationHandler unhook method ");
                sb.append(method.getName());
                sb.append(" args ");
                sb.append(SystemServiceHooker.arrayToString(objArr));
                sb.append(" value ");
                sb.append(invoke);
                sb.append(" value_cls:");
                if (invoke != null) {
                    cls = invoke.getClass();
                } else {
                    cls = null;
                }
                sb.append(cls);
                sb.append(" ret ");
                sb.append(method.getReturnType());
                sb.append(" isHookEnable:");
                sb.append(SystemServiceHooker.isHookEnable());
                Logger.logD(SystemServiceHooker.TAG, sb.toString(), "0");
                Logger.e(SystemServiceHooker.TAG, new Throwable());
            }
            return invoke;
        } catch (Throwable th) {
            Logger.logE(SystemServiceHooker.TAG, "ServiceInvocationHandler invoke " + method.getName() + " fail." + Log.getStackTraceString(th), "0");
            return null;
        }
    }

    public void e(Object obj) {
        this.b = obj;
    }
}
