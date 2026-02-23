package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.interfaces.ISearchFeedBackService;
import com.xunmeng.router.Router;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16208a;
    private static Integer cN;
    private static Boolean cO;

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8100);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_title_reset_6340", false);
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8101);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_title_reset_6140", true);
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8102);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_scrap_view_6130", true);
    }

    public static boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8103);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_preload_use_app_context_6150", false);
    }

    public static boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8104);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_new_stack_6140", false);
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8105);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_once_review_6190", true);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8106);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_inner_shop_6120", true);
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8107);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_check_manager_6050", false);
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8109);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_sku_detain_6040", true);
    }

    public static boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8111);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_pre_price_new_6040", false);
    }

    public static boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8112);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_has_group_text_6010", false);
    }

    public static boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8113);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_delete_after_6000", true);
    }

    public static boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8114);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_preload_request_5800", true);
    }

    public static boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8115);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_details_template_cache_5730", true);
    }

    public static boolean O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8116);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.b("ab_goods_details_threshold_5570", false, false);
    }

    public static boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8117);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_details_response_white_5570", false);
    }

    public static boolean Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8118);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_smart_window_suit_5610", true);
    }

    public static boolean R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8119);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.b("ab_goods_detail_report_group_order_id_5730", false, false);
    }

    public static boolean S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8120);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_check_delete_price_5720", false);
    }

    public static boolean T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8121);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_report_section_empty_5900", true);
    }

    public static boolean U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8123);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_abnormal_no_section_list_5740", false);
    }

    public static boolean V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8124);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_preload_monitor_5790", true);
    }

    public static boolean W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8126);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_report_preload_error_5830", false);
    }

    public static boolean X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8128);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_gallery_default_height_6160", true);
    }

    public static boolean Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8130);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_image_ratio_lab_5920", true);
    }

    public static boolean Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8132);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_live_data_report_5960", false);
    }

    public static boolean aA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8217);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_mall_comment_ellipsis_65700", true, true, true);
    }

    public static boolean aB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8220);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_chosen_pic_opt_654", true);
    }

    public static boolean aC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8222);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_hide_goods_bubble_658", true);
    }

    public static boolean aD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8225);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_fix_status_bar_height_659", false, true, true);
    }

    public static String aE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8227);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.goods.a.a.e("pdd_goods_detail_comment_ellipsis_6600", "false", false);
    }

    public static boolean aF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8232);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_opt_group_module_663", true, true, true);
    }

    public static boolean aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8234);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_opt_global_buy_663", true, true, true);
    }

    public static boolean aH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8237);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_reduce_join_group_difficulty_663", true, true, true);
    }

    public static String aI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8240);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.goods.a.a.c("pdd_goods_detail_mall_name_horse_race_lamp_6630", "false");
    }

    public static boolean aJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8242);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_mall_follow_6640", true, true, true);
    }

    public static boolean aK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8243);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_cross_goods_664", true, true, true);
    }

    public static boolean aL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8246);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_screen_shot_6660", true, true, true);
    }

    public static boolean aM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8247);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.goods.a.a.c("pdd_gd_photo_browser_share_enable_6650", "false"));
    }

    public static boolean aN() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8250);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_fix_template_section_reuse_6640", true, true, true);
    }

    public static boolean aO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8254);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals("true", com.xunmeng.pinduoduo.goods.a.a.c("pdd_goods_detail_banner_sku_preview_6770", "false"));
    }

    public static boolean aP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8255);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("pdd_goods_detail_enable_card_style_with_header_6670", true, true, true);
    }

    public static boolean aQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8257);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("pdd_goods_detail_enable_card_style_notify_lego_6680", true, true, true);
    }

    public static boolean aR() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8259);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("pdd_goods_detail_enable_quick_pay_opt_6680", true, true, true);
    }

    public static boolean aS() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_banner_coupon_popup_6690", true);
    }

    public static boolean aT() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8262);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("pdd_goods_detail_enable_fix_share_btn_blocked_6700", true, true, true);
    }

    public static boolean aU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8263);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_fix_group_anr_6710", true);
    }

    public static boolean aV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8265);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_9k9_banner_6710", true);
    }

    public static boolean aW() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8266);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_gallery_price_enhance_6720", true);
    }

    public static boolean aX() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8267);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_multi_group_guide_module_adjust_6720", true);
    }

    public static boolean aY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8269);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("pdd_goods_detail_enable_highlight_remain_count_6720", true, true, true);
    }

    public static boolean aZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8270);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_spike_set_count_down_gone_6730", true);
    }

    public static boolean aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8134);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_transform_pmm_report_6160", true);
    }

    public static boolean ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8137);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_report_net_6140", false);
    }

    public static boolean ac() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8139);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_oak_redirect_6140", true);
    }

    public static boolean ad() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8140);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_redirect_go_6180", false);
    }

    public static int ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8142);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (cN == null) {
            try {
                cN = Integer.valueOf(Integer.parseInt(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_goods_detail_h5_prerender_switcher_6030", "0")));
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsAbTest#isH5PrerenderSwitcherLab", e);
                cN = 0;
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(cN);
    }

    public static boolean af() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8147);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ae() == 2;
    }

    public static boolean ag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8151);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ae() == 1 || ae() == 2;
    }

    public static boolean ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8157);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_check_delete_code_6040", false);
    }

    public static boolean ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8160);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_check_params_6100", false);
    }

    public static boolean aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8161);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_image_dimension_6160", true);
    }

    public static boolean ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8164);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_fix_dialog_leak_6170", false);
    }

    public static boolean al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8167);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_banner_comment_rec_5870", false);
    }

    public static boolean am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8171);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_regular_clear_5960", true);
    }

    public static boolean an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8173);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_report_to_pmm_6100", true);
    }

    public static boolean ao() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8176);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_browser_pmm_5980", true);
    }

    public static boolean ap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8178);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_lego_full_discount_tip_64100", true, true, true);
    }

    public static boolean aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8180);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_pass_banner_has_played_to_mall_64300", true, true, true);
    }

    public static boolean ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8187);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_mall_present_promise_cell_64400", true, true, true);
    }

    public static boolean as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8190);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_fix_mall_tag_64500", true, true, true);
    }

    public static boolean at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8194);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_update_share_link_64500", true, true, true);
    }

    public static boolean au() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8201);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_women_cloth_match_64800", true, true, true);
    }

    public static boolean av() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8202);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_change_mall_tracker_64900", true, true, true);
    }

    public static boolean aw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8203);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_encode_mall_sn_65100", true, true, true);
    }

    public static boolean ax() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8205);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.d("ab_goods_detail_enable_lego_track_with_op_65300", true, true, true);
    }

    public static boolean ay() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8209);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.goods.a.a.e("ab_goods_detail_enable_comment_to_float_67400", "false", true));
    }

    public static boolean az() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8212);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_request_permission_with_scene_654", true);
    }

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8070);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_card_peek_scale_6370", false);
    }

    public static boolean bA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8308);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_assist_animation_6870", true);
    }

    public static boolean bB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8309);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fav_pass_extend_map_6870", false);
    }

    public static boolean bC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8310);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_two_bullet_animation_6870", true);
    }

    public static boolean bD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8311);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_group_buy_immediately_6880", true);
    }

    public static boolean bE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8313);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_bottom_text_size_6880", true);
    }

    public static boolean bF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8314);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_review_returning_customer_tag_6880", true);
    }

    public static boolean bG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8315);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_short_share_link_6890", true);
    }

    public static boolean bH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8316);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_lego_bottom_leak_6890", true);
    }

    public static boolean bI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8317);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_check_preview_similarity_6890", false);
    }

    public static boolean bJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8318);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_ab_share_sequence_6890", false);
    }

    public static boolean bK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8319);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_get_banner_bitmap_54000_report_6890", false);
    }

    public static boolean bL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8320);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fold_goods_property_6890", true);
    }

    public static boolean bM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8321);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_normal_prefix_icon_6890", true);
    }

    public static boolean bN() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8322);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_optimize_review_mall_section_style2_6870", true);
    }

    public static boolean bO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8323);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_review_positive_text_6900", true);
    }

    public static boolean bP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8324);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_history_group_countdown_6900", true);
    }

    public static boolean bQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8325);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_highlight_delivery_cell_6900", true);
    }

    public static boolean bR() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8326);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_group_buy_immediately2_6900", true);
    }

    public static boolean bS() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8327);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_opt_no_pic_6900", false);
    }

    public static boolean bT() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8328);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_report_banner_glide_error_6900", false);
    }

    public static boolean bU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8329);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_process_bottom_http_error_6910", true);
    }

    public static boolean bV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8331);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_new_gallery_adapt_width_6910", true);
    }

    public static boolean bW() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8332);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (cO == null) {
            if (((ISearchFeedBackService) Router.build("route_module_service_search_feedback").getModuleService(ISearchFeedBackService.class)).getDislikeV2Style() && AbTest.isTrue("ab_ui_component_enabledislikerecstyleopt_6910", true)) {
                z = true;
            }
            cO = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(cO);
    }

    public static boolean bX() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8334);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_galley_assist_with_ios_6920", false);
    }

    public static boolean bY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8335);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_navigation_bar_flash_6920", false);
    }

    public static boolean bZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8336);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_card_style_with_goods_live_6920", true);
    }

    public static boolean ba() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8271);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_spike_lego_flash_6750", false);
    }

    public static String bb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8272);
        if (c.f1422a) {
            return (String) c.b;
        }
        return AbTest.getStringValue("goods_detail_enable_sku_preview_hot_sale_icon_6770", "false");
    }

    public static boolean bc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8273);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_title_no_top_margin_6780", true);
    }

    public static boolean bd() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8274);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_click_fav_guide_buy_6790", true);
    }

    public static boolean be() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8275);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_group_buy_section_new_ui_6790", true);
    }

    public static boolean bf() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8276);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_enhance_sale_count_6790", true);
    }

    public static boolean bg() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8277);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_normal_price_check_delete_price_6800", false);
    }

    public static boolean bh() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8278);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_group_buy_carousel_title_6800", true);
    }

    public static boolean bi() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8279);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_detail_enable_single_button_new_ui_6800", true);
    }

    public static boolean bj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8280);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.goods.a.a.e("goods_detail_photo_tag_6810", "false", true));
    }

    public static boolean bk() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8282);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_unify_prefix_icon_6820", true);
    }

    public static boolean bl() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8284);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_opt_half_screen_6830", true);
    }

    public static boolean bm() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8285);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_share_with_wx_circle_6830", true);
    }

    public static boolean bn() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8286);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_opt_half_screen_6830", true);
    }

    public static boolean bo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8287);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_enhance_brand_scene_6830", true);
    }

    public static boolean bp() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8290);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_optimize_review_mall_section_style_6830", true);
    }

    public static boolean bq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8291);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_sku_cross_6830", true);
    }

    public static boolean br() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8293);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_coupon_countdown_end_ui_6840", true);
    }

    public static boolean bs() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8296);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_immediate_refresh_with_trans_param_6840", true);
    }

    public static boolean bt() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8299);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_unify_preheat_tag_desc_rich_6850", true);
    }

    public static boolean bu() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8300);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_drop_activity_dialog_6850", true);
    }

    public static boolean bv() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8301);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_card_style_expose_height_6850", true);
    }

    public static boolean bw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8302);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_normal_sub_desc_rich_label_6850", true);
    }

    public static boolean bx() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8303);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_mall_rec_add_info_6860", true);
    }

    public static boolean by() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8305);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_report_not_pre_request_6860", false);
    }

    public static boolean bz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8306);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_card_style_dark_mode_6860", true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8071);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.b("ab_goods_detail_new_card_attr_6360", false, false);
    }

    public static boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8370);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_forbid_repeat_bind_template_6990", true);
    }

    public static boolean cB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8371);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_assist_lego_go_comment_6990", true);
    }

    public static boolean cC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8372);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_scroll_review_tag_6990", true);
    }

    public static boolean cD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8373);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_exp_scroll_review_tag_6990", false);
    }

    public static boolean cE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8374);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_opt_group_section_time_7000", false);
    }

    public static boolean cF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8375);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_report_section_time_7000", false);
    }

    public static boolean cG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8376);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_benefit_lego_push_7000", true);
    }

    public static boolean cH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8377);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_exp_benefit_lego_push_7000", false);
    }

    public static boolean cI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 22046);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_pass_user_group_for_order_7010", true);
    }

    public static boolean cJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 22047);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_lego_group_free_7010", true);
    }

    public static boolean cK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 22049);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_exp_back_front_show_tip_7010", false);
    }

    public static JSONObject cL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 22050);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        return AbTest.getJsonValue("goods_detail_back_front_tip_config_7010", new JSONObject());
    }

    public static boolean cM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 22051);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_pay_part_section_more_style_7010", true);
    }

    public static boolean ca() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8337);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_brand_adapt_green_icon_6920", true);
    }

    public static boolean cb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8338);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_apple_brand_mall_desc_6920", true);
    }

    public static boolean cc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8339);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_pull_down_title_switcher_6920", true);
    }

    public static boolean cd() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8340);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_pull_down_title_exp_6920", false);
    }

    public static boolean ce() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8341);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_gallery_with_brand_6930", false);
    }

    public static boolean cf() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8342);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fav_month_card_tip_6930", true);
    }

    public static boolean cg() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8343);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_group_add_icon_6940", true);
    }

    public static boolean ch() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8345);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_tiny_lego_6940", true);
    }

    public static boolean ci() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8346);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_sku_section_not_notify_6940", true);
    }

    public static boolean cj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8347);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_two_bullet_6940", true);
    }

    public static boolean ck() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8348);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_secondary_lego_template_cache_6940", true);
    }

    public static boolean cl() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8350);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_group_present_bonus_6940", true);
    }

    public static boolean cm() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8351);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_cross_mall_section_6940", true);
    }

    public static boolean cn() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8352);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_request_pass_page_sn_6950", true);
    }

    public static boolean co() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8354);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_fix_goods_cross_mall_rec_6950", true);
    }

    public static boolean cp() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8355);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_direct_buy_tag_6950", true);
    }

    public static boolean cq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8357);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_enable_group_card_6950", true);
    }

    public static boolean cr() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8358);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_ab_group_sku_new_style_6990", true);
    }

    public static boolean cs() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8360);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_group_add_animation_6950", false);
    }

    public static boolean ct() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8361);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_get_manor_coupon_popup_6960", true);
    }

    public static boolean cu() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8363);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_global_buy_new_ui_6960", true);
    }

    public static boolean cv() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8364);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_change_lego_tip_pos_6960", true);
    }

    public static boolean cw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8365);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_price_prefix_gif_6970", true);
    }

    public static boolean cx() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8366);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_lego_context_6970", true);
    }

    public static boolean cy() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8367);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_goods_feedback_lego_6980", false);
    }

    public static boolean cz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8368);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("goods_detail_enable_fix_banner_video_6980", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8072);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_new_review_track_6360", false);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8073);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_rank_title_imp_6360", false);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8074);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_filter_dismiss_pop_6360", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8075);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_post_stack_back_6350", false);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8076);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_tip_group_tag_6340", false);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8077);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_lego_match_6330", false);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8078);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_sec_api_6330", true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8079);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_book_content_6330", false);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8080);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_new_high_layer_6320", false);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8081);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_inflated_coupon_6320", false);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8082);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_new_cost_desc_6330", false);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8083);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_tip_pmm_6320", false);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8084);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_up_properties_6320", false);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8085);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_crop_to_fit_xy_6310", false);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8087);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_service_cell_opt_6290", false);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8090);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_mall_remove_dup_6350", false);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8092);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_mall_slide_xy_6260", false);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8093);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_mall_cache_size_6260", false);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8094);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_similar_wear_6240", false);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8095);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_track_hot_zone_6550", true);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8097);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_mall_always_resize_6200", false);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8098);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_mall_tab_scroll_6200", true);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16208a, true, 8099);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_detail_enable_mall_reuse_6160", true);
    }
}
