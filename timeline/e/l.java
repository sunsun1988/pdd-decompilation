package com.xunmeng.pinduoduo.timeline.e;

import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {
    public static void a() {
        if (com.xunmeng.pinduoduo.social.common.n.a.d().i()) {
            com.xunmeng.pinduoduo.social.common.n.a.d().g(false);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            new h().a();
            new a().a();
            new k().a();
            PLog.logI("PxqBoost", "invoke: cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
        }
    }
}
