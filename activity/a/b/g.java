package com.xunmeng.pinduoduo.activity.a.b;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    private static Method d;
    private static Method e;

    private static Method f() throws NoSuchMethodException {
        if (e == null) {
            e = Class.class.getMethod("getDeclaredMethod", String.class, Class[].class);
        }
        return e;
    }

    private static Method g() throws NoSuchMethodException {
        if (d == null) {
            d = Class.class.getMethod("getDeclaredField", String.class);
        }
        return d;
    }

    public static Field a(String str, String str2) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, ClassNotFoundException {
        return b(Class.forName(str), str2);
    }

    public static Field b(Class cls, String str) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Field field = (Field) g().invoke(cls, str);
        field.setAccessible(true);
        return field;
    }

    public static Method c(Class cls, String str, Class<?>... clsArr) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        return (Method) f().invoke(cls, str, clsArr);
    }
}
