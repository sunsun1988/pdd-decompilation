package com.xunmeng.pinduoduo.goods.util;

import android.os.SystemClock;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ax {

    /* renamed from: a  reason: collision with root package name */
    public static long f16206a = 2000;

    public static long c(long j, boolean z) {
        long j2;
        if (z) {
            j2 = j / 2;
        } else {
            j2 = 0;
        }
        return d(j, j2);
    }

    public static long b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = f16206a;
        long j2 = elapsedRealtime % j;
        if (j2 < 50) {
            return 0L;
        }
        if (j2 > j / 2) {
            return j - j2;
        }
        return j2 * (-1);
    }

    public static long d(long j, long j2) {
        long e = e(j);
        if (j2 >= j) {
            return e - j;
        }
        if (j2 == 0) {
            return j - e;
        }
        if (e < j2) {
            return -e;
        }
        return j - e;
    }

    private static long e(long j) {
        return System.currentTimeMillis() % j;
    }
}
