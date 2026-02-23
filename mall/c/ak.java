package com.xunmeng.pinduoduo.mall.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ak {
    public static int b(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    public static boolean c(int i, int i2, int i3) {
        if (Math.abs(i - i2) < i3) {
            return true;
        }
        return false;
    }

    public static int a(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        if (i > i3) {
            return i3;
        }
        return i;
    }
}
