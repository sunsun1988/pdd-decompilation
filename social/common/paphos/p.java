package com.xunmeng.pinduoduo.social.common.paphos;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    public static com.xunmeng.pinduoduo.social.common.paphos.config.a a(String str) {
        char c;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 827213908 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "SOCIAL_CAPTURE")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c != 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zz", "0");
            return new com.xunmeng.pinduoduo.social.common.paphos.config.b();
        }
        return new com.xunmeng.pinduoduo.social.common.paphos.config.b();
    }
}
