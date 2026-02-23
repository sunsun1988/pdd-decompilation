package com.xunmeng.pinduoduo.secure;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    private static Boolean b;

    public static boolean a() {
        if (b == null) {
            b = Boolean.valueOf(AbTest.isTrue("ab_secure_logic_dm_6750", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(b);
    }
}
