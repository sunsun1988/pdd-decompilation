package com.xunmeng.pinduoduo.web_url_handler.a;

import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static boolean a() {
        boolean g = h.g(m.j().y("mc_forbid_uno_ipv6_only", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076aT\u0005\u0007%b", "0", Boolean.valueOf(!g));
        return !g;
    }

    public static boolean b() {
        boolean z;
        if (!a()) {
            return false;
        }
        if (i.T() == 2) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076aV\u0005\u0007%b", "0", Boolean.valueOf(z));
        return z;
    }
}
