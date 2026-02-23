package com.xunmeng.pinduoduo.app_bubble;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Bubble.bubble_interval", com.pushsdk.a.d), 5000L);
    }

    public static long b() {
        if (e.c()) {
            return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Bubble.bubble_ab_show_duration", com.pushsdk.a.d), 5000L);
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Bubble.bubble_show_duration", com.pushsdk.a.d), 5000L);
    }
}
