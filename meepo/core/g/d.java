package com.xunmeng.pinduoduo.meepo.core.g;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static boolean b = true;

    public static boolean a() {
        if (!b) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007403", "0");
            return false;
        }
        b = false;
        if (l.u(com.xunmeng.pinduoduo.api_router.a.a.a().a()) != 0) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007404", "0");
        return true;
    }
}
