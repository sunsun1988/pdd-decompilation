package com.xunmeng.pinduoduo.mall.c;

import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static <T> T a(List<T> list, int i) {
        if (list == null) {
            return null;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        if (i < 0 || i >= u) {
            return null;
        }
        return (T) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    public static boolean b(Collection collection) {
        if (collection != null && collection.size() > 0) {
            return false;
        }
        return true;
    }
}
