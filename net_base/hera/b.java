package com.xunmeng.pinduoduo.net_base.hera;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_base.hera.model.NetworkOptExpModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static volatile b d;
    private final String c = "NetworkExpManager";

    public static b a() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    private b() {
    }

    public void b(NetworkOptExpModel networkOptExpModel, String str, String str2, String str3) {
        networkOptExpModel.f_exp_sl_add_extra_common_header = AbTest.instance().isFlowControl("ab_extra_common_header_enable_4530", true);
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_gray_enable_web_multi_active_6460", false);
        networkOptExpModel.isWebMultiActive = isFlowControl;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074aq\u0005\u0007%s\u0005\u0007%s", "0", networkOptExpModel, Boolean.valueOf(isFlowControl));
    }
}
