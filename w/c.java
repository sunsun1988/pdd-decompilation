package com.xunmeng.pinduoduo.w;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static volatile c e;
    private boolean f = false;

    /* renamed from: a  reason: collision with root package name */
    public String f25259a = com.pushsdk.a.d;

    private boolean g(Class cls) {
        if (cls == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073hd", "0");
            return false;
        } else if (!cls.isInterface()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073he", "0");
            return false;
        } else if (cls.getInterfaces().length > 0) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073hf", "0");
            return false;
        } else {
            return true;
        }
    }

    public static c b() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    public void c(boolean z) {
        Logger.logI("DaoProxy", "setDebugCatch " + z, "0");
        this.f = z;
    }

    private c() {
    }

    public <T> T d(Class<T> cls, String str, boolean z, boolean z2) {
        final String d = d.b().d(cls, str, z);
        final Object c = d.b().c(cls, str, z, z2);
        if (c == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073ha", "0");
            return null;
        } else if (!g(cls)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073hc", "0");
            return null;
        } else {
            return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.xunmeng.pinduoduo.w.c.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    try {
                        return method.invoke(c, objArr);
                    } catch (Exception e2) {
                        Throwable cause = e2.getCause();
                        HashMap hashMap = new HashMap();
                        if (cause == null) {
                            hashMap.put("stack_trace", Log.getStackTraceString(e2));
                        } else {
                            String name = cause.getClass().getName();
                            if (c.this.f25259a.equals(name)) {
                                return null;
                            }
                            if (cause instanceof SQLiteDatabaseCorruptException) {
                                Logger.logI("DaoProxy", "db is marked " + d, "0");
                                e.a().c(d);
                            }
                            c.this.f25259a = name;
                            hashMap.put("cause_trace", Log.getStackTraceString(cause));
                            hashMap.put("cause_type", name);
                            hashMap.put("cause_dao", c.getClass().getName());
                        }
                        ITracker.error().e(30047).d(10001).f("exception catched in android_db ").g(hashMap).l();
                        return null;
                    }
                }
            });
        }
    }
}
