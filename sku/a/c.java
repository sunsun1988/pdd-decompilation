package com.xunmeng.pinduoduo.sku.a;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static String e() {
        return AbTest.getStringValue("checkout.sku_warn_failed_enable_list_6720", "[41003,41006,46050,71007]");
    }

    public static long f() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(AbTest.getStringValue("checkout.sku_checkout_detain_interval_6970", "86400000"), 86400000L);
    }

    public static int a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("goods.sku_max_item_height", "33"));
    }

    public static String b() {
        return com.xunmeng.pinduoduo.apollo.a.l().y("goods.sku_open_button_disallow", "[1]");
    }

    public static long c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apollo.a.l().y("goods.sku_auto_take_coupon_time_out", "300"));
    }

    public static int d() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("goods.sku_max_elder_item_height", "38"));
    }
}
