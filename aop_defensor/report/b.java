package com.xunmeng.pinduoduo.aop_defensor.report;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.f;
import com.xunmeng.pinduoduo.app.ProcessNameUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static void a(String str, Map<String, String> map, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("track_key", "privacy");
        hashMap.put("method", str);
        HashMap hashMap2 = new HashMap();
        map.put("caller", str2);
        c(91331L, hashMap, hashMap2, map);
    }

    public static void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", str);
        hashMap.put("biz", "aop");
        hashMap.put("process", ProcessNameUtil.currentProcessName());
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap3.put("caller", str2);
        hashMap3.put("stack", f.a(new Exception()));
        c(91319L, hashMap, hashMap2, hashMap3);
    }

    private static void c(long j, Map<String, String> map, Map<String, Long> map2, Map<String, String> map3) {
        ITracker.PMMReport().customReport(new c.a().q(j).l(map).o(map2).n(map3).v());
    }
}
