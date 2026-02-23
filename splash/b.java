package com.xunmeng.pinduoduo.splash;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static boolean e = com.xunmeng.pinduoduo.e.e.c("ab_app_hot_start_splash_show", false);
    private static Boolean f = null;

    public static boolean b() {
        return com.xunmeng.pinduoduo.e.e.c("ab_app_splash_new_freq_rule_6610", true);
    }

    public static boolean c() {
        if (f == null) {
            f = Boolean.valueOf(i.a("ab_splash_area_click_6760", true));
        }
        return p.g(f);
    }

    public static boolean d() {
        return i.a("ab_splash_show_splash_6890", true);
    }

    public static boolean a() {
        return e;
    }
}
