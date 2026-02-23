package com.xunmeng.pinduoduo.category.e;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private static Boolean d;

    public static boolean a() {
        if (d == null) {
            boolean z = false;
            d = Boolean.valueOf((com.xunmeng.pinduoduo.apollo.a.l().s("app_category_failed_remove_lego_ab_5860", false) || NewAppConfig.debuggable()) ? true : true);
        }
        return p.g(d);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_category_report_pmm_6220", false);
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_category_share_param_6230", false);
    }
}
