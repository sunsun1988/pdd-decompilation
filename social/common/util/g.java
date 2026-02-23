package com.xunmeng.pinduoduo.social.common.util;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static void a(String str, String str2) {
        try {
            if ("true".equals(str2) || "false".equals(str2)) {
                str2 = "\"" + str2 + "\"";
            }
            com.aimi.android.common.e.d.a().l().putString("jsCommonKey_" + str, str2).apply();
        } catch (Exception e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750a", "0");
            ThrowableExtension.printStackTrace(e);
        }
    }
}
