package com.xunmeng.pinduoduo.social.mall.b;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String a() {
        return h() + "/api/social/goods/detail/mall/broadcast/list";
    }

    public static String b() {
        return h() + "/api/social/timeline/mall/timeline/get/broadcast";
    }

    public static String c() {
        return h() + "/api/social/timeline/mall/timeline/trigger/like";
    }

    public static String d() {
        return h() + "/api/social/timeline/mall/timeline/cancel/like";
    }

    public static String e() {
        return h() + "/api/diane/feeds/like";
    }

    public static String f() {
        return h() + "/api/diane/feeds/unlike";
    }

    public static String g() {
        return h() + "/api/social/mall/home/tab/rec/broadcast\n";
    }

    private static String h() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }
}
