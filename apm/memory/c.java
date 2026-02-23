package com.xunmeng.pinduoduo.apm.memory;

import android.content.Context;
import android.util.Log;
import com.aimi.android.common.util.k;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.alloc.BigAllocMonitor;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static long d = 5242880;
    private static final AtomicInteger e = new AtomicInteger(0);
    private static final com.xunmeng.pinduoduo.apm.alloc.a.a f = d.b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(final long j) {
        Logger.logI("BigObjectMonitor", "onBigAlloc " + j, "0");
        if (e.incrementAndGet() <= 5) {
            final IllegalStateException illegalStateException = new IllegalStateException("BigObjectMonitor - " + j + " Bytes");
            ThreadPool.getInstance().ioTask(ThreadBiz.HX, "BigObjectMonitor#Report", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.memory.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.b(j, illegalStateException);
                }
            });
            return;
        }
        h();
    }

    private static void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VD", "0");
        BigAllocMonitor.a().d();
    }

    public static void a(Context context) {
        String configuration = Configuration.getInstance().getConfiguration("app_apm.memory_big_object_threshold", "5");
        Logger.logI("BigObjectMonitor", "init config:" + configuration, "0");
        try {
            d = Long.parseLong(configuration) * 1024 * 1024;
        } catch (Throwable unused) {
        }
        long j = d;
        if (j >= 104857600 || j <= 1048576) {
            d = 5242880L;
        }
        g(context);
    }

    public static void b(long j, Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        Logger.logI("BigObjectMonitor", "report size: " + j + " stack: " + stackTraceString, "0");
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(com.pushsdk.a.d);
        l.I(hashMap, "allocSize", sb.toString());
        com.xunmeng.pinduoduo.apm.crash.core.a.l().E(th, "BigAlloc", hashMap);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "allocSize", j + com.pushsdk.a.d);
        l.I(hashMap2, "stacks", stackTraceString);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30507).B(hashMap2).o(62800).F());
    }

    private static void g(final Context context) {
        boolean b = BigAllocMonitor.a().b(new com.xunmeng.pinduoduo.apm.alloc.a.b() { // from class: com.xunmeng.pinduoduo.apm.memory.c.2
            @Override // com.xunmeng.pinduoduo.apm.alloc.a.b
            public boolean a(String str) {
                if (k.r(context, str)) {
                    try {
                        k.n(context, str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VC\u0005\u0007%s", "0", str);
                        return true;
                    } catch (Throwable unused) {
                        return false;
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                com.xunmeng.pinduoduo.dynamic_so.d.i(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.apm.memory.c.2.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str2, String str3) {
                        Object[] objArr = new Object[2];
                        objArr[0] = str2;
                        if (str3 == null) {
                            str3 = com.pushsdk.a.d;
                        }
                        objArr[1] = str3;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071VZ\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Vy\u0005\u0007%s", "0", str2);
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                }, false);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.apm.alloc.a.b
            public boolean b(String str) {
                return true;
            }
        }, d);
        Logger.logI("BigObjectMonitor", "beginMonitor success:" + b, "0");
        if (b) {
            BigAllocMonitor.a().c(f);
        }
    }
}
