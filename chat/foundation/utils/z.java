package com.xunmeng.pinduoduo.chat.foundation.utils;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z {
    private static Boolean J;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11388a;

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21593);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return H();
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21594);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return H();
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21595);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_chat_page_time_record_6960", false);
    }

    public static boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21596);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_update_mall_active_status_6960", true);
    }

    public static boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21597);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_remove_duplicates_mall_active_status_6960", true);
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21598);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_fetch_business_data_6970", true);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21599);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_conv_opt_v2_7010", false);
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21600);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (J == null) {
            J = Boolean.valueOf(AbTest.isTrue("ab_chat_enable_conversation_model_opt_7010", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(J);
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21601);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_title_invisible_7000", false);
    }

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21564);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_red_envelop_list_notify_5570", true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21565);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_chat_manual_avatar_59900", true) && !com.aimi.android.common.auth.b.S();
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21566);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("pdd_chat_disable_mall_custom_service_6250", false);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21567);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_mall_retain_dialog_6190", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21572);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_official_send_goods_6260", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21573);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_service_progress_entrance_6300", false);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21574);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_chat_setting_6950", true);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21575);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_mall_chat_decrypt_chat_mid_6510", false);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21576);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_mall_almighty_track_6530", true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21577);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_new_mall_goods_card_6670", true);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21578);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_new_left_goods_card_6790", true);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21579);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_live_info_new_6700", true);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21580);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_push_user_info_update_new_6740", false);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21581);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_message_list_new_refresh_6720", false);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21582);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_faq_attach_view_6730", true);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21583);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_disable_conv_list_moments_entrance_6770", true);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21584);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_update_message_to_bottom_6800", true);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21585);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_mall_chat_async_get_almighty_value_6890", true);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21586);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_send_message_trans_link_6890", true);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21587);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_component_weak_reference_6900", true);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21588);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.aop_defensor.l.R(w(), "0");
    }

    public static String w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21589);
        if (c.f1422a) {
            return (String) c.b;
        }
        return AbTest.getStringValue("ab_test_show_mall_global_head_style_6960", "0");
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21590);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_test_enable_set_pares_style_6930", true);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21591);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_enable_save_glide_path_new_6940", true);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f11388a, true, 21592);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return H();
    }
}
