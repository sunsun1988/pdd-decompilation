package com.xunmeng.pinduoduo.xlog_wrapper;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.tencent.mars.xlog.XLogListenerManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    private static volatile g d;
    private static AtomicBoolean e = new AtomicBoolean(false);

    public static g a() {
        if (d == null) {
            synchronized (g.class) {
                if (d == null) {
                    d = new g();
                }
            }
        }
        return d;
    }

    public void b(final Application application) {
        XLogListenerManager.ILogListener iLogListener;
        try {
            if (com.aimi.android.common.build.a.f883a && e.compareAndSet(false, true) && (iLogListener = (XLogListenerManager.ILogListener) Class.forName("com.xunmeng.pinduoduo.xlog_debug.DebugXlogListener").newInstance()) != null) {
                XLogListenerManager.registeredLogListener(iLogListener);
                Log.i("XlogInitTask", "registeredLogListener debugXlogListener");
            }
        } catch (Throwable unused) {
        }
        ThreadPool.getInstance().singleTask(ThreadBiz.Network, "XlogInitTask#checkXlog", new Runnable() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.g.1
            @Override // java.lang.Runnable
            public void run() {
                g.this.c(application);
            }
        });
    }

    public void c(final Context context) {
        boolean z;
        if (PLog.getXlogInitStatus() != PLog.RET_LOAD_LIB_SUCCESS) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            if (com.aimi.android.common.util.k.s(context, "marsxlog", true)) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (!NewAppConfig.c() && !NewAppConfig.debuggable()) {
                    z = false;
                } else {
                    z = true;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dJ\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.be.b.c(context, com.aimi.android.common.build.b.c, z)), Long.valueOf(elapsedRealtime2));
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dK", "0");
            ArrayList arrayList = new ArrayList();
            arrayList.add("marsxlog");
            com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.g.2
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076dE\u0005\u0007%d", "0", Long.valueOf(elapsedRealtime3));
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "isSuccess", "false");
                    l.I(hashMap, "libName", str);
                    l.I(hashMap, "commitId", com.aimi.android.common.build.a.o);
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "errorMsg", str2);
                    l.I(hashMap2, "processName", com.aimi.android.common.build.b.c);
                    HashMap hashMap3 = new HashMap();
                    l.I(hashMap3, Consts.DURATION, Long.valueOf(elapsedRealtime3));
                    ITracker.cmtKV().E(11059L, hashMap, hashMap2, hashMap3);
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    boolean z2;
                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (!NewAppConfig.c() && !NewAppConfig.debuggable()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    int c = com.xunmeng.pinduoduo.be.b.c(context, com.aimi.android.common.build.b.c, z2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076dD\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(elapsedRealtime3), Integer.valueOf(c));
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "libName", str);
                    l.I(hashMap, "isSuccess", "true");
                    l.I(hashMap, "commitId", com.aimi.android.common.build.a.o);
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, Consts.DURATION, Long.valueOf(elapsedRealtime3));
                    HashMap hashMap3 = new HashMap();
                    l.I(hashMap3, "processName", com.aimi.android.common.build.b.c);
                    l.I(hashMap3, "xlogRet", String.valueOf(c));
                    ITracker.cmtKV().E(11059L, hashMap, hashMap3, hashMap2);
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z2, List list) {
                    v.a(this, z2, list);
                }
            });
        }
    }

    private g() {
    }
}
