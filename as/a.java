package com.xunmeng.pinduoduo.as;

import android.os.Build;
import android.os.Message;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static boolean f8603a = false;
    static String b = "android.app.QueuedWork";
    static String c = "sPendingWorkFinishers";
    static ConcurrentLinkedQueue<Runnable> d;

    public static void e(Message message) {
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT < 26) {
            f(message);
        }
    }

    private static void f(Message message) {
        int i = message.what;
        if (i != 103 && i != 104) {
            if (i != 115) {
                if (i != 116) {
                    if (i == 137) {
                        g("SLEEPING");
                        return;
                    }
                    return;
                }
                g("STOP_SERVICE");
                return;
            }
            g("SERVICE_ARGS");
            return;
        }
        g("STOP_ACTIVITY");
    }

    private static void g(String str) {
        if (!f8603a) {
            h();
            f8603a = true;
        }
        Logger.logD("Bandage.SpBlockHelper", "fix sp anr " + str, "0");
        if (d != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u000755k", "0");
            d.clear();
        }
    }

    private static void h() {
        try {
            Field declaredField = Class.forName(b).getDeclaredField(c);
            if (declaredField != null) {
                declaredField.setAccessible(true);
                d = (ConcurrentLinkedQueue) declaredField.get(null);
            }
        } catch (Exception e) {
            Logger.e("Bandage.SpBlockHelper", "getPendingWorkFinishers", e);
        }
    }
}
