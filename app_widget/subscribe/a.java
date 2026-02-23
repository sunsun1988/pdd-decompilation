package com.xunmeng.pinduoduo.app_widget.subscribe;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_widget.utils.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static long b;

    public static boolean a(String str) {
        Logger.logI("ExcludeUtils", "isFastClick " + str, "0");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - b < l.A("ExcludeUtils") * 1000) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kj", "0");
            return true;
        }
        b = currentTimeMillis;
        return false;
    }
}
