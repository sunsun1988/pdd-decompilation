package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.sensitive_api.m.a {
    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        if (!h.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Iu\u0005\u0007%s\u0005\u0007%s", "0", str3, str2);
            com.xunmeng.pinduoduo.sa.e.h.a(str, str2, com.xunmeng.pinduoduo.sensitive_api_impl.c.u(), str3);
            if (com.xunmeng.pinduoduo.sensitive_api_impl.c.u()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Iv", "0");
                com.xunmeng.pinduoduo.sa.e.f.a(str, str2, str3);
                return true;
            }
        }
        return false;
    }
}
