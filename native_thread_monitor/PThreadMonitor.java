package com.xunmeng.pinduoduo.native_thread_monitor;

import android.content.Context;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.aw;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PThreadMonitor {
    private static boolean h;

    private static native String getNativeSetNameTraceByTid(int i);

    private static native String getNativeTraceByTid(int i);

    private static native void ignoreAllTidsBackTrace();

    private static native void ignoreTidBackTrace(int i);

    private static native void initBackTrace(boolean z);

    public static synchronized void a(Context context) {
        synchronized (PThreadMonitor.class) {
            if (h) {
                return;
            }
            if (b.a(context, "apm_thread_monitor")) {
                boolean z = false;
                initBackTrace((aw.e || AbTest.instance().isFlowControl("ab_native_thread_name_setname_62000", false) || com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.bridge.a.e()) ? true : true);
                h = true;
            }
        }
    }

    public static List<Pair<Long, String>> b(int i) {
        if (h) {
            return i(getNativeTraceByTid(i));
        }
        return new ArrayList();
    }

    public static List<String> c(int i) {
        if (h) {
            List<String> list = (List) l.g(CreateThreadTraceHelper.createThreadMap, Integer.valueOf(i));
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }
        return new ArrayList();
    }

    public static String d(int i) {
        if (h) {
            return getNativeSetNameTraceByTid(i);
        }
        return com.pushsdk.a.d;
    }

    public static List<String> e(int i) {
        if (h) {
            List<String> list = (List) l.g(CreateThreadTraceHelper.setNameMap, Integer.valueOf(i));
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }
        return new ArrayList();
    }

    public static void f(int i) {
        if (h) {
            ignoreTidBackTrace(i);
        }
    }

    public static void g() {
        if (h) {
            CreateThreadTraceHelper.createThreadMap.clear();
            CreateThreadTraceHelper.setNameMap.clear();
            ignoreAllTidsBackTrace();
        }
    }

    private static List<Pair<Long, String>> i(String str) {
        Logger.logI("PThreadMonitor", "trace " + str, "0");
        String[] k = l.k(str, "\n");
        ArrayList arrayList = new ArrayList();
        for (String str2 : k) {
            String[] k2 = l.k(str2, " ");
            if (k2.length == 2) {
                try {
                    arrayList.add(Pair.create(Long.valueOf(Long.parseLong(k2[0], 16)), k2[1]));
                } catch (Exception unused) {
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    PThreadMonitor() {
    }
}
