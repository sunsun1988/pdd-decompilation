package com.xunmeng.pinduoduo.util_home_activity;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Boolean h;
    private static Boolean i;

    public static boolean a() {
        if (h == null) {
            h = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.a("app_home_activity_collect_main_thread_5830", false, true));
        }
        return p.g(h);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.e.e.a("ab_app_home_activity_cold_start_fps_monitor_5900", false, true);
    }

    public static boolean c() {
        if (i == null) {
            i = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_home_activity_update_web_fragment_props_62800", false));
        }
        return p.g(i);
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.e.e.c("ab_app_home_activity_tab_expired_6300", true);
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.e.e.c("ab_app_home_activity_report_bundle_size_63500", false);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.e.e.c("ab_app_home_activity_refresh_current_Tab_skin_63600", false);
    }

    public static boolean g() {
        return AbTest.instance().isFlowControl("ab_home_activity_null_fragment_switch_6440", false);
    }
}
