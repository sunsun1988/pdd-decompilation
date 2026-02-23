package com.xunmeng.pinduoduo.timeline.b;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ap {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22958a;

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15794);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_pxq_home_preload_6300", true);
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15795);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_prefetch_thumb_url_6310", true);
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15796);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_simple_thumb_animate_6310", true);
    }

    public static boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15797);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_delay_request_modules_triggers_6350", true);
    }

    public static boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15798);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_invisible_trigger_cell_6350", false);
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15799);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_delay_request_only_trends_block_6350", true);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15800);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_dance_error_while_delay_request_render_6350", true);
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15801);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_friends_selector_adjust_fold_screen_6370", true);
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15802);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_migrate_album_6410", false);
    }

    public static boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15803);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_top_text_transferred_6440", true);
    }

    public static boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15804);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_friends_coupon_cell_auto_font_size_6680", true);
    }

    public static boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15805);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_show_red_assistant_popup_6460", true);
    }

    public static boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15806);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_show_red_assistant_popup_with_url_6460", false);
    }

    public static boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15807);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_red_assistant_popup_request_url_6480", true);
    }

    public static boolean O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15808);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_remove_pxq_home_page_cache_6460", true);
    }

    public static boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15809);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_remove_host_detect_6470", true);
    }

    public static boolean Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15810);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_refactor_delay_trigger_6510", true);
    }

    public static boolean R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15811);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_opt_media_browser_quick_comment_scene_6550", true);
    }

    public static boolean S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15812);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_refresh_remind_on_resume_6550", true);
    }

    public static boolean T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15813);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_new_remind_list_addition_interface_6580", true);
    }

    public static boolean U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15814);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_use_post_notify_in_remind_list_6590", true);
    }

    public static boolean V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15815);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_rich_text_view_remove_padding_6590", true);
    }

    public static boolean W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15816);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_request_friend_recommend_goods_6630", true);
    }

    public static boolean X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15817);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_timeline_enable_red_envelope_promotion_jump", "true"));
    }

    public static boolean Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15818);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_new_text_at_home_6700", true);
    }

    public static boolean Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15819);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_opt_media_goods_card_touch_6760", true);
    }

    public static boolean aA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15853);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_add_recommend_header_6940", true);
    }

    public static boolean aB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15855);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_report_params_lost_6980", false);
    }

    public static boolean aC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15856);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_report_request_rec_params_lost_6980", true);
    }

    public static boolean aD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15857);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_sync_tl_action_sub_scene_6940", true);
    }

    public static boolean aE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15858);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_hide_ignore_all_mall_6940", true);
    }

    public static boolean aF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15860);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_fetch_rec_history_data_6940", true);
    }

    public static boolean aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15862);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_find_has_gap_before_6940", true);
    }

    public static boolean aH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15864);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_mall_pdd_video_glide_load_6940", true);
    }

    public static boolean aI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15865);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_lego_section_module_empty_placeholder_6940", true);
    }

    public static boolean aJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15866);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_moment_list_auto_load_6960", true);
    }

    public static boolean aK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15867);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_moment_list_auto_refresh_6960", true);
    }

    public static boolean aL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15869);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_moment_share_holder_pressed_cover_6960", true);
    }

    public static boolean aM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15870);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.e.i.a("ab_timeline_enable_block_3min_cache_for_recommend_type_6960", true);
    }

    public static boolean aN() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15871);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_send_red_dot_notification_when_notice_entity_null_6960", true);
    }

    public static boolean aO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15872);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_video_order_glide_load_6960", true);
    }

    public static boolean aP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15873);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_pxq_trends_history_section_model_6970", true);
    }

    public static boolean aQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15874);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_local_lego_template_hash_compare_6960", true);
    }

    public static boolean aR() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15875);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_follow_mall_action_6970", true);
    }

    public static boolean aS() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15876);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_send_refresh_tl_rp_assistant_module_6970", true);
    }

    public static boolean aT() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15877);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_refresh_tl_rp_assistant_module_6970", true);
    }

    public static boolean aU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15878);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_auto_load_more_action_6980", true);
    }

    public static boolean aV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15879);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.arch.config.m.j().y("ab_timeline_video_chat_share_panel_friends_6990", "0"));
    }

    public static void aW() {
        if (com.android.efix.d.c(new Object[0], null, f22958a, true, 15881).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.config.m.j().E("ab_timeline_video_chat_share_panel_friends_6990", new HashMap());
    }

    public static boolean aX() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15882);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_opt_moments_presenter_7010", false);
    }

    public static boolean aY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15884);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_remove_last_scid_and_last_timestamp_7000", true);
    }

    public static boolean aZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15885);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_set_cache_quest_succeed_when_3min_cache_7000", true);
    }

    public static boolean aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15820);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_show_lottery_view_gif_6780", true);
    }

    public static boolean ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15822);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", AbTest.getStringValue("ab_social_mall_lottery_card_new_style_6780", "0"));
    }

    public static int ac() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15823);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(AbTest.getStringValue("ab_timeline_lottery_gif_show_times_limit_6780", GalerieService.APPID_C), 3);
    }

    public static boolean ad() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15825);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_compact_context_6860", true);
    }

    public static boolean ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15826);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_update_valid_section_models_6880", true);
    }

    public static boolean af() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15827);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_report_invalid_moment_type_6880", true);
    }

    public static boolean ag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15828);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_report_pxq_friends_loader_6890", true);
    }

    public static boolean ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15829);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_friends_selector_wait_chat_data_6890", true);
    }

    public static boolean ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15830);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_moment_3min_cache_time_6890", true);
    }

    public static boolean aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15831);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_hide_invalid_moment_type_6900", true);
    }

    public static boolean ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15833);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_calculate_section_model_old_size_6900", true);
    }

    public static boolean al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15834);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_unknown_moment_6920", true);
    }

    public static boolean am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15836);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_screenshot_6910", true);
    }

    public static boolean an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15837);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_m1_template_6910", true);
    }

    public static boolean ao() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15838);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_opt_request_entrance_6920", true);
    }

    public static boolean ap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15839);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_report_pxq_page_quit_6920", false);
    }

    public static boolean aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15840);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.e.i.a("ab_timeline_enable_show_default_entrance_within_180_6920", true);
    }

    public static boolean ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15842);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_max_three_pictures_of_review_6920", true);
    }

    public static boolean as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15843);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_auto_play_video_6930", true);
    }

    public static boolean at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15844);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_hide_live_tip_red_envelope_6930", true);
    }

    public static boolean au() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15845);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_goods_list_share_cell_margin_top_modify_6940", true);
    }

    public static int av() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15846);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.e.i.b("ab_timeline_back_entrance_min_interval_6940", GalerieService.APPID_OTHERS), 10);
    }

    public static int aw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15848);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.e.i.b("ab_timeline_back_entrance_max_interval_6940", "180"), 180);
    }

    public static String[] ax() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15849);
        if (c.f1422a) {
            return (String[]) c.b;
        }
        String b = com.xunmeng.pinduoduo.e.i.b("ab_timeline_back_entrance_new_remind_type_array_6960", "100008,100023");
        if (b != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.k(b, ",");
        }
        return new String[0];
    }

    public static String[] ay() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15851);
        if (c.f1422a) {
            return (String[]) c.b;
        }
        String b = com.xunmeng.pinduoduo.e.i.b("ab_timeline_back_entrance_new_red_envelope_type_array_6960", "100029");
        if (b != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.k(b, ",");
        }
        return new String[0];
    }

    public static boolean az() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15852);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.e.i.b("exp_social_entrance_show_remind_type_6960", "0"));
    }

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15768);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_live_5380", true);
    }

    public static boolean ba() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 23425);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_track_down_slide_7010", true);
    }

    public static boolean bb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 23426);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return NewAppConfig.debuggable() || AbTest.isTrue("ab_timeline_use_observe_list_7010", false);
    }

    public static boolean bc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 23437);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_timeline_enable_show_opt_add_friends_component_7010", true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15770);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_short_video_5380", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15771);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_common_link_5380", true);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15772);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_brand_5380", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15773);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_land_lord_5510", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15774);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_goods_detail_5510", true);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15775);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_group_6130", true);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15776);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_video_5360", true);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15777);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_share_chat_photo_5360", true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15778);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_reset_comment_data_of_task_5370", true);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15779);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_migrate_album_api_6260", true);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15780);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_dismiss_keyboard_dialog_6130", true);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15781);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_change_keyboard_input_mode_6140", true);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15782);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_delay_show_comment_bottom_6140", true);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15783);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_delete_local_comment_6580", true);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15784);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_opt_my_self_at_friends_6060", true);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15785);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_my_self_at_friends_skip_limit_restrict_6060", true);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15786);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_at_friends_auto_measure_6060", true);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15787);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_fix_media_browser_video_download_6130", true);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15788);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_media_browser_video_download_track_6130", true);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15789);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_pxq_persistent_connect_cmt_report_6150", true);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15790);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_timeline_enable_show_myself_at_friends_6200", false);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15791);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_refactor_fetch_parasitic_fragment_logic_6240", true);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15792);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_insert_not_consumed_module_6270", true);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22958a, true, 15793);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("app_timeline_enable_check_valid_module_above_6290", true);
    }
}
