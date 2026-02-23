package com.xunmeng.pinduoduo.y;

import android.app.ActivityManager;
import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a() {
        if (Build.VERSION.SDK_INT >= 26 && Build.VERSION.SDK_INT <= 28 && AbTest.instance().isFlowControl("ab_fix_report_size_configurations_crash_5510", false)) {
            b();
        }
    }

    private static void b() {
        try {
            Class<?> cls = Class.forName("android.util.Singleton");
            Field declaredField = ActivityManager.class.getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073uR", "0");
                return;
            }
            Field declaredField2 = cls.getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073uU", "0");
                return;
            }
            Logger.logI("Pdd.fixReportSizeCon", String.valueOf(obj2.getClass()), "0");
            b bVar = new b(obj2);
            Class<?> cls2 = Class.forName("android.app.IActivityManager");
            declaredField2.set(obj, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, bVar));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073uV", "0");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            Logger.logE("Pdd.fixReportSizeCon", l.s(e), "0");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073vs", "0");
        }
    }
}
