package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotLogger {
    public static void d(String str, String str2) {
        Logger.logD(str, str2, "0");
    }

    public static void d(String str, String str2, Object... objArr) {
        Logger.logD(str, str2, "0", objArr);
    }

    public static void e(String str, String str2) {
        Logger.logE(str, str2, "0");
    }

    public static void e(String str, String str2, Object... objArr) {
        Logger.logE(str, str2, "0", objArr);
    }

    public static void i(String str, String str2) {
        Logger.logI(str, str2, "0");
    }

    public static void i(String str, String str2, Object... objArr) {
        Logger.logI(str, str2, "0", objArr);
    }

    public static void v(String str, String str2) {
        Logger.logV(str, str2, "0");
    }

    public static void v(String str, String str2, Object... objArr) {
        Logger.logV(str, str2, "0", objArr);
    }

    public static void w(String str, String str2) {
        Logger.logW(str, str2, "0");
    }

    public static void w(String str, String str2, Object... objArr) {
        Logger.logW(str, str2, "0", objArr);
    }

    public static void d(String str, String str2, Throwable th) {
        Logger.d(str, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        Logger.e(str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        Logger.i(str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        Logger.v(str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        Logger.w(str, str2, th);
    }

    public static void d(String str, Throwable th) {
        Logger.d(str, th);
    }

    public static void e(String str, Throwable th) {
        Logger.e(str, th);
    }

    public static void i(String str, Throwable th) {
        Logger.i(str, th);
    }

    public static void v(String str, Throwable th) {
        Logger.v(str, th);
    }

    public static void w(String str, Throwable th) {
        Logger.w(str, th);
    }
}
