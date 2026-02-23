package com.xunmeng.pinduoduo.wallet;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {
    public static void a(int i) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricId", String.valueOf(i));
        ITracker.PMMReport().customReport(new c.a().q(90473L).l(hashMap).v());
    }
}
