package com.xunmeng.pinduoduo.web_auto_recovery;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static final boolean d = com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_auto_recovery_upload_anr", true);

    public static void a(com.xunmeng.pinduoduo.apm.anr.a aVar) {
        if (d && aVar != null) {
            Map<String, String> e = e(aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007687\u0005\u0007%s", "0", e);
            ITracker.PMMReport().customReport(new c.a().q(10250L).l(e).v());
        }
    }

    public static void b(com.xunmeng.pinduoduo.apm.anr.a aVar, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str);
        Map<String, String> e = e(aVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768u\u0005\u0007%s\u0005\u0007%s", "0", hashMap, e);
        ITracker.PMMReport().customReport(new c.a().q(10249L).l(hashMap).n(e).v());
    }

    public static void c(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str);
        l.I(hashMap, "recovery_reason", str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768J\u0005\u0007%s", "0", hashMap);
        ITracker.PMMReport().customReport(new c.a().q(10249L).l(hashMap).v());
    }

    private static Map<String, String> e(com.xunmeng.pinduoduo.apm.anr.a aVar) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "process_name", aVar.f6474a);
        l.I(hashMap, "anr_time", String.valueOf(aVar.b));
        l.I(hashMap, "app_version", aVar.c);
        l.I(hashMap, "usage_duration", String.valueOf(aVar.d));
        l.I(hashMap, "is_foreground", String.valueOf(aVar.e));
        l.I(hashMap, "total_memory", String.valueOf(aVar.g));
        l.I(hashMap, "max_memory", String.valueOf(aVar.h));
        l.I(hashMap, "free_memory", String.valueOf(aVar.i));
        if (aVar.f != null) {
            l.I(hashMap, "main_thread_stack", aVar.f.toString());
        }
        if (aVar.k != null) {
            hashMap.putAll(aVar.k);
        }
        return hashMap;
    }
}
