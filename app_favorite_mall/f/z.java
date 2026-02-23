package com.xunmeng.pinduoduo.app_favorite_mall.f;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z {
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
}
