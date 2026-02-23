package com.xunmeng.pinduoduo.mall.c;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah {
    public static String u(String str) {
        return S(str, null);
    }

    public static String A() {
        return Q() + "/api/uranus_cart/mall/selected_goods";
    }

    public static String B() {
        return Q() + "/api/uranus_cart/selected_goods";
    }

    public static String C() {
        return Q() + "/api/turing/mall/merge_pay/query_fav_goods";
    }

    public static String D() {
        return Q() + "/api/zenon/goods/batch_alter_select";
    }

    public static String E(Map<String, String> map) {
        return S("/api/turing/mall/merge_pay/query_discount_region_goods", map);
    }

    public static String F() {
        return Q() + "/api/promotion/auto_take_merchant_coupon";
    }

    public static String G() {
        return Q() + "/api/turing/mall/coupon/receive_browsing_red_envelope";
    }

    public static String H() {
        return Q() + "/api/turing/mall/assistant/query_online_status";
    }

    public static String I() {
        return Q() + "/api/turing/mall/fav/query_fav_popup_info";
    }

    public static String J(Map<String, String> map) {
        return S("/api/turing/mall/query_lottery_info", map);
    }

    public static String K() {
        return Q() + "/api/zenon/goods/select_cover_mall";
    }

    public static String L(Map<String, String> map) {
        return S("/api/turing/mall/query_buyer_show_info", map);
    }

    public static String M(Map<String, String> map) {
        return S("/api/turing/mall/coupon/report_complete_mall_visit_task", map);
    }

    public static String N() {
        return u("/api/turing/mall/rollback/query_rollback_tab_info");
    }

    public static String O() {
        return u("/api/turing/label/service_label_dialog");
    }

    public static String P() {
        return u("/api/lisbon/query_mall_cart_promo");
    }

    private static String S(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append(R());
        sb.append(str);
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            sb.append("?");
            int M = com.xunmeng.pinduoduo.aop_defensor.l.M(map);
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                int i2 = i + 1;
                if (i < M - 1) {
                    sb.append("&");
                }
                i = i2;
            }
        }
        return sb.toString();
    }

    public static String a(Map<String, String> map) {
        return S("/api/turing/mall/mall_share_picture", map);
    }

    public static String b() {
        return S("/api/arsenal/consult_goods_price", null);
    }

    public static String c(Map<String, String> map) {
        return S("/api/turing/mall/mall_combination", map);
    }

    public static String d(Map<String, String> map) {
        return S("/api/turing/mall/query_mall_category_list", map);
    }

    public static String e(Map<String, String> map) {
        return S("/api/search/hotquery/mallhotq", map);
    }

    public static String f() {
        return Q() + "/api/turing/mall/query_goods_carousel";
    }

    public static String g() {
        return Q() + "/api/promotion/take_mall_favorite_coupon";
    }

    public static String h() {
        return Q() + "/api/turing/mall/query_head_promotion_combine";
    }

    public static String i() {
        return Q() + "/api/promotion/take_merchant_coupon";
    }

    public static String j(Map<String, String> map) {
        return S("/api/turing/mall/query_cat_goods", map);
    }

    public static String k() {
        return Q() + "/api/turing/mall/query_recommend_goods";
    }

    public static String l(Map<String, String> map) {
        return S("/api/turing/mall/query_mall_detail_info", map);
    }

    public static String m(Map<String, String> map) {
        return S("/api/selene/mall/review/label/list", map);
    }

    public static String n(Map<String, String> map) {
        return S("/api/turing/mall/comment/friends_review_landing", map);
    }

    public static String o(Map<String, String> map) {
        return S("/api/selene/mall/review/picture/list", map);
    }

    public static String p(Map<String, String> map) {
        return S("/api/quinn/mall/review/under/goods/review/picture", map);
    }

    public static String q(Map<String, String> map) {
        return S("/api/turing/mall/comment/friends_review_pic_landing", map);
    }

    public static String r(Map<String, String> map) {
        return S("/api/engels/reviews/anonymous", map);
    }

    public static String s(boolean z, Map<String, String> map) {
        String str;
        if (z) {
            str = "/api/engels/reviews/favor";
        } else {
            str = "/api/engels/reviews/unfavor";
        }
        return S(str, map);
    }

    public static String t(Map<String, String> map) {
        return S("/api/turing/mall/search/search_in_mall", map);
    }

    public static String v() {
        return Q() + "/api/zenon/merge_pay/operate_sku";
    }

    public static String w() {
        return Q() + "/api/zenon/favorite/list/discount_info";
    }

    public static String x() {
        return Q() + "/api/promotion/batch_auto_take_merchant_coupon";
    }

    public static String z(Map<String, String> map) {
        return S("/api/quinn/reviews/append/list", map);
    }

    @Deprecated
    private static String Q() {
        return R();
    }

    private static String R() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }

    public static String y() {
        return "/comm_mall_home.html?";
    }
}
