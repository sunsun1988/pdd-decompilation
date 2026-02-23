package com.xunmeng.pinduoduo.shake.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static boolean a() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_operation_enable_shake_5110", true);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_operation_enable_ack_shake_5140", true);
    }

    public static boolean c() {
        return h.g(AbTest.instance().getExpValue("ab_operation_preload_after_startup_6900", "false"));
    }
}
