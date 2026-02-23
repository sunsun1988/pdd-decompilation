package com.xunmeng.pinduoduo.float_window_base.b;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static long a() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("float_window.wait_check_permission", "120"));
        if (a2 <= 0) {
            a2 = 120;
        }
        return a2 * 1000;
    }
}
