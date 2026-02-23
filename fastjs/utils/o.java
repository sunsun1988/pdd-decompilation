package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o {
    public static boolean a(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            String r = com.xunmeng.pinduoduo.aop_defensor.l.r(cause);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073s6\u0005\u0007%s", "0", r);
            if (!TextUtils.isEmpty(r)) {
                return r.contains("webview_data.lock: open failed: EACCES (Permission denied)");
            }
        }
        return false;
    }
}
