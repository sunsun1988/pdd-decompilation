package com.xunmeng.pinduoduo.e;

import com.xunmeng.pinduoduo.basekit.date.DateUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static boolean c;

    public static void b() {
        boolean z;
        synchronized (d.class) {
            z = true;
            if (!c) {
                c = true;
            } else {
                z = false;
            }
        }
        if (z) {
            a("AppProcessStartupCount");
        }
    }

    public static long a(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = l.a();
        long j = a2.getLong("FIRST_REPORT_TIME", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        boolean isSameDay = DateUtil.isSameDay(j, currentTimeMillis);
        long j2 = a2.getLong(str, 0L);
        long j3 = 1;
        if (!isSameDay) {
            a2.putLong("FIRST_REPORT_TIME", currentTimeMillis);
        } else {
            j3 = 1 + j2;
        }
        l.a().putLong(str, j3);
        return j3;
    }
}
