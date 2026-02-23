package com.xunmeng.pinduoduo.comment.c;

import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static String e;
    private static String f;
    private static String g;
    private static String h;

    public static void d() {
        e = null;
        f = null;
        g = null;
        h = null;
    }

    public static void a(String str, String str2) {
        e = str;
        f = str2;
        h = str2 + com.aimi.android.common.stat.c.l();
    }

    public static EventTrackSafetyUtils.Builder c() {
        return EventTrackSafetyUtils.with(NewBaseApplication.c()).append("page_name", e).append("page_sn", f).append("order_sn", g).append("page_id", h);
    }

    public static void b(String str) {
        g = str;
    }
}
