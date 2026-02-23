package com.xunmeng.pinduoduo.image_search.h;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final Long f16470a = 1L;
    public static final Long b = 2L;
    private static boolean e = false;
    private static long f = 0;
    private static long g = 0;
    private static long h = 0;
    private static long i = -1;

    public static void c() {
        e = true;
        if (g == 0) {
            g = System.currentTimeMillis();
        }
    }

    public static void d(Long l) {
        if (e) {
            e = false;
            h++;
            if (l.equals(f16470a) && f == 0) {
                f = h;
                i = System.currentTimeMillis() - g;
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "cur_use_local", Long.toString(com.xunmeng.pinduoduo.aop_defensor.p.c(l)));
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "first_use_local", Long.valueOf(f));
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "first_use_local_time", Long.valueOf(i));
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "report_count", Long.valueOf(h));
                c.a aVar = new c.a();
                aVar.q(90753L);
                aVar.o(hashMap);
                aVar.l(hashMap2);
                ITracker.PMMReport().customReport(aVar.v());
            }
            PLog.logI("ImageSearchFirstCaptureReport", "type: " + l + " count: " + h, "0");
        }
    }
}
