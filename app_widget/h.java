package com.xunmeng.pinduoduo.app_widget;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private static volatile h c;

    public static h a() {
        if (c == null) {
            synchronized (h.class) {
                if (c == null) {
                    c = new h();
                }
            }
        }
        return c;
    }

    public boolean b() {
        if (!com.xunmeng.pinduoduo.app_widget.utils.i.b()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072j2", "0");
            return false;
        }
        if (com.xunmeng.pinduoduo.app_widget.utils.i.H()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ji", "0");
        }
        return true;
    }

    private h() {
    }
}
