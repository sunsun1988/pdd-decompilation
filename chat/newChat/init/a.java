package com.xunmeng.pinduoduo.chat.newChat.init;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile Map<String, Boolean> d = new ConcurrentHashMap();

    public static synchronized void a(String str) {
        synchronized (a.class) {
            if (!com.aimi.android.common.auth.b.K()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000732c", "0");
            } else if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(str) == null) {
                PLog.logE("DataSDKInit", "init config empty" + str, "0");
            } else if (d.containsKey(str) && p.g((Boolean) l.h(d, str))) {
            } else {
                l.I(d, str, true);
                PLog.logI("DataSDKInit", "init " + str, "0");
                com.xunmeng.pinduoduo.chat.datasdk.sync.b.c(str);
                o.a(b.class);
            }
        }
    }

    public static synchronized boolean b(String str) {
        synchronized (a.class) {
            if (d.containsKey(str)) {
                if (p.g((Boolean) l.h(d, str))) {
                    return true;
                }
            }
            return false;
        }
    }

    public static synchronized void c() {
        synchronized (a.class) {
            com.xunmeng.pinduoduo.chat.datasdk.sync.b.d();
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.i();
            d.clear();
        }
    }
}
