package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    public static void a(String str, Map<String, String> map) {
        Map<String, String> c = com.xunmeng.pinduoduo.web.p.b.a().c(str);
        if (c != null && com.xunmeng.pinduoduo.aop_defensor.l.M(c) != 0) {
            for (Map.Entry<String, String> entry : c.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.equals(entry.getKey().toLowerCase(), "Cookie".toLowerCase()) && !TextUtils.equals(entry.getKey().toLowerCase(), "User-Agent".toLowerCase()) && !TextUtils.equals(entry.getKey().toLowerCase(), "p-uno-context".toLowerCase())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076bX\u0005\u0007%s\u0005\u0007%s", "0", entry.getKey(), entry.getValue());
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, entry.getKey(), entry.getValue());
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cz\u0005\u0007%s", "0", map);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bV", "0");
    }
}
