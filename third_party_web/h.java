package com.xunmeng.pinduoduo.third_party_web;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web_util.s;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {
    private static final boolean c = com.xunmeng.pinduoduo.apollo.a.l().s("ab_third_party_web_error_track_6320", false);

    public static void b(Page page, int i, String str, Map<String, String> map, String str2) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u000757r\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", page.o(), Integer.valueOf(i), str, map);
        if (c) {
            d(page, i, str, map, str2, e(page));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757s", "0");
        }
    }

    public static void a(Page page, int i, String str, Map<String, String> map) {
        b(page, i, str, map, com.pushsdk.a.d);
    }

    private static void d(Page page, int i, String str, Map<String, String> map, String str2, int i2) {
        if (map == null) {
            map = new HashMap<>();
        }
        String D = com.xunmeng.pinduoduo.arch.config.m.j().D("ab_dns_hook_support_ipv6");
        if (!TextUtils.isEmpty(D)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "ab_dns_hook_support_ipv6", D);
        }
        com.xunmeng.pinduoduo.common.track.a.a().c(page.m()).i(page.o()).e(i2).g(map).d(i).f(str).a(str2).l();
    }

    private static int e(Page page) {
        if (TextUtils.equals(s.b(page), "meco")) {
            return 100247;
        }
        return 100248;
    }
}
