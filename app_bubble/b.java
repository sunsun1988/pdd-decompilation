package com.xunmeng.pinduoduo.app_bubble;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static Boolean d;

    public static boolean a() {
        return AbTest.isTrue("bubble_enable_title_loop_6840", true);
    }

    public static boolean b() {
        return AbTest.isTrue("bubble_enable_fix_switch_two_many_children_6900", true);
    }

    public static boolean c() {
        if (d == null) {
            d = Boolean.valueOf(AbTest.isTrue("exp_bubble_new_layout_6960", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(d);
    }
}
