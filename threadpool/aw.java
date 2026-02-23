package com.xunmeng.pinduoduo.threadpool;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class aw {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f22816a = true;
    static ConcurrentHashMap<Integer, Long> b = new ConcurrentHashMap<>();
    static ConcurrentHashMap<Long, Integer> c = new ConcurrentHashMap<>();
    static ConcurrentHashMap<Integer, String> d = new ConcurrentHashMap<>();
    public static boolean e = false;
    static volatile byte f = 0;
    private static String m = "";
    private static Context n;

    private static void o() {
        e = false;
    }

    static {
        o();
    }

    public static void g(boolean z, Context context, String str) {
        n = context;
        m = str;
        f22816a = z;
    }

    public static String h() {
        if (TextUtils.isEmpty(m)) {
            return com.pushsdk.a.d;
        }
        return m;
    }

    public static long i(int i) {
        Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.g(b, Integer.valueOf(i));
        if (l == null) {
            return 0L;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(l);
    }

    protected static final void l(boolean z) {
        byte b2 = 1;
        if (f == 0) {
            if (!z) {
                b2 = 2;
            }
            f = b2;
        } else if (at.v(f) != z) {
            f = (byte) (f + 1);
        }
    }

    public static byte k() {
        return f;
    }

    public static void j(boolean z) {
        l(z);
    }
}
