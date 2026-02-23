package com.xunmeng.pinduoduo.threadpool;

import android.os.Looper;
import com.xunmeng.core.log.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class bb {
    public static long b;
    private static final boolean o = a.b("ab_thread_task_61000", true);
    private static final AtomicInteger p = new AtomicInteger(1);
    private static final ConcurrentHashMap<ThreadBiz, AtomicInteger> q = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<SubThreadBiz, AtomicInteger> r = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<SubThreadBiz, AtomicInteger> s = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Long, ba> t = new ConcurrentHashMap<>();
    private static final long u = Looper.getMainLooper().getThread().getId();

    /* renamed from: a  reason: collision with root package name */
    public static final ba f22824a = new ba();
    private static final ba v = new ba();

    public static void d(ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (ClassCastException e) {
            Logger.e("ThreadUtils", "allowCoreThreadTimeOut exception", e);
            try {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            } catch (Throwable th) {
                Logger.e("ThreadUtils", "allowCoreThreadTimeOut second exception", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(ThreadBiz threadBiz, String str) {
        return threadBiz.getShortName() + "#" + str;
    }

    public static String e(ThreadBiz threadBiz, String str, int i) {
        return threadBiz.name() + "#" + str + "#" + i;
    }

    public static int f(SubThreadBiz subThreadBiz) {
        ConcurrentHashMap<SubThreadBiz, AtomicInteger> concurrentHashMap = r;
        AtomicInteger atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, subThreadBiz);
        if (atomicInteger == null) {
            concurrentHashMap.putIfAbsent(subThreadBiz, new AtomicInteger(1));
            atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, subThreadBiz);
        }
        if (atomicInteger == null) {
            return 1;
        }
        return atomicInteger.getAndIncrement();
    }

    public static int g(SubThreadBiz subThreadBiz) {
        ConcurrentHashMap<SubThreadBiz, AtomicInteger> concurrentHashMap = s;
        AtomicInteger atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, subThreadBiz);
        if (atomicInteger == null) {
            concurrentHashMap.putIfAbsent(subThreadBiz, new AtomicInteger(1));
            atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, subThreadBiz);
        }
        if (atomicInteger == null) {
            return 1;
        }
        return atomicInteger.getAndIncrement();
    }

    public static int h(ThreadBiz threadBiz) {
        ConcurrentHashMap<ThreadBiz, AtomicInteger> concurrentHashMap = q;
        AtomicInteger atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        if (atomicInteger == null) {
            concurrentHashMap.putIfAbsent(threadBiz, new AtomicInteger(1));
            atomicInteger = (AtomicInteger) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, threadBiz);
        }
        if (atomicInteger == null) {
            return 1;
        }
        return atomicInteger.getAndIncrement();
    }

    public static int i() {
        return p.incrementAndGet();
    }

    public static void j(long j, int i, String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.J(aw.b, Integer.valueOf(i), Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.J(aw.c, Long.valueOf(j), Integer.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.J(aw.d, Integer.valueOf(i), str);
    }

    public static boolean k(Runnable runnable) {
        if ((runnable instanceof an) && ((an) runnable).isNoLog()) {
            return true;
        }
        return false;
    }

    public static String l(Runnable runnable) {
        if (runnable instanceof an) {
            return ((an) runnable).getSubName();
        }
        return null;
    }

    public static ba m(long j) {
        ba baVar;
        if (j == u) {
            baVar = f22824a;
        } else if (j == b) {
            baVar = v;
        } else {
            baVar = (ba) com.xunmeng.pinduoduo.aop_defensor.l.g(t, Long.valueOf(j));
        }
        if (baVar != null) {
            return baVar.d();
        }
        return null;
    }

    public static void n(long j, String str, String str2) {
        ba baVar;
        if (!o) {
            return;
        }
        if (j == u) {
            baVar = f22824a;
        } else if (j == b) {
            baVar = v;
        } else {
            ConcurrentHashMap<Long, ba> concurrentHashMap = t;
            ba baVar2 = (ba) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, Long.valueOf(j));
            if (baVar2 == null) {
                w.b("ThreadUtils", "thread start task:" + str);
                concurrentHashMap.putIfAbsent(Long.valueOf(j), new ba());
                baVar = (ba) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, Long.valueOf(j));
            } else {
                baVar = baVar2;
            }
        }
        baVar.c(str, str2);
    }
}
