package com.xunmeng.pinduoduo.wallet.common.e;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.wallet.common.util.g;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static String c(String str) {
        return str.concat("_").concat(com.aimi.android.common.auth.b.g());
    }

    public static Long a(String str) {
        if (!com.aimi.android.common.auth.b.K()) {
            return null;
        }
        long j = g.a().getLong(c(str), -1L);
        if (j == -1) {
            return null;
        }
        return Long.valueOf(j);
    }

    public static void b(String str) {
        if (!com.aimi.android.common.auth.b.K()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075F7", "0");
        } else {
            g.a().putLong(c(str), TimeStamp.getRealLocalTimeV2());
        }
    }
}
