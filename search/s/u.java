package com.xunmeng.pinduoduo.search.s;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.fragment.NewSearchFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u {
    private static Boolean Y;
    private static Long Z;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20404a;
    private static Boolean aA;
    private static Boolean aB;
    private static Boolean aC;
    private static Boolean aD;
    private static Boolean aE;
    private static Boolean aF;
    private static Boolean aG;
    private static Boolean aH;
    private static Integer aI;
    private static Boolean aJ;
    private static Boolean aK;
    private static Boolean aL;
    private static Boolean aM;
    private static Boolean aa;
    private static Boolean ab;
    private static Boolean ac;
    private static Boolean ad;
    private static Boolean ae;
    private static Boolean af;
    private static Boolean ag;
    private static Integer ah;
    private static Boolean ai;
    private static Boolean aj;
    private static Boolean ak;
    private static Boolean al;
    private static Boolean am;
    private static Boolean an;
    private static Boolean ao;
    private static Boolean ap;
    private static Boolean aq;
    private static Boolean ar;
    private static Boolean as;
    private static Boolean at;
    private static Boolean au;
    private static Boolean av;
    private static Boolean aw;
    private static Boolean ax;
    private static String ay;
    private static String az;
    public static Boolean b;

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11751);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (as == null) {
            as = Boolean.valueOf(AbTest.isTrue("ab_search_sku_prop_filter_68800", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(as);
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11752);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (at == null) {
            at = Boolean.valueOf(AbTest.isTrue("ab_search_sku_prop_filter_notify_68800", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(at);
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11754);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (au == null) {
            au = Boolean.valueOf(AbTest.isTrue("ab_search_preload_card_count_68900", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(au);
    }

    public static boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11755);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue("ab_search_show_after_buy_pop_new_tips_69500", false);
        if (av == null) {
            av = Boolean.valueOf(isTrue);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(av);
    }

    public static boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11757);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aw == null) {
            aw = Boolean.valueOf(AbTest.isTrue("ab_search_lego_exception_ui_hide_69100", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aw);
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11758);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue("ab_search_single_tag_area_new_style_69000", false);
        if (ax == null) {
            ax = Boolean.valueOf(isTrue);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ax);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11759);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue("ab_search_voice_search_new_style_69000", false);
        if (b == null) {
            b = Boolean.valueOf(isTrue);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(b);
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11760);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ay == null) {
            ay = AbTest.getStringValue("ab_search_dislike_v2_69000", "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", ay);
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11762);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (az == null) {
            az = AbTest.getStringValue("ab_search_dislike_v2_69000", "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("2", az);
    }

    public static void J() {
        if (com.android.efix.d.c(new Object[0], null, f20404a, true, 11763).f1422a) {
            return;
        }
        boolean isTrue = AbTest.isTrue("ab_search_show_sug_by_valid_data_69800", false);
        if (aA == null) {
            aA = Boolean.valueOf(isTrue);
        }
    }

    public static boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11764);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = aA;
        return bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public static boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11766);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aB == null) {
            aB = Boolean.valueOf(AbTest.isTrue("ab_search_separate_input_result_pv_69200", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aB);
    }

    public static boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11767);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aC == null) {
            aC = Boolean.valueOf(AbTest.isTrue("ab_search_save_out_filter_single_select_status_69400", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aC);
    }

    public static boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11768);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue("ab_search_compressed_card_height_69700", false);
        if (aD == null) {
            aD = Boolean.valueOf(isTrue);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aD);
    }

    public static boolean O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11769);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aE == null) {
            aE = Boolean.valueOf(AbTest.isTrue("ab_search_enable_search_input_task_69800", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aE);
    }

    public static boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11770);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aF == null) {
            aF = Boolean.valueOf(AbTest.isTrue("ab_search_support_popup_69800", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aF);
    }

    public static boolean Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11771);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aG == null) {
            aG = Boolean.valueOf(AbTest.isTrue("ab_search_check_huawei_notch_69800", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aG);
    }

    public static boolean R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11772);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aH == null) {
            aH = Boolean.valueOf(AbTest.isTrue("ab_search_enable_almighty_plugin_69800", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aH);
    }

    public static Integer S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11774);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        if (NewSearchFragment.b < ScreenUtil.dip2px(360.0f)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074LL", "0");
            return 0;
        }
        if (aI == null) {
            String stringValue = AbTest.getStringValue("ab_search_pin_dan_style_69800", "0");
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", stringValue)) {
                aI = 1;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", stringValue)) {
                aI = 2;
            } else {
                aI = 0;
            }
        }
        return aI;
    }

    public static boolean T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11776);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aJ == null) {
            aJ = Boolean.valueOf(AbTest.isTrue("ab_search_new_search_coupon_style_69900", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aJ);
    }

    public static boolean U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11777);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aK == null) {
            aK = Boolean.valueOf(AbTest.isTrue("ab_search_update_query_bef_req_back_70000", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aK);
    }

    public static boolean V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 22839);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aL == null) {
            aL = Boolean.valueOf(AbTest.isTrue("ab_search_pre_deserialize_entity_71000", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aL);
    }

    public static boolean W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 22843);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aM == null) {
            aM = Boolean.valueOf(AbTest.isTrue("ab_search_click_similar_entry_70100", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aM);
    }

    public static void X() {
        aK = null;
        ax = null;
        aJ = null;
        aA = null;
        af = null;
        ah = null;
        aj = null;
        ak = null;
        al = null;
        ai = null;
        ao = null;
        av = null;
        aw = null;
        b = null;
        ay = null;
        az = null;
        aD = null;
        aI = null;
        aM = null;
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11717);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_search_lego_local_cache_65600", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11718);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Y == null) {
            Y = Boolean.valueOf(AbTest.isTrue("ab_search_lego_coupon_price_refresh_68400", true));
            Logger.logI("Search.NAB", "enableLegoCouponPriceRefresh: " + Y, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(Y);
    }

    public static String e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11719);
        if (c.f1422a) {
            return (String) c.b;
        }
        String stringValue = AbTest.getStringValue("ab_search_lego_fass_api_65600", "/api/search_lego_m1_cards/lego_view");
        if (stringValue == null) {
            return "/api/search_lego_m1_cards/lego_view";
        }
        return stringValue;
    }

    public static JSONObject f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11721);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        return AbTest.getJsonValue("ab_search_lego_package_names_65600", null);
    }

    public static long g() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11722);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (Z == null) {
            String stringValue = AbTest.getStringValue("ab_search_lego_cache_update_interval_69700", "24");
            int i2 = 24;
            if (stringValue != null) {
                try {
                    i2 = Integer.parseInt(stringValue);
                } catch (Exception unused) {
                    i = i2;
                }
            }
            i = Math.max(i2, 1);
            Z = Long.valueOf(i * 3600000);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(Z);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11723);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aa == null) {
            aa = Boolean.valueOf(AbTest.isTrue("ab_search_top_lego_gallery_68400", true));
            Logger.logI("Search.NAB", "enableTopLegoGallery: " + aa, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aa);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11725);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ab == null) {
            ab = Boolean.valueOf(AbTest.isTrue("ab_search_filter_close_66100", true));
            Logger.logI("Search.NAB", "sEnableFilterClose: " + ab, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ab);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11726);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ac == null) {
            ac = Boolean.valueOf(AbTest.isTrue("ab_search_sug_ext_68400", true));
            Logger.logI("Search.NAB", "enableSugExt: " + ac, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ac);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11728);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ad == null) {
            ad = Boolean.valueOf(AbTest.isTrue("ab_search_enable_data_log_68400", true));
            Logger.logI("Search.NAB", "enableDataLog: " + ad, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ad);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11729);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ae == null) {
            ae = Boolean.valueOf(AbTest.isTrue("ab_search_update_page_ctx_immediately_68400", true));
            Logger.logI("Search.NAB", "updatePageContextImmediately: " + ae, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ae);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11732);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue("app_search_back_rebirth_history_page_67200", false);
        Logger.logI("Search.NAB", "backReBirthHistory: " + isTrue, "0");
        return isTrue;
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11734);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (af == null) {
            af = Boolean.valueOf(AbTest.isTrue("ab_search_view_pre_create_enable_67800", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(af);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11735);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ag == null) {
            ag = Boolean.valueOf(AbTest.isTrue("ab_search_voice_cmp_height_67600", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ag);
    }

    public static int p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11737);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String stringValue = AbTest.getStringValue("ab_search_hide_sort_tips_68400", "0");
        if (ah == null) {
            if (stringValue == null) {
                ah = 0;
            } else {
                try {
                    ah = Integer.valueOf(Integer.parseInt(stringValue));
                } catch (Exception unused) {
                    ah = 0;
                }
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(ah);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11739);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ai == null) {
            ai = Boolean.valueOf(AbTest.isTrue("ab_search_result_mall_year_tag_68200", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ai);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11740);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aj == null) {
            aj = Boolean.valueOf(AbTest.isTrue("ab_search_result_page_back_report_68100", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aj);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11741);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ak == null) {
            ak = Boolean.valueOf(AbTest.isTrue("ab_search_suggest_rank_enable_68100", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ak);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11742);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (al == null) {
            al = Boolean.valueOf(AbTest.isTrue("ab_search_soft_input_oppo_enable_68100", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(al);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11743);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (am == null) {
            am = Boolean.valueOf(AbTest.isTrue("ab_search_enable_price_prefix_icon_6820", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(am);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11744);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (an == null) {
            an = Boolean.valueOf(AbTest.isTrue("ab_search_clean_exclusive_item_68400", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(an);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11746);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ao == null) {
            ao = Boolean.valueOf(AbTest.isTrue("ab_search_result_goods_xml_68600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ao);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11747);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ap == null) {
            ap = Boolean.valueOf(AbTest.isTrue("ab_search_out_filter_new_style_68600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ap);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11748);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aq == null) {
            aq = Boolean.valueOf(AbTest.isTrue("ab_search_result_search_scroll_fix_6860", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aq);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20404a, true, 11749);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ar == null) {
            ar = Boolean.valueOf(AbTest.isTrue("ab_search_enable_tag_coupon_6830", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ar);
    }
}
