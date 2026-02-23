package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class w {
    private static Boolean l;

    public static void d(String str, String str2) {
        Logger.logW(str, str2, "0");
    }

    public static void e(String str, String str2) {
        Logger.logE(str, str2, "0");
    }

    public static void f(String str, String str2, ThreadType threadType) {
        b(str, "s " + str2 + " t " + threadType);
    }

    public static void g(String str, String str2, ThreadType threadType, long j) {
        b(str, "s " + str2 + " w " + j + " t " + threadType);
    }

    public static void h(String str, String str2, ThreadType threadType, long j) {
        b(str, "r " + str2 + " c " + j + " t " + threadType);
    }

    public static void i(String str, String str2, ThreadType threadType) {
        c(str, "s " + str2 + " t " + threadType);
    }

    public static void j(String str, String str2, ThreadType threadType, long j) {
        c(str, "r " + str2 + " c " + j + " t " + threadType);
    }

    public static void k(String str, String str2, ThreadType threadType) {
        b(str, "c " + str2 + " t " + threadType);
    }

    private static boolean m() {
        if (l == null) {
            l = a.c("ab_thread_default_ignore_log_6890");
        }
        Boolean bool = l;
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return true;
        }
        return false;
    }

    public static void a(String str, String str2) {
        if (!m()) {
            Logger.logD(str, str2, "0");
        }
    }

    public static void b(String str, String str2) {
        if (!m()) {
            Logger.logI(str, str2, "0");
        }
    }

    public static void c(String str, String str2) {
        if (!m()) {
            Logger.logV(str, str2, "0");
        }
    }
}
