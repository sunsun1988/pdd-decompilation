package com.xunmeng.pinduoduo.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aa {
    private static long c;

    public static synchronized boolean a() {
        boolean b;
        synchronized (aa.class) {
            b = b(500L);
        }
        return b;
    }

    public static synchronized boolean b(long j) {
        synchronized (aa.class) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - c;
            if (0 < j2 && j2 < j) {
                return true;
            }
            c = currentTimeMillis;
            return false;
        }
    }
}
