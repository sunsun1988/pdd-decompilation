package com.xunmeng.pinduoduo.event_impl.n;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static long a() {
        return Math.max(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("event_tracker.secure_token_refresh_interval", null), 172800000L), 3600000L);
    }

    public static int b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("event_tracker.secure_stack_level", null), 3);
    }
}
