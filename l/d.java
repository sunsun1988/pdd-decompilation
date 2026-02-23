package com.xunmeng.pinduoduo.l;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.Thread;
import java.util.concurrent.TimeoutException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static f f16730a;
    private static boolean g;
    private static Thread.UncaughtExceptionHandler h;

    public static void b(Context context, f fVar) {
        if (g) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072GY", "0");
        g = true;
        f16730a = fVar;
        h = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.xunmeng.pinduoduo.l.d.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072GO", "0");
                if (!d.e(thread, th) && !d.f(thread, th)) {
                    if (d.f16730a != null && th != null && d.f16730a.f(thread, th)) {
                        d.d(thread);
                        return;
                    }
                    return;
                }
                c.c(th);
            }
        });
    }

    public static void c(Thread thread, Throwable th) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072H1", "0");
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = h;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public static void d(Thread thread) {
        String name;
        f fVar = f16730a;
        if (fVar != null) {
            fVar.i();
        }
        if (thread == null) {
            name = "null";
        } else {
            name = thread.getName();
        }
        Logger.logE("Pdd.BandageInitTask", "bandage exception in thread:" + name, "0");
        if (Looper.myLooper() == null) {
            Logger.logI("Pdd.BandageInitTask", com.xunmeng.pinduoduo.aop_defensor.h.h("There is no loop in thread[%s]", name), "0");
            return;
        }
        while (true) {
            try {
                Looper.loop();
            } catch (Throwable th) {
                if (f16730a != null) {
                    f16730a.h(Thread.currentThread(), th);
                }
            }
        }
    }

    public static boolean e(Thread thread, Throwable th) {
        boolean z;
        if (l.R("FinalizerWatchdogDaemon", thread.getName()) && (th instanceof TimeoutException)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Hv", "0");
        }
        return z;
    }

    public static boolean f(Thread thread, Throwable th) {
        boolean z;
        String name = thread.getName();
        if (Build.VERSION.SDK_INT == 25 && !TextUtils.isEmpty(name) && name.startsWith("view-assit") && (th instanceof RuntimeException) && TextUtils.equals("Only one Looper may be created per thread", l.r(th))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072HF", "0");
        }
        return z;
    }
}
