package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s {
    private static void b(String str, String str2) {
        Message0 message0 = new Message0(str);
        message0.put("key", str2);
        MessageCenter.getInstance().send(message0);
    }

    public static void a(String str, String str2) {
        if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.arch.config.m.j().D("mc_enable_notify_httpdns_hook_5690"))) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_enable_notify_httpdns_hook_5690", "false"));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073sf\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(g), str, str2);
            if (g) {
                b(str, str2);
                return;
            }
            return;
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_dns_hook_enable_5430", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sS\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(s), str, str2);
        if (!s) {
            return;
        }
        b(str, str2);
    }
}
