package com.xunmeng.pinduoduo.event.b;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.xunmeng.pinduoduo.event.b.a.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                String name = method.getReturnType().getName();
                name.hashCode();
                char c = 65535;
                switch (name.hashCode()) {
                    case -1325958191:
                        if (name.equals("double")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 104431:
                        if (name.equals("int")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3039496:
                        if (name.equals("byte")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3052374:
                        if (name.equals("char")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 3327612:
                        if (name.equals("long")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 64711720:
                        if (name.equals("boolean")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 97526364:
                        if (name.equals("float")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 109413500:
                        if (name.equals("short")) {
                            c = 7;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return Double.valueOf(0.0d);
                    case 1:
                        return 0;
                    case 2:
                        return (byte) 0;
                    case 3:
                        return (char) 0;
                    case 4:
                        return 0L;
                    case 5:
                        return false;
                    case 6:
                        return Float.valueOf(0.0f);
                    case 7:
                        return (short) 0;
                    default:
                        return null;
                }
            }
        });
    }
}
