package com.xunmeng.pinduoduo.util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str != null) {
            if (!TextUtils.isEmpty(str2) && str2 != null) {
                return com.xunmeng.pinduoduo.ag.a.f(str, "PddUI").b(str2);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vP", "0");
            return null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075vO", "0");
        return null;
    }

    public static void b(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && str != null) {
            if (!TextUtils.isEmpty(str2) && str2 != null) {
                com.xunmeng.pinduoduo.ag.a.f(str, "PddUI").putString(str2, str3);
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075w8", "0");
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075w7", "0");
    }
}
