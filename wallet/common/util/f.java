package com.xunmeng.pinduoduo.wallet.common.util;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    public static <T> T a(List<T> list, int i) {
        if (list != null && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return (T) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        }
        return null;
    }
}
