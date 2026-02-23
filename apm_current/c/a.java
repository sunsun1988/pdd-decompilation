package com.xunmeng.pinduoduo.apm_current.c;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a(float f) {
        Logger.logI("Pdd.ApmBatteryReporter", "reportCurrentInfo:" + f, "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "current", Float.valueOf(f));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "sdk_ver", Long.valueOf(Build.VERSION.SDK_INT));
        ITracker.PMMReport().customReport(new c.a().q(70178L).p(hashMap).o(hashMap2).v());
    }
}
