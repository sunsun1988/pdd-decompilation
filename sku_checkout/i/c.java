package com.xunmeng.pinduoduo.sku_checkout.i;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_init_time_out_5670", "1500"), 1500L);
    }

    public static long b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_ordering_time_out_5690", "4000"), 4000L);
    }

    public static int c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_low_height_5760", "1404"), 1404);
    }

    public static int d() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_low_width_5960", "720"), 720);
    }

    public static List<Integer> e() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_repay_windows_white_payment_type_list_5760", "[10]"), Integer.class);
    }

    public static List<String> f() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_pay_extend_map_key_list_5770", "[pay_strategy,sku_back_pop_window]"), String.class);
    }

    public static long g() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_old_for_new_msg_delay_5890", "2000"), 2000L);
    }

    public static long h() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_old_for_new_check_delay_time_5890", "200"), 200L);
    }

    public static long i() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_create_order_loading_delay_time_6270", "2000"), 2000L);
    }

    public static List<Integer> j() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("checkout.app_sku_checkout_morgan_failed_check_front_action_6490", "[1022,1016,1017]"), Integer.class);
    }
}
