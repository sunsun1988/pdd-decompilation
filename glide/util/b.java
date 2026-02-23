package com.xunmeng.pinduoduo.glide.util;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static boolean c;
    private static boolean d;
    private static String e;

    public static boolean a() {
        if (c) {
            return d;
        }
        f();
        return d;
    }

    public static String b() {
        String str = e;
        if (str != null) {
            return str;
        }
        f();
        return e;
    }

    private static void f() {
        String a2 = com.xunmeng.basiccomponent.cdn.j.c.a(com.xunmeng.pinduoduo.glide.e.a.e());
        e = a2;
        d = l.R("titan", a2);
        c = true;
    }
}
