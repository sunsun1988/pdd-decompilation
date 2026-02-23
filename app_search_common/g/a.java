package com.xunmeng.pinduoduo.app_search_common.g;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean e;
    private static Boolean f;
    private static Boolean g;

    public static void d() {
        f = null;
        g = null;
    }

    public static boolean a() {
        if (e == null) {
            e = Boolean.valueOf(AbTest.instance().isFlowControl("ab_search_common_history_opt_65300", false));
            Logger.logI("Pdd.SearchCommon.ABTest", "enableHistoryOpt: " + e, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(e);
    }

    public static boolean b() {
        if (f == null) {
            f = Boolean.valueOf(AbTest.isTrue("ab_search_query_ui_modify_68700", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(f);
    }

    public static boolean c() {
        if (g == null) {
            g = Boolean.valueOf(AbTest.isTrue("ab_search_query_req_69100", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(g);
    }
}
