package com.xunmeng.pinduoduo.goods.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static boolean a() {
        return a.a("ab_goods_detail_service_browser_new_group_6070", false);
    }

    public static boolean b() {
        return a.a("ab_goods_detail_fold_screen_new_6150", false);
    }

    public static boolean c() {
        return a.a("ab_goods_detail_fix_immersion_6150", false);
    }

    public static boolean d() {
        return a.a("ab_goods_detail_fold_state_6180", false);
    }

    public static String e() {
        return a.c("goods_detail_banner_sku_indicator_hot_6680", "0");
    }

    public static boolean h() {
        return AbTest.isTrue("goods_detail_enable_lego_cache_with_MMKV_6980", false);
    }

    public static boolean f() {
        String e = e();
        if (!l.R("1", e) && !l.R("2", e)) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        return l.R("1", e());
    }
}
