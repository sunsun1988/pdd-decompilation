package com.xunmeng.pinduoduo.util;

import android.app.ActivityThread;
import android.app.Instrumentation;
import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ah {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        Instrumentation e();
    }

    public static String a() {
        Instrumentation e;
        try {
            ActivityThread currentActivityThread = PddActivityThread.currentActivityThread();
            if (currentActivityThread != null) {
                Instrumentation instrumentation = currentActivityThread.getInstrumentation();
                String name = instrumentation.getClass().getName();
                if ((instrumentation instanceof a) && (e = ((a) instrumentation).e()) != null) {
                    return name + ";" + e.getClass().getName();
                }
                return name;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075w6", "0");
            return null;
        } catch (Throwable th) {
            Logger.e("InstrumentationUtils", "getInstrumentationChain %s", th);
            return null;
        }
    }
}
