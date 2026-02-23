package com.xunmeng.pinduoduo.aop_defensor;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    public static String a(Exception exc) {
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            ThrowableExtension.printStackTrace(exc, printWriter);
            stringWriter.close();
            printWriter.close();
            return stringWriter.toString();
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }
}
