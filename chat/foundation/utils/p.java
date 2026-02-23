package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {
    public static int a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, ":");
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, ":");
            if (k.length != k2.length) {
                if (k.length > k2.length) {
                    return 1;
                }
                return -1;
            }
            for (int i = 0; i < k.length; i++) {
                if (com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[i]) > com.xunmeng.pinduoduo.basekit.commonutil.b.a(k2[i])) {
                    return 1;
                }
                if (com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[i]) < com.xunmeng.pinduoduo.basekit.commonutil.b.a(k2[i])) {
                    return -1;
                }
            }
            return 0;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yr\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return 0;
    }
}
