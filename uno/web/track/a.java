package com.xunmeng.pinduoduo.uno.web.track;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static final boolean f = com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_web_error_track_4700", false);

    public static void e(Page page, int i, String str, Map<String, String> map, String str2) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075tL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", page.o(), Integer.valueOf(i), str, com.aimi.android.hybrid.k.a.b(map.toString()));
        if (f) {
            if (map == null) {
                map = new HashMap<>();
            }
            String D = m.j().D("ab_dns_hook_support_ipv6");
            if (!TextUtils.isEmpty(D)) {
                l.I(map, "ab_dns_hook_support_ipv6", D);
            }
            if (com.xunmeng.pinduoduo.web_url_handler.a.b.a()) {
                l.I(map, "is_ipv6_only", String.valueOf(com.xunmeng.pinduoduo.web_url_handler.a.a.a().b(r.a(page.o()).getHost())));
            }
            com.xunmeng.pinduoduo.common.track.a.a().c(page.m()).i(page.o()).e(g(page)).g(map).d(i).f(str).a(str2).l();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075u8", "0");
    }

    public static void a(Page page, int i) {
        d(page, i, com.pushsdk.a.d, new HashMap());
    }

    public static void b(Page page, int i, Map<String, String> map) {
        d(page, i, com.pushsdk.a.d, map);
    }

    public static void c(Page page, int i, String str) {
        d(page, i, str, new HashMap());
    }

    public static void d(Page page, int i, String str, Map<String, String> map) {
        e(page, i, str, map, com.pushsdk.a.d);
    }

    private static int g(Page page) {
        if (page != null && page.v() != null) {
            return TextUtils.equals(page.v().F(), "meco") ? 30510 : 30511;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075u9", "0");
        return 30511;
    }
}
