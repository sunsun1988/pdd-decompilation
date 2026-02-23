package com.xunmeng.pinduoduo.basekit.log;

import android.util.Log;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class LogUtils {
    private static Exception exception;
    public static boolean isDebug;
    private static StackTraceElement traceElement;

    public static String _FILE_() {
        Exception exc = new Exception();
        exception = exc;
        StackTraceElement stackTraceElement = exc.getStackTrace()[2];
        traceElement = stackTraceElement;
        return stackTraceElement.getFileName();
    }

    public static String _FUNC_() {
        StackTraceElement stackTraceElement = exception.getStackTrace()[1];
        traceElement = stackTraceElement;
        return stackTraceElement.getMethodName();
    }

    public static int _LINE_() {
        StackTraceElement stackTraceElement = exception.getStackTrace()[1];
        traceElement = stackTraceElement;
        return stackTraceElement.getLineNumber();
    }

    public static void d(String str, String str2) {
        Logger.logD(str, a.d + str2, "0");
    }

    public static void e(String str, String str2) {
        Logger.logE(str, a.d + str2, "0");
    }

    public static void e(String str, String str2, Throwable th) {
        Logger.logE(str, a.d + str2 + Log.getStackTraceString(th), "0");
    }

    public static void e(String str, Throwable th) {
        Logger.logE(str, a.d + Log.getStackTraceString(th), "0");
    }

    public static String getFileLineMethod() {
        traceElement = exception.getStackTrace()[2];
        return "[" + traceElement.getFileName() + " | " + traceElement.getLineNumber() + " | " + traceElement.getMethodName() + "]";
    }

    public static String getLineMethod() {
        Exception exc = new Exception();
        exception = exc;
        traceElement = exc.getStackTrace()[2];
        return traceElement.getMethodName() + "() [Line " + traceElement.getLineNumber() + "] ";
    }

    public static void i(String str, String str2) {
        Logger.logI(str, a.d + str2, "0");
    }

    public static void v(String str, String str2) {
        Logger.logV(str, a.d + str2, "0");
    }

    public static void w(String str, String str2) {
        Logger.logW(str, a.d + str2, "0");
    }

    public static void w(String str, String str2, Throwable th) {
        Logger.logW(str, a.d + str2 + Log.getStackTraceString(th), "0");
    }

    public static void w(String str, Throwable th) {
        Logger.logW(str, a.d + Log.getStackTraceString(th), "0");
    }

    public static void d(String str) {
        String _FILE_ = _FILE_();
        Logger.logD(_FILE_, getLineMethod() + " " + str, "0");
    }

    public static void e(String str) {
        String _FILE_ = _FILE_();
        Logger.logE(_FILE_, getLineMethod() + " " + str, "0");
    }

    public static void i(String str) {
        String _FILE_ = _FILE_();
        Logger.logI(_FILE_, getLineMethod() + " " + str, "0");
    }

    public static void v(String str) {
        String _FILE_ = _FILE_();
        Logger.logV(_FILE_, getLineMethod() + " " + str, "0");
    }

    public static void w(String str) {
        String _FILE_ = _FILE_();
        Logger.logW(_FILE_, getLineMethod() + " " + str, "0");
    }
}
