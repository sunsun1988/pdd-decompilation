package com.xunmeng.pinduoduo.fastjs.h;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static boolean a() {
        boolean g = h.g(m.j().y("mc_disable_meco_init_in_background_start_5880", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qU\u0005\u0007%b", "0", Boolean.valueOf(g));
        if (!g) {
            return false;
        }
        boolean v = com.aimi.android.common.build.b.v();
        boolean d = com.xunmeng.pinduoduo.aa.a.a().d();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rj\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(v), Boolean.valueOf(d));
        if (!v && !d) {
            return true;
        }
        return false;
    }
}
