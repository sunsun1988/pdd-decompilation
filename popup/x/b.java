package com.xunmeng.pinduoduo.popup.x;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.w.h;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static volatile boolean c;
    private static volatile boolean d;

    public static synchronized void a() {
        synchronized (b.class) {
            if (c) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wm", "0");
            com.xunmeng.pinduoduo.popup.c.a.h().i();
            com.xunmeng.pinduoduo.popup.ae.a.e().f();
            com.xunmeng.pinduoduo.popup.appfloat.a.a();
            j.p().a();
            c = true;
        }
    }

    public static void b() {
        if (d) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wq", "0");
        h.a();
        d = true;
    }
}
