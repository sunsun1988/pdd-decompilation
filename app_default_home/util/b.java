package com.xunmeng.pinduoduo.app_default_home.util;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static Boolean A;
    private static Boolean B;
    private static Boolean C;
    private static String D;
    private static Boolean E;
    private static Boolean F;
    private static Boolean G;
    private static Boolean H;
    private static Boolean I;
    private static Boolean J;
    private static Boolean K;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7269a;
    private static Boolean v;
    private static Boolean w;
    private static Boolean x;
    private static Boolean y;
    private static Boolean z;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3716);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_click_to_top_refresh_opt_6610", false);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3717);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (v == null) {
            v = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_fold_subsidy_refresh_6670", true));
        }
        return p.g(v);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3718);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (w == null) {
            w = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_support_5_quick_icon_6680", true));
        }
        return p.g(w);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3720);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_maicai_almighty_refresh_6700", false);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3721);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.aimi.android.common.build.a.q && AbTest.isTrue("ab_home_reactivate_plugin_6750", false);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3722);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (y == null) {
            y = Boolean.valueOf(AbTest.isTrue("ab_home_part_refresh_opt_6720", false));
        }
        return p.g(y);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3723);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (z == null) {
            z = Boolean.valueOf(AbTest.isTrue("ab_home_goods_back_tag_link_6760", false));
        }
        return p.g(z);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3724);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (A == null) {
            A = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_insert_similar_lego_6760", false));
        }
        return p.g(A);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3725);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (B == null) {
            B = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("exp_home_10icon_layout_preload_6770", false));
        }
        return p.g(B);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3726);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (C == null) {
            C = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_add_start_report_6790", true));
        }
        return p.g(C);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3727);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (D == null) {
            String b = com.xunmeng.pinduoduo.e.i.b("exp_home_goods_xml_preload_6810", com.pushsdk.a.d);
            D = b;
            if (!TextUtils.isEmpty(b)) {
                com.xunmeng.pinduoduo.q.b.a().o("goods_xml_cache", D);
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", D);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3728);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (E == null) {
            E = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_goods_coupon_info_6810", false));
        }
        return p.g(E);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3729);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (F == null) {
            F = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_pre_header_some_view_68400", false));
        }
        return p.g(F);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3730);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (G == null) {
            G = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_price_expr_at_need_6840", true));
        }
        return p.g(G);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3731);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (H == null) {
            H = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_goods_coupon_tag_update_6850", false));
        }
        return p.g(H);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3732);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (I == null) {
            I = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_goods_rank_banner_7000", false));
        }
        return p.g(I);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3733);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_goods_top_on_pull_6930", false);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3734);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (J == null) {
            J = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_part_refresh_6990", false));
        }
        return p.g(J);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3735);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (K == null) {
            K = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_set_remove_duplicate_7000", false));
        }
        return p.g(K);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7269a, true, 3736);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.e.i.a("ab_home_allow_elder_mode_show_fresh_70000", false);
    }
}
