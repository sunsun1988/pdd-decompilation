package com.xunmeng.pinduoduo.activity.a.b;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {
    private static int b;
    private static int c;
    private static Method d;
    private static Object e;
    private static Field f;

    private static void g() {
        b = 2;
        if (!a.i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071MV", "0");
        } else {
            b = 1;
        }
    }

    private static void h() throws Throwable {
        c = 2;
        Class<?> cls = Class.forName("android.hardware.display.DisplayManagerGlobal");
        Method method = cls.getMethod("getInstance", new Class[0]);
        method.setAccessible(true);
        Method method2 = cls.getMethod("unregisterDisplayListener", DisplayManager.DisplayListener.class);
        d = method2;
        method2.setAccessible(true);
        Object invoke = method.invoke(null, new Object[0]);
        e = invoke;
        if (invoke == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nh", "0");
            return;
        }
        Field declaredField = DisplayManager.class.getDeclaredField("mDisplayListener");
        f = declaredField;
        declaredField.setAccessible(true);
        c = 1;
    }

    public static void a(Context context) {
        if (b == 0) {
            g();
        }
        if (b == 2) {
            return;
        }
        if (c == 0) {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    h();
                } else {
                    c = 2;
                }
            } catch (Throwable th) {
                Logger.e("DisplayManagerGlobalLeakFixUtil-initReflect", th);
            }
        }
        if (c == 2) {
            return;
        }
        if (!(context instanceof Activity)) {
            Logger.logI("DisplayManagerGlobalLeakFixUtil", "not activity : " + context, "0");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                Object systemService = context.getSystemService("display");
                if (systemService instanceof DisplayManager) {
                    DisplayManager displayManager = (DisplayManager) systemService;
                    Field field = f;
                    if (field != null) {
                        Object obj = field.get(displayManager);
                        Method method = d;
                        if (method != null) {
                            method.invoke(e, obj);
                        } else {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00071No", "0");
                        }
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071Np", "0");
                    }
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nq", "0");
                }
            }
        } catch (Throwable th2) {
            Logger.e("DisplayManagerGlobalLeakFixUtil", th2);
            if (a.l()) {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().v(th2);
            }
        }
    }
}
