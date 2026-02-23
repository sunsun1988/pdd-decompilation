package com.xunmeng.pinduoduo.sku_checkout.checkout.a;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.checkout_core.a.d;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku.n.k;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static String z = "/api/morgan-quick/confirm/render";

    public static void a(int i) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074W9\u0005\u0007%s", "0", Integer.valueOf(i));
        if (i != 1) {
            if (i != 2) {
                str = "/api/morgan-quick/confirm/render";
            } else {
                str = "/api/morgan/confirm/render/pr_spike";
            }
        } else {
            str = "/api/morgan/confirm/render/spike";
        }
        Logger.logI("CheckoutApi", "setMorganPath path:" + str, "0");
        z = str;
    }

    public static String c() {
        return b() + z;
    }

    public static String d() {
        return b() + "/api/morgan/order/refresh";
    }

    public static String e() {
        return b() + "/order";
    }

    public static String f(String str, String str2, String str3) {
        return "group7.html?group_order_id=" + k.B(str) + "&source_channel=" + k.B(str2) + "&order_sn=" + k.B(str3) + "&ts=" + TimeStamp.getRealLocalTime();
    }

    public static String h(String str, String str2) {
        Uri.Builder appendQueryParameter = new Uri.Builder().path("order.html").appendQueryParameter("order_sn", d.d(str)).appendQueryParameter("type", String.valueOf(0)).appendQueryParameter("ts", String.valueOf(System.currentTimeMillis()));
        if (!TextUtils.isEmpty(str2)) {
            appendQueryParameter.appendQueryParameter("prepay_url", str2);
        }
        return appendQueryParameter.build().toString();
    }

    public static String i() {
        return b() + "/api/zenon/mall/like_and_receive_coupon";
    }

    public static String k(String str, Map<String, String> map) {
        if (str != null && map != null) {
            Uri.Builder buildUpon = r.a(str).buildUpon();
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
            }
            return buildUpon.build().toString();
        }
        return str;
    }

    public static String l() {
        return b() + "/api/kali/certification/living/sdk/create_process_and_validate";
    }

    public static String m() {
        return b() + "/api/elmar/certification/living/query";
    }

    public static String n() {
        return b() + "/api/vancouver/update_address";
    }

    public static String o() {
        return b() + "/api/origenes/mobile_distinct_list";
    }

    public static String p() {
        return b() + "/api/virginia/get_charge_history";
    }

    public static String r() {
        return b() + "/api/hermione/order/pay/later/create";
    }

    public static String s() {
        return b() + "/api/hermione/order/pay/later/status";
    }

    public static String t() {
        return b() + "/api/buffon/kayle/promotion/click/notify";
    }

    public static String u() {
        return b() + "/api/buffon/kayle/promotion/click/notify/issue";
    }

    public static String b() {
        return b.a(NewBaseApplication.getContext());
    }

    public static String g(String str, String str2, String str3, String str4, int i) {
        return r.a(str).buildUpon().appendQueryParameter("group_order_id", k.B(str2)).appendQueryParameter("source_channel", k.B(str3)).appendQueryParameter("order_sn", k.B(str4)).appendQueryParameter("ts", String.valueOf(TimeStamp.getRealLocalTime())).appendQueryParameter("auto_take_merchant_coupon_type", String.valueOf(i)).build().toString();
    }

    public static String j(String str, String str2, String str3, int i, String str4) {
        Uri.Builder buildUpon = r.a(str).buildUpon();
        buildUpon.appendQueryParameter("group_order_id", k.B(str2)).appendQueryParameter("order_sn", k.B(str3)).appendQueryParameter("launch_type", "highlayer").appendQueryParameter("auto_take_merchant_coupon_type", String.valueOf(i));
        if (!TextUtils.isEmpty(str4)) {
            buildUpon.appendQueryParameter("device_language", str4);
        }
        return buildUpon.build().toString();
    }

    public static String q() {
        return "recy_unify_popup.html?component_name=ServiceDialog";
    }

    public static String v() {
        return "wallet_popup_lego.html?lego_type=v8&lego_minversion=5.54.0&minversion=5.54.0&lego_ssr_api=%2Fapi%2Fwallet_popup_lego%2Fget_config%2Fnot_mpu_back";
    }

    public static String w() {
        return "sku_coupon.html?lego_minversion=5.75.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fsku_coupon&rp=0";
    }

    public static String x() {
        return "credit_sign.html?lego_minversion=5.75.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fpdd_order_v2%2Fget_config%2Fcredit_sign&rp=0";
    }

    public static String y() {
        return "txpopup_order_agreement.html";
    }
}
