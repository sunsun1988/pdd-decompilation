package com.xunmeng.pinduoduo.meepo.core.g;

import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static String a(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getReturnType().getCanonicalName());
        sb.append("#");
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        sb.append("#");
        for (Class<?> cls : parameterTypes) {
            sb.append(cls.getCanonicalName());
            sb.append("&");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}
