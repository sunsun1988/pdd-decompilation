package com.xunmeng.pinduoduo.sku;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static long a(long j, boolean z) {
        long j2;
        if (z) {
            j2 = j / 2;
        } else {
            j2 = 0;
        }
        return b(j, j2);
    }

    public static long b(long j, long j2) {
        long c = c(j);
        if (j2 >= j) {
            return c - j;
        }
        if (j2 == 0) {
            return j - c;
        }
        if (c < j2) {
            return -c;
        }
        return j - c;
    }

    private static long c(long j) {
        return System.currentTimeMillis() % j;
    }
}
