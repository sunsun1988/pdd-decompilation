package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.z;
import com.xunmeng.pinduoduo.util.ad;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    private static Boolean c;

    public static String a(String str) {
        try {
            return ad.a(com.xunmeng.pinduoduo.basekit.commonutil.b.b(str));
        } catch (NumberFormatException unused) {
            return "0:00";
        }
    }

    public static boolean b() {
        if (z.a()) {
            return false;
        }
        if (c == null) {
            c = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_video_switch_5840", false));
        }
        return p.g(c);
    }
}
