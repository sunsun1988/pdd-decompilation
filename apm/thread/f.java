package com.xunmeng.pinduoduo.apm.thread;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6725a;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f6725a, true, 3296).f1422a) {
            return;
        }
        boolean z = com.xunmeng.pinduoduo.threadpool.b.f22821a;
        Logger.logI("ThreadBadCaseGuard", "initGuard " + z, "0");
        if (z) {
            ThreadPool.getInstance().periodTask(ThreadBiz.HX, "ThreadBadCaseGuard#consumeBadCase", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.thread.f.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6726a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f6726a, false, 3292).f1422a) {
                        return;
                    }
                    while (true) {
                        com.xunmeng.pinduoduo.threadpool.c consumeBadCaseRecord = ThreadPool.getInstance().consumeBadCaseRecord();
                        if (consumeBadCaseRecord != null) {
                            f.c(consumeBadCaseRecord);
                        } else {
                            return;
                        }
                    }
                }
            }, 0L, 60000L);
        }
    }

    public static void c(com.xunmeng.pinduoduo.threadpool.c cVar) {
        StackTraceElement[] stackTrace;
        if (com.android.efix.d.c(new Object[]{cVar}, null, f6725a, true, 3298).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(cVar.a());
        int i = 0;
        for (StackTraceElement stackTraceElement : cVar.b().getStackTrace()) {
            if (l.R("java.util.concurrent.FutureTask", stackTraceElement.getClassName()) && l.R("cancel", stackTraceElement.getMethodName())) {
                return;
            }
            if (i > 5) {
                break;
            }
            i++;
        }
        String stackTraceString = Log.getStackTraceString(cVar.b());
        Logger.logI("ThreadBadCaseGuard", "reportBad " + cVar.a() + " ex:" + stackTraceString, "0");
        l.I(hashMap, "CallStack", stackTraceString);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30063).p("Report Thread Bad Case").o(63400).B(hashMap).F());
    }
}
