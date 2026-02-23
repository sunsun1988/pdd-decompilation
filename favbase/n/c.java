package com.xunmeng.pinduoduo.favbase.n;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final String f = "c";

    public static String d() {
        try {
            return new JSONObject(com.xunmeng.pinduoduo.apollo.a.l().y("goodsfav.similar_goods_url", com.pushsdk.a.d)).optString(BaseFragment.EXTRA_KEY_PUSH_URL, "/search_bbk.html?scene=img&bbk_scene=fav_sold_out&goods_id=189161227658&source=10178&self_info=1");
        } catch (Exception e) {
            PLog.logE(f, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return "/search_bbk.html?scene=img&bbk_scene=fav_sold_out&goods_id=189161227658&source=10178&self_info=1";
        }
    }

    public static String e() {
        String str;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("goodsfav.platform_lego_url", com.pushsdk.a.d);
        if (a.z()) {
            str = "legofe_goods_coupon_layer_favor_list_discount_layer.html?lego_type=v8&lego_minversion=6.12.0&rp=0&lego_ssr_api=%2Fapi%2Fgoods_coupon_layer%2Fget_config%2Ffavor_list_discount_layer";
        } else {
            str = "lego_template_scene.html?lego_minversion=5.78.0&lego_type=v8&lego_ssr_api=/api/lego_template_scene/get_config/common_coupon_list";
        }
        try {
            str = new JSONObject(y).optString(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        } catch (Exception e) {
            PLog.logE(f, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        String str2 = f;
        Logger.logI(str2, "url=" + str, "0");
        return str;
    }

    public static long a() {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.apollo.a.l().y("goodsfav.weak_wetwork_threshold", "{ \"weak_network_threshold\": 300 }")).getLong("weak_network_threshold");
        } catch (JSONException e) {
            PLog.logE(f, e.getMessage(), "0");
            return 300L;
        }
    }

    public static long b() {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.apollo.a.l().y("goodsfav.batch_delete_threshold", "{ \"batch_delete_threshold\": 800 }")).getLong("batch_delete_threshold");
        } catch (JSONException e) {
            PLog.logE(f, e.getMessage(), "0");
            return 800L;
        }
    }

    public static long c() {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.apollo.a.l().y("goodsfav.wait_time_threshold", "{ \"take_coupon_threshold\": 300 }")).getLong("take_coupon_threshold");
        } catch (JSONException e) {
            PLog.logE(f, e.getMessage(), "0");
            return 300L;
        }
    }
}
