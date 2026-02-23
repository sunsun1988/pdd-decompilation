package com.xunmeng.pinduoduo.favorite.a;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Boolean c;

    public static boolean a() {
        if (c == null) {
            c = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_new_fav_api_52700", false));
        }
        return p.g(c);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_add_new_params_api_5700", false);
    }
}
