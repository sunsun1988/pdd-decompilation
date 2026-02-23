package com.xunmeng.pinduoduo.order.utils;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static boolean E() {
        return AbTest.isTrue("ab_order_comment_lego_6930", true);
    }

    public static boolean F() {
        return AbTest.isTrue("ab_order_top_notice_6960", true);
    }

    public static void G(com.xunmeng.core.ab.api.d dVar) {
        AbTest.registerKeyChangeListener("ab_order_top_notice_6960", true, dVar);
    }

    public static void H(com.xunmeng.core.ab.api.d dVar) {
        AbTest.unregisterKeyChangeListener("ab_order_top_notice_6960", dVar);
    }

    public static boolean I() {
        return AbTest.isTrue("ab_order_tags_image_6970", true);
    }

    public static boolean J() {
        return AbTest.isTrue("ab_order_lego_view_new_6990", false);
    }

    public static String K() {
        return AbTest.getStringValue("pdd_order_list_empty_header_style_7010", "0");
    }

    public static void t(com.xunmeng.core.ab.api.d dVar) {
        AbTest.registerKeyChangeListener("ab_order_move_banner_6820", true, dVar);
    }

    public static void u(com.xunmeng.core.ab.api.d dVar) {
        AbTest.unregisterKeyChangeListener("ab_order_move_banner_6820", dVar);
    }

    public static void w(com.xunmeng.core.ab.api.d dVar) {
        AbTest.registerKeyChangeListener("ab_order_hide_lego_6910", true, dVar);
    }

    public static void x(com.xunmeng.core.ab.api.d dVar) {
        AbTest.unregisterKeyChangeListener("ab_order_hide_lego_6910", dVar);
    }

    public static boolean A() {
        return AbTest.instance().getGrayValue("ab_order_pay_check_tab_6850", true);
    }

    public static boolean B() {
        return AbTest.instance().getGrayValue("ab_order_free_group_recommend_6890", true);
    }

    public static boolean C() {
        return AbTest.instance().getGrayValue("ab_order_screen_shot_share_6910", false);
    }

    public static boolean D() {
        return AbTest.instance().getGrayValue("ab_order_tags_image_6920", true);
    }

    public static boolean a() {
        return AbTest.instance().getGrayValue("ab_order_left_components_6850", true);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_order_review_cash_show_6550", true);
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_order_strengthen_coupon_show_6570", true);
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_order_express_hint_show_6580", true);
    }

    public static boolean e() {
        return AbTest.instance().getGrayValue("ab_order_confirm_order_pay_after_use_6610", true);
    }

    public static boolean f() {
        return AbTest.instance().getGrayValue("ab_order_fingerprint_6620", false);
    }

    public static boolean g() {
        return AbTest.instance().getGrayValue("ab_order_often_buy_pos_6660", true);
    }

    public static boolean h() {
        return AbTest.instance().getGrayValue("ab_order_bubble_left_safe_margin_6690", true);
    }

    public static boolean i() {
        return AbTest.instance().getGrayValue("ab_order_holder_bottom_lego_6720", true);
    }

    public static boolean j() {
        return AbTest.instance().getGrayValue("ab_order_bank_reduction_6730", true);
    }

    public static boolean k() {
        return AbTest.instance().getGrayValue("ab_order_UnpaidBenefit_6750", true);
    }

    public static boolean l() {
        return AbTest.instance().getGrayValue("ab_order_add_scroll_y_track_6760", true);
    }

    public static boolean m() {
        return AbTest.instance().getGrayValue("ab_order_coupon_lego_6760", true);
    }

    public static boolean n() {
        return AbTest.instance().getGrayValue("ab_order_back_refresh_lego_6760", true);
    }

    public static boolean o() {
        return AbTest.instance().getGrayValue("ab_order_back_express_report_6780", false);
    }

    public static boolean p() {
        return AbTest.instance().getGrayValue("ab_order_close_lego_6800", true);
    }

    public static boolean q() {
        return AbTest.instance().getGrayValue("ab_order_init_optimize_6800", false);
    }

    public static boolean r() {
        return AbTest.instance().getGrayValue("ab_order_unpaid_lego3_6810", true);
    }

    public static boolean s() {
        return AbTest.instance().getGrayValue("ab_order_move_banner_6820", true);
    }

    public static boolean v() {
        return AbTest.instance().getGrayValue("ab_order_hide_lego_6910", false);
    }

    public static boolean y() {
        return AbTest.instance().getGrayValue("ab_order_tab_element_delay_6840", true);
    }

    public static boolean z() {
        return AbTest.instance().getGrayValue("ab_order_group_url_add_param_6850", true);
    }
}
