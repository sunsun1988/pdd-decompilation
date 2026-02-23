package com.xunmeng.pinduoduo.mmkv_apm;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    private static final ConcurrentHashMap<String, String> d = new ConcurrentHashMap<>();
    private static final com.xunmeng.pinduoduo.mmkv.e e = new com.xunmeng.pinduoduo.mmkv.e() { // from class: com.xunmeng.pinduoduo.mmkv_apm.f.1
        @Override // com.xunmeng.pinduoduo.mmkv.e
        public void b(final com.xunmeng.pinduoduo.mmkv.h hVar) {
            final boolean z;
            if (com.xunmeng.pinduoduo.mmkv.i.a(50) != 0 || !TextUtils.isEmpty((String) f.d.putIfAbsent(hVar.c(), hVar.c()))) {
                return;
            }
            final Throwable th = new Throwable();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            final long currentTimeMillis = System.currentTimeMillis() - com.aimi.android.common.build.b.b;
            Logger.logI(com.pushsdk.a.d, "\u0005\u000741F\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hVar.c(), Boolean.valueOf(z), Long.valueOf(currentTimeMillis));
            ThreadPool.getInstance().ioTask(ThreadBiz.STG, "MMKVModuleMonitor#onMMKVLoaded", new Runnable() { // from class: com.xunmeng.pinduoduo.mmkv_apm.f.1.1
                @Override // java.lang.Runnable
                public void run() {
                    f.f(hVar, th, z, currentTimeMillis);
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.mmkv.e
        public void a(com.xunmeng.pinduoduo.mmkv.h hVar) {
        }
    };

    public static void a() {
        d.c.e(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(com.xunmeng.pinduoduo.mmkv.h hVar, Throwable th, boolean z, long j) {
        String str;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "module", hVar.c());
        l.I(hashMap, "business", hVar.a());
        if (hVar.d()) {
            str = "true";
        } else {
            str = "false";
        }
        l.I(hashMap, "multiProcess", str);
        l.I(hashMap, "mainThread", String.valueOf(z));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "callStack", Log.getStackTraceString(th));
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "appRunningMillisTime", Long.valueOf(j));
        ITracker.PMMReport().customReport(new c.a().q(90801L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }
}
