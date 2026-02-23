package com.xunmeng.pinduoduo.favbase.n;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class a {
    private static final Map<String, Boolean> X = new HashMap();
    private static Boolean Y;
    private static Boolean Z;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15186a;
    private static Boolean aa;
    private static Boolean ab;

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6688);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_goods_fav_category_61500", true);
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6689);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_goods_fav_back_rec_62500", false);
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6690);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_goods_fav_batch_delete_exit", true);
    }

    public static void D() {
        if (com.android.efix.d.c(new Object[0], null, f15186a, true, 6694).f1422a) {
            return;
        }
        X.clear();
    }

    public static void E(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15186a, true, 6695).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(X, str, Boolean.valueOf(z));
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6696);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_favorite_query_same_goods_6630", true);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6697);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_goods_favorite_fix_on_goods_removed_6610", true);
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6698);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Y == null) {
            Y = Boolean.valueOf(AbTest.isTrue("ab_fav_auto_fit_tags_67600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(Y);
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6699);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_enable_web_preload_later_6830", false);
    }

    public static boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6700);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Z == null) {
            Z = Boolean.valueOf(AbTest.isTrue("ab_app_goods_favorite_enable_preload_goods_holder_v3_6850", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(Z);
    }

    public static boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6701);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aa == null) {
            JSONObject jsonValue = AbTest.getJsonValue("ab_app_goods_favorite_enable_fav_2_half_detail_6850", null);
            if (jsonValue == null) {
                aa = false;
            } else {
                aa = Boolean.valueOf(jsonValue.optInt("card_style") == 1);
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(aa);
    }

    public static String L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6702);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jsonValue = AbTest.getJsonValue("ab_app_goods_favorite_enable_fav_2_half_detail_6850", null);
        if (jsonValue != null && !TextUtils.isEmpty(jsonValue.optString("height_ratio"))) {
            return jsonValue.optString("height_ratio");
        }
        return "0.9";
    }

    public static boolean M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6703);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_enable_update_coupon_6900", true);
    }

    public static boolean N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6704);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (ab == null) {
            ab = Boolean.valueOf(AbTest.isTrue("ab_app_goods_favorite_enable_fav_brandinfo_6920", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(ab);
    }

    public static boolean O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6705);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_enable_query_month_vip_toast_6930", true);
    }

    public static boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6707);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_enable_yellow_holder_toast_6930", true);
    }

    public static boolean Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6708);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_enable_fav_back_show_coupon_dialog_6940", true);
    }

    public static boolean R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6709);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("pdd_shopping_cart_decimal_font_size_7100", false);
    }

    public static boolean S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6710);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_shopping_cart_use_new_header_69700", false);
    }

    public static int T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6711);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(AbTest.getStringValue("ab_app_goods_favorite_open_sku_threshold_6980", com.pushsdk.a.d), 0);
    }

    public static boolean U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6712);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_go_detail_with_open_sku_6980", true);
    }

    public static boolean V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6713);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_top_goods_banner_6990", true);
    }

    public static boolean W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6714);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_app_goods_favorite_fix_kesu_no_data_7000", true);
    }

    private static boolean ac(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15186a, true, 6691);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad(str, z, false);
    }

    private static boolean ad(String str, boolean z, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f15186a, true, 6692);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (NewAppConfig.debuggable() && z) {
            return true;
        }
        return ae(str, z2);
    }

    private static boolean ae(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15186a, true, 6693);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Map<String, Boolean> map = X;
        if (!map.containsKey(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s(str, z)));
        }
        Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (bool == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return false;
        }
        return true;
    }

    public static boolean b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f15186a, true, 6655);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.favbase.model.h.b(str)) {
            return false;
        }
        return ad("ab_fav_new_pre_load_5360", true, true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6657);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_fav_load_data_before_intercept_5440", false);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6658);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean ac = ac("ab_fav_sort_ctrl_530", true);
        PLog.logI("FavSort", "openAb==" + ac, "0");
        return ac;
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6659);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_fav_enable_sold_out_new_5780", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6660);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_cart_sku_list_62300", true, true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6661);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_chat_cart_sku_list_59900", true);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6662);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_fav_enable_close_notify_list_5840", false);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6664);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_fav_pic_preload_59800", false);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6665);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_mall_tags_size_62300", true, true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6666);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_tag_ellipsize_text_62300", true, true);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6667);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_span_size_invalid_pos_62300", true, true);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6669);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_bottom_rec_coupon_60200", true, true);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6670);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_similar_rec_coupon_62300", true, true);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6672);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_reuse_lego_coupon_62300", true, true);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6674);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_make_up_order_62300", true, true);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6675);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_search_update_sku_immediately_62300", true, true);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6677);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_mall_tags_show_immediately_62300", true, true);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6678);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_update_cart_small_62300", true, true);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6679);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_take_coupon_62300", true, true);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6681);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_fav_take_coupon_toast_60600", true);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6682);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_order_amount_62300", true, true);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6683);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_goods_fav_enable_total_pieces_60900", true);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6685);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_ceiling_mall_header_62300", false, false);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6686);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ad("ab_fav_coupon_lego_62300", true, true);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15186a, true, 6687);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac("ab_goods_fav_platform_lego_new_url_61500", true);
    }
}
