package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.ILogger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Logger {
    private static volatile ILogger impl;

    private static ILogger impl() {
        if (impl == null) {
            impl = (ILogger) b.a(ILogger.class);
        }
        return impl;
    }

    public static void d(String str, String str2) {
        impl().d(str, str2);
    }

    public static void d(String str, String str2, Throwable th) {
        impl().d(str, str2, th);
    }

    public static void d(String str, String str2, Object... objArr) {
        impl().d(str, str2, objArr);
    }

    public static void d(String str, Throwable th) {
        impl().d(str, th);
    }

    public static void e(String str, String str2) {
        impl().e(str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        impl().e(str, str2, th);
    }

    public static void e(String str, String str2, Object... objArr) {
        impl().e(str, str2, objArr);
    }

    public static void e(String str, Throwable th) {
        impl().e(str, th);
    }

    public static void i(String str, String str2) {
        impl().i(str, str2);
    }

    public static void i(String str, String str2, Throwable th) {
        impl().i(str, str2, th);
    }

    public static void i(String str, String str2, Object... objArr) {
        impl().i(str, str2, objArr);
    }

    public static void i(String str, Throwable th) {
        impl().i(str, th);
    }

    public static void v(String str, String str2) {
        impl().v(str, str2);
    }

    public static void v(String str, String str2, Throwable th) {
        impl().v(str, str2, th);
    }

    public static void v(String str, String str2, Object... objArr) {
        impl().v(str, str2, objArr);
    }

    public static void v(String str, Throwable th) {
        impl().v(str, th);
    }

    public static void w(String str, String str2) {
        impl().w(str, str2);
    }

    public static void w(String str, String str2, Throwable th) {
        impl().w(str, str2, th);
    }

    public static void w(String str, String str2, Object... objArr) {
        impl().w(str, str2, objArr);
    }

    public static void w(String str, Throwable th) {
        impl().w(str, th);
    }

    private Logger() {
    }
}
