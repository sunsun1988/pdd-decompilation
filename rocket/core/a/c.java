package com.xunmeng.pinduoduo.rocket.core.a;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
