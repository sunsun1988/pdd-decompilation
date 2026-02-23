package com.xunmeng.pinduoduo.checkout_core.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000734q\u0005\u0007%s", "0", str);
    }
}
