package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i {
    public static boolean a(String str, String str2) {
        String str3;
        if (str == null || str2 == null) {
            return false;
        }
        if (l.m(str2) <= 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007602", "0");
            return false;
        }
        int indexOf = str2.indexOf(63);
        if (indexOf != -1) {
            str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(str2, 0, indexOf);
        } else {
            str3 = str2;
        }
        if (!com.xunmeng.pinduoduo.web_url_handler.b.a.l(str).contains(str3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007606", "0");
            return false;
        } else if (com.xunmeng.pinduoduo.meepo.core.g.b.b(str2, str)) {
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760F", "0");
            return false;
        }
    }
}
