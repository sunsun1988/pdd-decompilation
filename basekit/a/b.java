package com.xunmeng.pinduoduo.basekit.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static a c;
    private static a d;

    public static a b() {
        a aVar = c;
        if (aVar == null) {
            if (d == null) {
                d = new c();
                Logger.w("PddApp", new Exception("call PddApp.init() first"));
            }
            return d;
        }
        return aVar;
    }

    public static void a(a aVar) {
        c = aVar;
    }
}
