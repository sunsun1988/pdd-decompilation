package com.xunmeng.pinduoduo.util;

import android.app.Activity;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    private static final boolean d = com.xunmeng.pinduoduo.e.e.c("ab_app_status_report_stop_bad_case_6410", false);

    public static void a(Activity activity, final int i) {
        if (d && !a.d(activity)) {
            final String obj = activity.toString();
            final int q = com.xunmeng.pinduoduo.aop_defensor.l.q(activity);
            ThreadPool.getInstance().ioTask(ThreadBiz.PddUI, "PopupLifecycleManager#reportFrontChangeCountException", new Runnable() { // from class: com.xunmeng.pinduoduo.util.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.b(q, i, obj);
                }
            });
        }
    }

    public static void b(int i, int i2, String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "frontChangeCount", i2 + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "activityInfo", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "activityHashCode", i + com.pushsdk.a.d);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(100277).o(10001).B(hashMap).F());
    }

    public static void c(Throwable th) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().v(th);
    }
}
