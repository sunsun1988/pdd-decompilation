package com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.c_push;

import com.xunmeng.pinduoduo.market_ad_common.util.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PluginDauUtils {
    public static boolean hasDauToday() {
        return hasDauOnDaysBefore(0);
    }

    public static boolean hasAppOpenedOnDaysBefore(int i) {
        return a.a().b(i);
    }

    public static boolean hasAppOpenedToday() {
        return a.a().c();
    }

    public static boolean hasDauOnDaysBefore(int i) {
        return a.a().e(i);
    }

    public static boolean hasPassedClock(int i) {
        return a.a().f(i);
    }
}
