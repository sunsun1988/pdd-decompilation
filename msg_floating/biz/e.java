package com.xunmeng.pinduoduo.msg_floating.biz;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.msg_floating.biz.g;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static volatile e d;

    public static synchronized e a() {
        e eVar;
        synchronized (e.class) {
            if (d == null) {
                synchronized (e.class) {
                    if (d == null) {
                        d = new e();
                    }
                }
            }
            eVar = d;
        }
        return eVar;
    }

    private boolean e() {
        int b = com.xunmeng.pinduoduo.market_ad_common.util.b.b("ab_lfs_float_downgrade_count_6370", 1);
        int h = com.xunmeng.pinduoduo.msg_floating.data.a.h();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000743q\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(h), Integer.valueOf(b));
        if (h >= b) {
            return true;
        }
        return false;
    }

    public int c(FloatingData floatingData, DisplayControlData displayControlData) {
        boolean c = com.xunmeng.pinduoduo.msg_floating.a.a.c();
        Logger.logI("LFS.MsgConfigCenter", "hasOverlayPermission: " + c, "0");
        if (!c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007434", "0");
            return g.a.b;
        } else if (e()) {
            com.xunmeng.pinduoduo.msg_floating.data.a.i();
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007435", "0");
            return g.a.c;
        } else {
            return 0;
        }
    }

    private e() {
    }

    public void b() {
    }
}
