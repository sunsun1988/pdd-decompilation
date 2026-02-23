package com.xunmeng.pinduoduo.vita.adapter.preload;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.arch.vita.utils.f;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static void a(String str, String str2, String str3) {
        b(str, str2, str3, com.pushsdk.a.d);
    }

    public static void b(String str, String str2, String str3, String str4) {
        c(str, str2, str3, str4, -1L);
    }

    public static void c(String str, String str2, String str3, String str4, long j) {
        Map<String, Long> map;
        Map<String, String> c = q.a("eventType", str3).b("compId", f.a(str2)).b("pageSn", str).b("result", str4).c();
        if (j != -1) {
            map = q.a("costTime", Long.valueOf(j)).c();
        } else {
            map = null;
        }
        ITracker.PMMReport().customReport(new c.a().q(91158L).l(c).o(map).v());
    }
}
