package com.xunmeng.pinduoduo.app_badge.a;

import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String c(String str) {
        return b(true, str);
    }

    public static <T> boolean a(Collection<T> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static String b(boolean z, String str) {
        if (z) {
            return "pdd_badge_" + com.aimi.android.common.auth.b.g() + "_" + str;
        }
        return "pdd_badge__" + str;
    }

    public static boolean d(String str) {
        if (com.aimi.android.common.auth.b.K()) {
            return !b.d.contains(str);
        }
        return b.d.contains(str);
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("app_badge_home_tab_change_count_switch", true);
    }
}
