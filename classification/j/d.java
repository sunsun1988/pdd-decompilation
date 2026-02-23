package com.xunmeng.pinduoduo.classification.j;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static Boolean d;
    private static Boolean e;

    public static void c() {
        e = null;
    }

    public static boolean a() {
        if (d == null) {
            d = Boolean.valueOf(AbTest.isTrue("ab_app_classification_discard_hot_resp_cache_66000", true));
            Logger.logI("Classification.NAB", "discardHotRespCache: " + d, "0");
        }
        return p.g(d);
    }

    public static boolean b() {
        boolean isTrue = AbTest.isTrue("ab_app_classification_stick_tab_67200", false);
        if (e == null) {
            e = Boolean.valueOf(isTrue);
            Logger.logI("Classification.NAB", "enableStickTab: " + e, "0");
        }
        return p.g(e);
    }
}
