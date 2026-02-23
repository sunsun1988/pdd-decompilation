package com.xunmeng.pinduoduo.app_default_home.util;

import android.os.Build;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static Boolean A;
    private static Boolean B;
    private static Boolean C;
    private static Boolean D;
    private static Boolean E;
    private static Boolean F;
    private static Boolean G;
    private static Boolean s;
    private static Boolean t;
    private static Boolean u;
    private static Boolean v;
    private static Boolean w;
    private static Boolean x;
    private static Boolean y;
    private static Boolean z;

    private static boolean H() {
        if (E == null) {
            boolean z2 = false;
            E = Boolean.valueOf((Build.VERSION.SDK_INT >= 24 || com.xunmeng.pinduoduo.e.i.a("ab_home_ignore_version_restriction_6740", false)) ? true : true);
        }
        return p.g(E);
    }

    public static boolean a() {
        if (s == null) {
            s = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_home_not_lifecycle_observer_63700", false));
        }
        return p.g(s);
    }

    public static boolean c() {
        if (t == null) {
            boolean z2 = false;
            t = Boolean.valueOf((com.xunmeng.pinduoduo.apollo.a.l().s("app_default_home_failed_remove_lego_ab_5360", false) || NewAppConfig.debuggable()) ? true : true);
        }
        return p.g(t);
    }

    public static boolean d() {
        if (u == null) {
            boolean z2 = false;
            u = Boolean.valueOf((com.xunmeng.pinduoduo.e.e.a("ab_app_default_home_lego_image_preload_5610", false, true) || NewAppConfig.debuggable()) ? true : true);
        }
        return p.g(u);
    }

    public static boolean e() {
        if (v == null) {
            v = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.a("ab_app_default_home_arec_insert_card_5870", false, true));
        }
        return p.g(v);
    }

    public static boolean f() {
        if (w == null) {
            w = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.a("app_home_remove_privacy_start_5830", true, true));
        }
        return p.g(w);
    }

    public static boolean h() {
        if (x == null) {
            x = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.a("ab_app_default_home_report_lego_bind_time_5940", false, true));
        }
        return p.g(x);
    }

    public static boolean j() {
        if (y == null) {
            y = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_default_home_enable_staggered_61700", false));
        }
        return p.g(y);
    }

    public static boolean k() {
        if (z == null) {
            z = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_default_home_show_dy_template_62300", false));
        }
        return p.g(z);
    }

    public static Boolean l() {
        if (A == null) {
            A = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_default_home_picture_quality_enhance_62900", false));
        }
        return A;
    }

    public static Boolean m() {
        if (B == null) {
            B = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_default_home_dynamic_report_63200", false));
        }
        return B;
    }

    public static boolean n() {
        if (C == null) {
            C = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_home_request_params_preload_6350", false));
        }
        return p.g(C);
    }

    public static boolean o() {
        if (D == null) {
            boolean z2 = true;
            D = Boolean.valueOf((H() && !com.aimi.android.common.build.a.q && p() && com.xunmeng.pinduoduo.e.e.c("ab_home_10_icon_collapse_6570", true)) ? false : false);
        }
        return p.g(D);
    }

    public static boolean p() {
        if (F == null) {
            F = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_home_quick_entrance_opt_6570", true));
        }
        return p.g(F);
    }

    public static boolean q() {
        return com.xunmeng.pinduoduo.e.e.c("ab_home_rec3_v3_list_refer_sn_6610", false);
    }

    public static boolean r() {
        if (G == null) {
            G = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_import_ab_listener_6900", false));
        }
        return p.g(G);
    }

    public static boolean b() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_default_home_downgrade_request_5140", true) && NetworkDowngradeManager.e().h()) {
            return true;
        }
        return false;
    }

    public static boolean g() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_default_home_report_head_module_5860", false);
    }

    public static boolean i() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_default_home_report_empty_list_5950", true);
    }
}
