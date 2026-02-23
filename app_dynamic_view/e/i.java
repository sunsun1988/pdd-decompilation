package com.xunmeng.pinduoduo.app_dynamic_view.e;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static boolean a() {
        if (NewAppConfig.debuggable() || AbTest.instance().isFlowControl("ab_template_view_enable_50700", true)) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        if (!NewAppConfig.debuggable() && !AbTest.instance().isFlowControl("ab_template_view_enable_report_error_50700", false)) {
            return false;
        }
        return true;
    }
}
