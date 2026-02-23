package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.app.Application;
import android.app.PddActivityThread;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8232a;
    public static boolean b;
    private static String f;

    public static String e() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PinRC.ProcessUtils", "getCurrentProcessNameByActivityThread exception", th);
            return null;
        }
    }

    public static String c() {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String d = d();
        f = d;
        if (!TextUtils.isEmpty(d)) {
            return f;
        }
        String e = e();
        f = e;
        if (!TextUtils.isEmpty(e)) {
            return f;
        }
        String h = com.xunmeng.pinduoduo.arch.foundation.c.c().e().h();
        f = h;
        return h;
    }

    public static String d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        return null;
    }

    static {
        String currentProcessName = PddActivityThread.currentProcessName();
        String currentPackageName = PddActivityThread.currentPackageName();
        Logger.logI("PinRC.ProcessUtils", "processName: " + currentProcessName + " packageName: " + currentPackageName, "0");
        if (TextUtils.equals(currentProcessName, currentPackageName)) {
            f8232a = true;
            return;
        }
        if (TextUtils.equals(currentProcessName, currentPackageName + ":titan")) {
            b = true;
        }
    }
}
