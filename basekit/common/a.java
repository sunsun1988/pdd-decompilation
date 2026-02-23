package com.xunmeng.pinduoduo.basekit.common;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static Boolean b;

    public static boolean a() {
        if (b == null) {
            b = Boolean.valueOf(e.c("ab_secure_cmd_so_6810", false));
        }
        return p.g(b);
    }
}
