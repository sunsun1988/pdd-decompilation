package com.xunmeng.pinduoduo.util;

import java.util.Collection;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ac {
    public static boolean a(Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static <V> boolean b(V[] vArr) {
        if (vArr != null && vArr.length != 0) {
            return false;
        }
        return true;
    }

    public static boolean c(Map map) {
        if (map != null && !map.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean d(CharSequence charSequence) {
        if (charSequence != null && com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) != 0) {
            return false;
        }
        return true;
    }
}
