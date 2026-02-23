package com.xunmeng.pinduoduo.base_pinbridge;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    public static void a(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "30107", str);
        ITracker.PMMReport().customReport(new c.a().q(90468L).l(hashMap).v());
    }
}
