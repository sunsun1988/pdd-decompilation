package com.xunmeng.pinduoduo.sa.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.pinduoduo.sensitive_api.m.a {
    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.sensitive_api_impl.c.N()) {
            String a2 = com.xunmeng.pinduoduo.sa.a.a(str3);
            if (!TextUtils.isEmpty(a2) && (!f.a(a2) || f.c(a2))) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074IR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, a2, str3);
                return true;
            }
        }
        if (!com.xunmeng.pinduoduo.sensitive_api_impl.c.s() || h.a()) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074IX", "0");
        com.xunmeng.pinduoduo.sa.e.f.a(str, str2, str3);
        return true;
    }
}
