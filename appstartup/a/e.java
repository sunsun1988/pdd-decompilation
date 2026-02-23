package com.xunmeng.pinduoduo.appstartup.a;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f8083a;

    @Override // java.lang.Runnable
    public void run() {
        synchronized (e.class) {
            if (f8083a) {
                return;
            }
            f8083a = true;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.basekit.b.a.a(hashMap);
            l.I(hashMap, "consume", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            HashMap hashMap2 = new HashMap();
            a.a(hashMap2);
            ITracker.PMMReport().customReport(new c.a().q(10077L).l(hashMap2).n(hashMap).v());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lF", "0");
        }
    }
}
