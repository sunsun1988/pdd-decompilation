package com.xunmeng.pinduoduo.net_adapter.hera;

import android.os.SystemClock;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.net_base.hera.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18245a;
    public static ConcurrentHashMap<String, Long> b = new ConcurrentHashMap<>();

    public static boolean c(Type type) {
        e c = d.c(new Object[]{type}, null, f18245a, true, 9926);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (type != null) {
            try {
                return b.containsKey(type.toString());
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static Long d(String str) {
        long j;
        e c = d.c(new Object[]{str}, null, f18245a, true, 9928);
        if (c.f1422a) {
            return (Long) c.b;
        }
        if (str != null) {
            try {
                Long l = (Long) l.g(b, str);
                if (l != null) {
                    j = l.longValue();
                } else {
                    j = 0;
                }
                return Long.valueOf(j);
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public static void e(final Type type) {
        if (!d.c(new Object[]{type}, null, f18245a, true, 9929).f1422a && c.c() && type != null) {
            try {
                final String obj = type.toString();
                if (b.putIfAbsent(obj, 0L) == null) {
                    final long nanoTime = System.nanoTime();
                    ThreadPool.getInstance().ioTask(ThreadBiz.Network, "GsonAccelerator#AsyncGsonPreheating", new Runnable() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.a.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f18246a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (d.c(new Object[0], this, f18246a, false, 9927).f1422a) {
                                return;
                            }
                            try {
                                long nanoTime2 = System.nanoTime() - nanoTime;
                                long nanoTime3 = System.nanoTime();
                                JSONFormatUtils.getGson().getAdapter(TypeToken.get(type));
                                a.b.put(obj, Long.valueOf(SystemClock.elapsedRealtime()));
                                long nanoTime4 = System.nanoTime() - nanoTime3;
                                Logger.logI("GsonAccelerator", "AsyncGsonPreheating: type:" + obj + "  cost:" + nanoTime4 + "  threadCost:" + nanoTime2, "0");
                            } catch (Throwable th) {
                                Logger.logE("GsonAccelerator", "AsyncGsonPreheating:e:" + l.r(th), "0");
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.logE("GsonAccelerator", "gsonPreheating:e:" + l.r(th), "0");
            }
        }
    }

    public static void f(Type type) {
        String str;
        if (!d.c(new Object[]{type}, null, f18245a, true, 9930).f1422a && c.c()) {
            try {
                long nanoTime = System.nanoTime();
                if (!ThreadPool.isMainThread()) {
                    if (type != null) {
                        String obj = type.toString();
                        if (b.putIfAbsent(obj, 0L) == null) {
                            JSONFormatUtils.getGson().getAdapter(TypeToken.get(type));
                            b.put(obj, Long.valueOf(SystemClock.elapsedRealtime()));
                            Logger.logI("GsonAccelerator", "syncGsonPreheating: type:" + obj + "  cost:" + (System.nanoTime() - nanoTime), "0");
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("ignore this GsonPreheating ,because in mainthread :type:");
                if (type != null) {
                    str = type.toString();
                } else {
                    str = "null";
                }
                sb.append(str);
                Logger.logW("GsonAccelerator", sb.toString(), "0");
            } catch (Throwable th) {
                Logger.logE("GsonAccelerator", "syncGsonPreheating:e:" + l.r(th), "0");
            }
        }
    }
}
