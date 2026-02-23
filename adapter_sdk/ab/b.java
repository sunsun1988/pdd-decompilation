package com.xunmeng.pinduoduo.adapter_sdk.ab;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static final Map<IBotOnAbChangeListener, e> f = new ConcurrentHashMap();

    public static void e(IBotOnAbChangeListener iBotOnAbChangeListener) {
        Map<IBotOnAbChangeListener, e> map = f;
        e eVar = (e) l.h(map, iBotOnAbChangeListener);
        if (eVar != null) {
            AbTest.instance().removeAbChangeListener(eVar);
            map.remove(iBotOnAbChangeListener);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00071MS", "0");
    }

    public static boolean a(String str, boolean z) {
        return AbTest.instance().getGrayValue(str, z);
    }

    public static String b(String str, String str2) {
        return m.j().y(str, str2);
    }

    public static boolean c(String str, boolean z) {
        return AbTest.instance().isFlowControl(str, z);
    }

    public static void d(IBotOnAbChangeListener iBotOnAbChangeListener) {
        g(iBotOnAbChangeListener);
        a aVar = new a(iBotOnAbChangeListener);
        l.I(f, iBotOnAbChangeListener, aVar);
        AbTest.instance().addAbChangeListener(aVar);
    }

    private static void g(IBotOnAbChangeListener iBotOnAbChangeListener) {
    }
}
