package com.xunmeng.pinduoduo.arch.foundation.b;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    public static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static <T> T d(T t, T t2) {
        if (t == null) {
            return t2;
        }
        return t;
    }

    public static int e(Object obj) {
        if (obj != null) {
            return l.q(obj);
        }
        return 0;
    }

    public static <T> T a(T t) {
        t.getClass();
        return t;
    }
}
