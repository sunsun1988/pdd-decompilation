package com.xunmeng.pinduoduo.pddxing.logging;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class Log {
    private static final String FORMAT = "[%s] %s";
    private static final String TAG = "PddXing";
    private static b activeLogger = new a();
    private static boolean isEnabled = true;

    public static void d(String str, String str2) {
        if (isEnabled) {
            activeLogger.a(TAG, h.h(FORMAT, str, str2));
        }
    }

    public static void e(String str, Exception exc) {
        String str2;
        if (isEnabled) {
            b bVar = activeLogger;
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (exc != null) {
                str2 = ex2String(exc);
            } else {
                str2 = com.pushsdk.a.d;
            }
            objArr[1] = str2;
            bVar.b(TAG, h.h(FORMAT, objArr));
        }
    }

    public static void e(String str, String str2) {
        if (isEnabled) {
            activeLogger.b(TAG, h.h(FORMAT, str, str2));
        }
    }

    public static void e(String str, String str2, Exception exc) {
        if (isEnabled) {
            b bVar = activeLogger;
            bVar.b(TAG, h.h(FORMAT, str, str2 + exc.toString()));
        }
    }

    private static String ex2String(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        ThrowableExtension.printStackTrace(th, new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    public static void i(String str, String str2) {
        if (isEnabled) {
            activeLogger.c(TAG, h.h(FORMAT, str, str2));
        }
    }

    public static void v(String str, String str2) {
        if (isEnabled) {
            activeLogger.d(TAG, h.h(FORMAT, str, str2));
        }
    }

    public static void w(String str, String str2) {
        if (isEnabled) {
            activeLogger.e(TAG, h.h(FORMAT, str, str2));
        }
    }

    private static String getClassName() {
        String className = Thread.currentThread().getStackTrace()[4].getClassName();
        return i.a(className, l.n(className, 46) + 1);
    }

    public static void enable(boolean z) {
        isEnabled = z;
    }

    public static void setLogger(b bVar) {
        activeLogger = bVar;
    }

    private Log() {
    }
}
