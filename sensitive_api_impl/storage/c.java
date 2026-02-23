package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Boolean t;
    private static Boolean u;
    private static Boolean v;

    public static boolean a() {
        if (!com.xunmeng.pinduoduo.e.e.a("ab_sa_disable_delete_external_file_aop_5860", false, true) && !Boolean.parseBoolean(com.xunmeng.pinduoduo.e.i.b("ab_sa_disable_delete_external_file__aop_6750", "false"))) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        if (!com.xunmeng.pinduoduo.e.e.a("ab_sa_disable_delete_external_file_5860", false, true) && !Boolean.parseBoolean(com.xunmeng.pinduoduo.e.i.b("ab_sa_disable_delete_external_file_6750", "false"))) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.e.e.a("sa_enable_delete_file_report_backup_5900", true, true);
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.e.e.a("ab_enable_report_delete_external_file_5981", true, true);
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.e.e.a("ab_enable_report_delete_media_file_2_rhino_5860", true, true);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.e.e.a("ab_sa_enable_report_aop_delete_file_5870", false, true);
    }

    public static boolean g() {
        return com.xunmeng.pinduoduo.e.e.a("ab_sa_enable_report_native_delete_file_5981", false, true);
    }

    public static boolean h() {
        return com.xunmeng.pinduoduo.e.e.a("sa_report_cr_delete_others_5940", false, true);
    }

    public static boolean i() {
        return com.xunmeng.pinduoduo.e.e.a("sa_enable_intercept_delete_uri_white_list_strategy_5940", true, true);
    }

    public static boolean j() {
        return com.xunmeng.pinduoduo.e.e.a("sa_enable_report_delete_uri_in_white_list_5940", false, true);
    }

    public static boolean k() {
        return com.xunmeng.pinduoduo.e.e.a("sa_intercept_delete_contacts_by_cr_5930", true, true);
    }

    public static boolean l() {
        return com.xunmeng.pinduoduo.e.e.a("sa_intercept_delete_external_storage_by_cr_5930", true, true);
    }

    public static boolean m() {
        return com.xunmeng.pinduoduo.e.e.a("sa_report_native_delete_in_white_list_5981", false, true);
    }

    public static boolean n() {
        return com.xunmeng.pinduoduo.e.e.a("sa_intercept_delete_media_file_by_cr_5930", true, true);
    }

    public static boolean o() {
        return com.xunmeng.pinduoduo.e.e.a("sa_collect_uri_usage_5940", false, true);
    }

    public static boolean p() {
        if (!com.xunmeng.pinduoduo.e.e.c("sa_perm_control_with_scene_storage_6540", false) && com.aimi.android.common.build.a.Y()) {
            return false;
        }
        return true;
    }

    public static boolean q() {
        if (t == null) {
            t = Boolean.valueOf(Boolean.parseBoolean(com.xunmeng.pinduoduo.e.i.b("sa_report_empty_cursor_6700", "true")));
        }
        return t.booleanValue();
    }

    public static boolean r() {
        if (u == null) {
            u = Boolean.valueOf(Boolean.parseBoolean(com.xunmeng.pinduoduo.e.i.b("sa_retry_empty_cursor_6700", "false")));
        }
        return u.booleanValue();
    }

    public static boolean s() {
        if (v == null) {
            boolean z = false;
            v = Boolean.valueOf((AbTest.isTrue("ab_sa_use_content_uri_6940", false) || !com.aimi.android.common.build.a.Y()) ? true : true);
        }
        return v.booleanValue();
    }
}
