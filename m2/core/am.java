package com.xunmeng.pinduoduo.m2.core;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class am {
    public static int a(double d) {
        long j;
        int i = (int) d;
        if (i == d) {
            return i;
        }
        long doubleToLongBits = Double.doubleToLongBits(d);
        int b = b(doubleToLongBits);
        if (b > -53 && b <= 31) {
            long c = c(doubleToLongBits);
            int e = e(doubleToLongBits);
            if (b < 0) {
                j = c >> (-b);
            } else {
                j = c << b;
            }
            return e * ((int) j);
        }
        return 0;
    }

    private static boolean d(long j) {
        if ((j & 9218868437227405312L) == 0) {
            return true;
        }
        return false;
    }

    private static int e(long j) {
        if ((j & Long.MIN_VALUE) == 0) {
            return 1;
        }
        return -1;
    }

    private static int b(long j) {
        if (d(j)) {
            return -1074;
        }
        return ((int) ((j & 9218868437227405312L) >> 52)) - 1075;
    }

    private static long c(long j) {
        long j2 = 4503599627370495L & j;
        if (!d(j)) {
            return j2 + 4503599627370496L;
        }
        return j2;
    }
}
