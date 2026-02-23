package com.xunmeng.pinduoduo.basekit.message.thread;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile Method b;

    public static synchronized Method a() {
        synchronized (a.class) {
            if (b != null) {
                return b;
            }
            Method[] methods = MessageReceiver.class.getMethods();
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Method method = methods[i];
                if ((method.getModifiers() & 1) != 0 && method.getParameterTypes().length == 1) {
                    b = method;
                    break;
                }
                i++;
            }
            if (b == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072LL", "0");
            }
            return b;
        }
    }
}
