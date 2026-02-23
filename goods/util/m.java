package com.xunmeng.pinduoduo.goods.util;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m {
    private static Long A;
    private static String B;
    private static Float C;
    private static List<String> r;
    private static String s;
    private static Long t;
    private static Integer u;
    private static Long v;
    private static List<Integer> w;
    private static List<Long> x;
    private static Integer y;
    private static Integer z;

    public static List<String> a() {
        if (r == null) {
            r = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("goods.oc_recommend_request_key", "[ \"_oc_trace_mark\", \"_oc_trace_mark_extra\", \"_oc_refer_ad\", \"_x_refer_cpt_ad\", \"_oc_mkt_domain\", \"_oc_mkt_tr_sc\", \"_oc_mkt_tr_token\" ]"), String.class);
        }
        return r;
    }

    public static String b() {
        if (s == null) {
            s = Configuration.getInstance().getConfiguration("goods.rec_products_type", "4");
        }
        return s;
    }

    public static long g() {
        if (t == null) {
            t = Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("goods.goods_detail_back_keep_interval_6040", "604800000"), 604800000L));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(t);
    }

    public static int h() {
        if (u == null) {
            u = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("goods.goods_detail_back_keep_times_6320", "2"), 2));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(u);
    }

    public static long i() {
        if (v == null) {
            v = Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("goods.config_group_free_tips_6080", "5000"), 5000L));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(v);
    }

    public static List<Integer> j() {
        if (w == null) {
            w = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("goods.goods_detail_mall_tag_series_list_6040", "[2]"), Integer.class);
        }
        return w;
    }

    public static List<Long> k() {
        if (x == null) {
            x = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("goods.goods_detail_mall_tag_id_list_6040", "[20001,0,10014,20013,90018]"), Long.class);
        }
        return x;
    }

    public static int l() {
        if (y == null) {
            y = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("goods.config_rank_translation_x_6120", "6"), 6));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(y);
    }

    public static int m() {
        if (z == null) {
            z = Integer.valueOf(ScreenUtil.dip2px(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("goods.config_title_line_extra_6160", "5"), 5) * 0.1f));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(z);
    }

    public static long o() {
        if (A == null) {
            A = Long.valueOf(com.xunmeng.basiccomponent.titan.util.a.b(Configuration.getInstance().getConfiguration("goods.coupon_hint_show_time_6280", "3000"), 3000L));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(A);
    }

    public static String p() {
        if (B == null) {
            B = StringUtil.opt(Configuration.getInstance().getConfiguration("goods.url_reserve_success_rp_6260", "lego_goods_detail_coupon_price_popup_goods_detail_reserve_noti_popup.html?rp=0&lego_type=v8&lego_minversion=5.55.0&lego_ssr_api=/api/goods_detail_coupon_price_popup/get_config/goods_detail_reserve_noti_popup"), "lego_goods_detail_coupon_price_popup_goods_detail_reserve_noti_popup.html?rp=0&lego_type=v8&lego_minversion=5.55.0&lego_ssr_api=/api/goods_detail_coupon_price_popup/get_config/goods_detail_reserve_noti_popup");
        }
        return B;
    }

    public static Float q() {
        if (C == null) {
            C = Float.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.g(Configuration.getInstance().getConfiguration("goods.card_peek_scale_6370", "0.77"), 0.77f));
        }
        return C;
    }

    public static String c() {
        return Configuration.getInstance().getConfiguration("goods.config_lego_promise_url_5800", "legofe_goods_detail_lego_pages_service_promise.html?lego_type=v8&lego_minversion=5.63.0&rp=0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fservice_promise");
    }

    public static String d() {
        return Configuration.getInstance().getConfiguration("goods.config_lego_explain_url_5800", "legofe_goods_detail_lego_pages_activity_explain.html?lego_type=v8&lego_minversion=5.63.0&rp=0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Factivity_explain");
    }

    public static String e() {
        return Configuration.getInstance().getConfiguration("goods.config_lego_goods_property_url_m2_6160", "legofe_goods_detail_lego_m2_pages_goods_property_m2.html?lego_type=v8&lego_minversion=6.15.0&rp=0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_m2_pages%2Fget_config%2Fgoods_property_m2");
    }

    public static String f() {
        return Configuration.getInstance().getConfiguration("goods.config_lego_import_url_5960", "legofe_goods_detail_lego_pages_import_alert.html?lego_type=v8&lego_minversion=5.96.0&rp=0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fimport_alert");
    }

    public static String n() {
        return Configuration.getInstance().getConfiguration("goods.url_unreachable_similar_rec", "per_similar_rec.html");
    }
}
