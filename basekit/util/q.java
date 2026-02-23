package com.xunmeng.pinduoduo.basekit.util;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class q {
    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static int b(Object obj) {
        if (obj != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.q(obj);
        }
        return 0;
    }

    public static boolean f(Object obj) {
        if (obj == null) {
            return true;
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj != null) {
            return true;
        }
        return false;
    }

    public static int c(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static String d(Object obj) {
        return String.valueOf(obj);
    }

    public static <T> T e(T t) {
        t.getClass();
        return t;
    }
}
