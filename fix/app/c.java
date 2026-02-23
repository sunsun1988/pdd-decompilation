package com.xunmeng.pinduoduo.fix.app;

import android.content.Context;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static void b() {
        if (Build.VERSION.SDK_INT < 28) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073uu", "0");
            try {
                Class<?> cls = Class.forName("java.lang.Daemons$FinalizerWatchdogDaemon");
                Field declaredField = cls.getDeclaredField("INSTANCE");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                Class<? super Object> superclass = cls.getSuperclass();
                superclass.getClass();
                superclass.getDeclaredMethod("stop", new Class[0]).invoke(obj, new Object[0]);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073uN", "0");
            } catch (Throwable th) {
                Logger.e("StartupCompactApi", th);
            }
        }
    }

    public static void a(Context context) {
        b();
    }
}
