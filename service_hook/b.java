package com.xunmeng.pinduoduo.service_hook;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static boolean b() {
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            return true;
        }
        if (com.xunmeng.pinduoduo.e.e.c("ab_disable_get_wifi_info_on_bg_6540", true) && e.e()) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() && !com.xunmeng.pinduoduo.e.e.a("ab_disable_recover_listen_on_app_front_5670", false, true)) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() && !com.xunmeng.pinduoduo.e.e.a("ab_hook_clipboard_manager_5830", false, true)) {
            return false;
        }
        return true;
    }

    public static boolean e() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() && !com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.e.i.b("ab_hook_enable_report_intercept_683", "true"))) {
            return false;
        }
        return true;
    }

    public static boolean a() {
        return true;
    }
}
