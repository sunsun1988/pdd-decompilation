package com.xunmeng.pinduoduo.web.j;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class v {
    private static void f(final Map<String, String> map, final Map<String, String> map2, final Map<String, Long> map3, final String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(map), String.valueOf(map2), String.valueOf(map3));
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCustomPageConfigReportUtil#report", new Runnable(map, map2, map3, str) { // from class: com.xunmeng.pinduoduo.web.j.w

            /* renamed from: a  reason: collision with root package name */
            private final Map f25996a;
            private final Map b;
            private final Map c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                Map map4 = this.f25996a;
                ITracker.PMMReport().customReport(new c.a().l(map4).n(this.b).o(this.c).q(90890L).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(r3)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(this.d)).v());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25996a = map;
                this.b = map2;
                this.c = map3;
                this.d = str;
            }
        });
    }

    public static void a(String str, long j, boolean z, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "parse_config_demand");
        if (z) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_path_on_config", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "parse_config_demand_page_path", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "parse_page_config_time_cost_micro", Long.valueOf(j));
        f(hashMap, hashMap2, hashMap3, str2);
    }

    public static void b(String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "use_page_config");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "use_page_config_url", str);
        f(hashMap, null, null, str);
    }

    public static void c(long j, String str) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "route_process");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "route_process_time_cost", Long.valueOf(j));
        f(hashMap, null, hashMap2, str);
    }

    public static void d(String str, long j, String str2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "get_page_config");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "get_page_config_page_path", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "get_page_config_time_cost", Long.valueOf(j));
        f(hashMap, hashMap2, hashMap3, str2);
    }
}
