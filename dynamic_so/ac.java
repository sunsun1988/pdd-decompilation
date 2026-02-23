package com.xunmeng.pinduoduo.dynamic_so;

import android.app.PddActivityThread;
import android.util.Log;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac {
    public static void a() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "com.xunmeng.pinduoduo.dynamic_so.DummyDynamicSo");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "biz", "dynamicSo");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "process", PddActivityThread.currentProcessName());
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "stack", Log.getStackTraceString(new Throwable()));
        ITracker.PMMReport().customReport(new c.a().q(91319L).l(hashMap).n(hashMap2).v());
    }
}
