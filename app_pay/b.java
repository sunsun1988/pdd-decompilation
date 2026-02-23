package com.xunmeng.pinduoduo.app_pay;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static List<String> i() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("Payment.wallet_pass_through_param_keys", Arrays.asList("change_card_pay", "merchant_trade_no", "pap_pay_fail_code", "front_extra_params", "pay_open_rec_bank_code", "wormhole_extend_map_info", "wallet_dis_language").toString()), String.class);
    }

    public static List<String> j() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("Payment.prepay_url_white_list", JSONFormatUtils.toJson(Arrays.asList("/order/prepay", "/api/van-spike/prepay", "/api/van-spike/prepay1", "/api/van-spike/prepay2", "/api/van-spike/prepay3", "/api/van-spike/prepay4", "/api/van-spike/prepay5", "/api/van-spike/prepay6", "/api/van-spike/prepay7", "/api/van-spike/prepay8", "/api/van-spike/prepay9", "/api/van-spike/prepay10", "/api/van-spike/pr_prepay"))), String.class);
    }

    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.wx_sign_delayed_time", "500"), 500L);
    }

    public static long b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.alipay_sdk_delayed_time", "500"), 500L);
    }

    public static long c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.wechat_sdk_delayed_time", "500"), 500L);
    }

    public static long d() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.default_overtime", "4000"), 4000L);
    }

    public static long e() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.wechat_activity_result_time", "2000"), 2000L);
    }

    public static long f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Payment.local_time_diff_5010", "1800"), 1800L);
    }

    public static String g() {
        return Configuration.getInstance().getConfiguration("Payment.alipay_forbid_download_urls", com.pushsdk.a.d);
    }

    public static List<Integer> h() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("Payment.types_keep_icon", null), Integer.class);
    }
}
