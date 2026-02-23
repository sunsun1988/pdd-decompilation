package com.xunmeng.pinduoduo.sa.aop;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.util.n;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static ConcurrentHashMap<String, Pair<AtomicInteger, List<Integer>>> e = new ConcurrentHashMap<>();
    private static boolean f;
    private static volatile boolean g;

    static {
        boolean z;
        if (!e.c("ab_statistic_bind_service_6440", false) && com.aimi.android.common.build.a.Y()) {
            z = false;
        } else {
            z = true;
        }
        f = z;
        g = false;
    }

    public static ComponentName a(Context context, Intent intent, String str) {
        h(intent, str, "startService");
        return context.startService(intent);
    }

    public static ComponentName b(Context context, Intent intent, String str) {
        h(intent, str, "startForegroundService");
        return context.startForegroundService(intent);
    }

    public static boolean c(Context context, Intent intent, ServiceConnection serviceConnection, int i, String str) {
        h(intent, str, "bindService");
        if (context != null && intent != null) {
            i(serviceConnection, str);
            return context.bindService(intent, serviceConnection, i);
        }
        return false;
    }

    private static void h(final Intent intent, final String str, final String str2) {
        if (intent != null && com.xunmeng.pinduoduo.sensitive_api_impl.c.x() && !com.aimi.android.common.build.b.i() && !n.d(NewBaseApplication.getContext(), com.aimi.android.common.build.a.b)) {
            final Throwable th = new Throwable(h.h("%s start main process by %s", str, str2));
            ThreadPool.getInstance().ioTask(ThreadBiz.SA, "StartServiceAop#collectStartService", new Runnable() { // from class: com.xunmeng.pinduoduo.sa.aop.c.1
                @Override // java.lang.Runnable
                public void run() {
                    ResolveInfo resolveInfo;
                    try {
                        resolveInfo = NewBaseApplication.c().getPackageManager().resolveService(intent, 0);
                    } catch (Exception e2) {
                        Logger.e("Pdd.StartServiceAop", e2);
                        resolveInfo = null;
                    }
                    if (resolveInfo != null && resolveInfo.serviceInfo != null && TextUtils.equals(resolveInfo.serviceInfo.processName, com.aimi.android.common.build.a.b)) {
                        d.b(th, resolveInfo.serviceInfo.name, "service", str, str2, com.xunmeng.pinduoduo.sensitive_api_impl.c.y());
                    }
                }
            });
        }
    }

    private static void i(ServiceConnection serviceConnection, String str) {
        if (serviceConnection == null) {
            return;
        }
        Logger.logI("Pdd.StartServiceAop", "bindService:" + str, "0");
        if (!f) {
            return;
        }
        Pair pair = (Pair) l.g(e, str);
        if (pair == null) {
            pair = Pair.create(new AtomicInteger(0), new ArrayList());
        }
        l.J(e, str, pair);
        ((AtomicInteger) pair.first).getAndIncrement();
        ((List) pair.second).add(Integer.valueOf(l.q(serviceConnection)));
        if (!g && m() >= j()) {
            g = true;
            k();
        }
    }

    private static void k() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "total_count", Long.valueOf(m()));
        for (String str : e.keySet()) {
            Pair pair = (Pair) l.g(e, str);
            if (pair != null) {
                l.I(hashMap, str, Long.valueOf(((AtomicInteger) pair.first).get()));
            }
        }
        HashMap hashMap2 = new HashMap();
        float l = l();
        l.I(hashMap2, "pdd_hour", Float.valueOf(l));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074IJ\u0005\u0007%s\u0005\u0007%s", "0", hashMap.toString(), Float.valueOf(l));
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().C(hashMap).D(hashMap2).q(30310).o(-10003).F());
    }

    private static int m() {
        int i = 0;
        for (Pair<AtomicInteger, List<Integer>> pair : e.values()) {
            i += ((AtomicInteger) pair.first).get();
        }
        return i;
    }

    private static void n(ServiceConnection serviceConnection, String str) {
        if (serviceConnection == null) {
            return;
        }
        Logger.logI("Pdd.StartServiceAop", "unbindService:" + str, "0");
        if (!f) {
            return;
        }
        for (Pair<AtomicInteger, List<Integer>> pair : e.values()) {
            AtomicInteger atomicInteger = (AtomicInteger) pair.first;
            ListIterator listIterator = ((List) pair.second).listIterator();
            while (listIterator.hasNext()) {
                Integer num = (Integer) listIterator.next();
                if (num != null && p.b(num) == l.q(serviceConnection)) {
                    atomicInteger.getAndDecrement();
                    listIterator.remove();
                }
            }
        }
    }

    public static void d(Context context, ServiceConnection serviceConnection, String str) {
        n(serviceConnection, str);
        context.unbindService(serviceConnection);
    }

    private static int j() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("app_apm.bind_service_count_threshold", "100"));
        if (a2 <= 0) {
            return 100;
        }
        return a2;
    }

    private static float l() {
        return new BigDecimal((((float) com.aimi.android.common.build.b.h()) * 1.0f) / 3600000.0f).setScale(2, RoundingMode.HALF_UP).floatValue();
    }
}
