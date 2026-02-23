package com.xunmeng.pinduoduo.sa.e;

import android.app.PddActivityThread;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static void a(String str, String str2, boolean z, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "track_key", "background_caller");
        l.I(linkedHashMap, "intercept", String.valueOf(z));
        c(linkedHashMap, str, str2, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        l.I(linkedHashMap2, "stack", com.xunmeng.pinduoduo.aop_defensor.f.a(new Exception()));
        d(linkedHashMap, linkedHashMap2, null);
    }

    public static void b(String str, String str2, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "track_key", "long_vibrate");
        c(linkedHashMap, "14", str, str2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        l.I(linkedHashMap2, "vibrate_time", Long.valueOf(j));
        d(linkedHashMap, null, linkedHashMap2);
    }

    private static void c(Map<String, String> map, String str, String str2, String str3) {
        l.I(map, "perm", str);
        l.I(map, "process", PddActivityThread.currentProcessName());
        l.I(map, "caller", str3);
        l.I(map, "method", str2);
    }

    private static void d(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        ITracker.PMMReport().customReport(new c.a().q(91379L).l(map).n(map2).o(map3).v());
    }
}
