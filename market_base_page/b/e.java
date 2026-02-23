package com.xunmeng.pinduoduo.market_base_page.b;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static boolean a() {
        if (!NewAppConfig.debuggable() && !AbTest.instance().isFlowControl("ab_widget_enable_add_x_params_6230", false)) {
            return false;
        }
        return true;
    }

    public static boolean b(String str, boolean z) {
        String str2;
        m j = m.j();
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        return l.S("true", j.y(str, str2));
    }
}
