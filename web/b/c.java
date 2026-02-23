package com.xunmeng.pinduoduo.web.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static void d(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PU\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", map.toString(), com.aimi.android.hybrid.k.a.b(map2.toString()), map3.toString());
        ITracker.PMMReport().customReport(new c.a().q(90781L).l(map).n(map2).o(map3).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).v());
    }

    public static void a(a aVar) {
        long m;
        if (aVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075P4", "0");
            return;
        }
        String o = aVar.o();
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", aVar.t());
        l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(o));
        l.I(hashMap, "header_length_limit", aVar.k());
        l.I(hashMap, "url_length_limit", aVar.l());
        l.I(hashMap, "cookie_length_limit", aVar.m());
        l.I(hashMap, "cookie_count_limit", aVar.n());
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_url", o);
        l.I(hashMap2, "cookie_value", aVar.s());
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "header_length", Long.valueOf(aVar.p()));
        l.I(hashMap3, "url_length", Long.valueOf(aVar.q()));
        if (aVar.s() == null) {
            m = 0;
        } else {
            m = l.m(aVar.s());
        }
        l.I(hashMap3, "cookie_length", Long.valueOf(m));
        l.I(hashMap3, "cookie_count", Long.valueOf(aVar.r()));
        d(hashMap, hashMap2, hashMap3, o);
    }

    public static void b(String str, String str2, m mVar) {
        if (mVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075P6", "0");
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", str);
        if (FileTypeUtils.a(r.a(str2).getPath()) == FileTypeUtils.FileType.html) {
            l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str2));
        }
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_url", str2);
        l.I(hashMap2, "set_cookie_time", b.f25934a);
        l.I(hashMap2, "cookie_name", mVar.a());
        l.I(hashMap2, "cookie_value", mVar.b());
        l.I(hashMap2, "cookie_domain", mVar.f());
        l.I(hashMap2, "expire_date", new Date(mVar.d()).toString());
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "cookie_value_length", Long.valueOf(l.m(mVar.b())));
        d(hashMap, hashMap2, hashMap3, str2);
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_monitor_request_header_and_cookie_6340", false);
    }
}
