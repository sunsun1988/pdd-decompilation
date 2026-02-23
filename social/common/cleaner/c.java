package com.xunmeng.pinduoduo.social.common.cleaner;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static List<Config> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                Class<?> cls = null;
                try {
                    cls = Class.forName(str);
                } catch (ClassNotFoundException unused) {
                    PLog.logI("ConfigTranslator", "classNotFound className is " + str, "0");
                }
                if (cls == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Yl", "0");
                } else if (a.class.isAssignableFrom(cls)) {
                    PLog.logI("ConfigTranslator", "ready to construct className is " + str, "0");
                    try {
                        Object invoke = cls.getMethod("init", new Class[0]).invoke((a) cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
                        if (invoke instanceof Config) {
                            PLog.logI("ConfigTranslator", "returnObject is " + invoke, "0");
                            arrayList.add((Config) invoke);
                        }
                    } catch (IllegalAccessException e) {
                        PLog.logI("ConfigTranslator", "IllegalAccessException e " + e.getMessage(), "0");
                    } catch (InstantiationException e2) {
                        PLog.logI("ConfigTranslator", "InstantiationException e " + e2.getMessage(), "0");
                    } catch (NoSuchMethodException e3) {
                        PLog.logI("ConfigTranslator", "NoSuchMethodException e " + e3.getMessage(), "0");
                    } catch (InvocationTargetException e4) {
                        PLog.logI("ConfigTranslator", "InvocationTargetException e " + e4.getMessage(), "0");
                    }
                }
            }
            return arrayList;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074XX", "0");
        return arrayList;
    }
}
