package com.xunmeng.pinduoduo.app_dynamic_view.e;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static Boolean b;

    public static boolean a() {
        if (b == null) {
            b = Boolean.valueOf(AbTest.instance().isFlowControl("ab_dynamic_view_enable_get_idx_6580", true));
        }
        return p.g(b);
    }
}
