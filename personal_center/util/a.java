package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19204a;
    private static Boolean s;
    private static Boolean t;
    private static Boolean u;
    private static Boolean v;
    private static Boolean w;
    private static Boolean x;
    private static Boolean y;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22617);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_personal_fix_dy_banner_6590", false);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22621);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (s == null) {
            s = Boolean.valueOf(AbTest.isTrue("ab_personal_add_icon_track_info_6610", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(s);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22623);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_hide_pxq_enter_6610", true);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22624);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_ten_icon_fold_6610", false);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22625);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_pressed_alpha_6610", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22626);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_hide_recommend_bar_6620", true);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22627);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_compact_layout_6680", false);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22628);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_coupon_tip_6680", false);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22629);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (t == null) {
            t = Boolean.valueOf(AbTest.isTrue("ab_personal_ten_icon_track_cache_6750", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(t);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22630);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_comment_tip_fix_6950", true);
    }

    public static Boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22632);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        if (u == null) {
            u = Boolean.valueOf(AbTest.isTrue("ab_personal_revision_6820", false));
        }
        return u;
    }

    public static Boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22636);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        if (v == null) {
            v = Boolean.valueOf(AbTest.isTrue("ab_personal_application_async_6950", false));
        }
        return v;
    }

    public static Boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22637);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        if (w == null) {
            w = Boolean.valueOf(AbTest.isTrue("ab_personal_report_svr_time_6950", true));
        }
        return w;
    }

    public static Boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22642);
        if (c.f1422a) {
            return (Boolean) c.b;
        }
        if (x == null) {
            x = Boolean.valueOf(AbTest.isTrue("exp_personal_modify_discard_6970", false));
        }
        return x;
    }

    public static boolean p() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22643);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (y == null) {
            if (!com.aimi.android.common.build.a.q && AbTest.isTrue("ab_personal_top_card_dy_template_6960", true)) {
                z = true;
            }
            y = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(y);
    }

    public static String q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22645);
        if (c.f1422a) {
            return (String) c.b;
        }
        return AbTest.getStringValue("ab_personal_show_load_more_goods_69700", "0");
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19204a, true, 22648);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_personal_register_token_changed_msg_70100", false);
    }
}
