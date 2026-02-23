package com.xunmeng.pinduoduo.app_apm_page.apm.page;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static final boolean c;
    private static final boolean d;

    static {
        boolean z;
        boolean z2 = false;
        if (!NewAppConfig.debuggable() && !AbTest.instance().isFlowControl("ab_apm_page_pmm_5980", true)) {
            z = false;
        } else {
            z = true;
        }
        c = z;
        d = (NewAppConfig.debuggable() || AbTest.instance().isFlowControl("ab_apm_page_valid_check_5980", false)) ? true : true;
    }

    public static boolean a() {
        return c;
    }

    public static boolean b() {
        return d;
    }
}
