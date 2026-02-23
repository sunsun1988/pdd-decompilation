package com.xunmeng.pinduoduo.uno.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.lang.reflect.Constructor;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static Object a(String str, Page page) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException e) {
            Logger.e("Uno.JSApiUtil", "newInstance fail ClassNotFound " + str, e);
            cls = null;
        }
        if (cls == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075tT", "0");
            return null;
        }
        for (Constructor<?> constructor : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(Page.class)) {
                try {
                    return cls.getConstructor(Page.class).newInstance(page);
                } catch (Throwable th) {
                    Logger.e("Uno.JSApiUtil", "getConstructor fail", th);
                    return null;
                }
            }
        }
        try {
            return cls.newInstance();
        } catch (Throwable th2) {
            Logger.e("Uno.JSApiUtil", "newInstance fail", th2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075u4", "0");
            return null;
        }
    }
}
