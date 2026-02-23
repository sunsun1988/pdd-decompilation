package com.xunmeng.pinduoduo.pay_core.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class c {
    public static void f(b bVar, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074i7\u0005\u0007%s", "0", str);
    }

    public static void a(b bVar, PayParam payParam) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hp", "0");
    }

    public static void b(b bVar, String str, LoadingType loadingType) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hq", "0");
    }

    public static void d(b bVar, String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hx", "0");
    }

    public static void e(b bVar, String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074i1", "0");
    }

    public static void g(b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iF", "0");
    }

    public static void c(b bVar, Runnable runnable) {
        runnable.run();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hw", "0");
    }
}
