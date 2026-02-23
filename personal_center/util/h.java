package com.xunmeng.pinduoduo.personal_center.util;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private static AtomicInteger e = new AtomicInteger(0);

    public static void a(int i) {
        e.set(i);
    }

    public static int b() {
        return e.get();
    }

    public static boolean c() {
        if ((e.get() & 1) != 0) {
            return true;
        }
        return false;
    }

    public static void d() {
        if (a.h()) {
            a(l.v());
        }
    }
}
