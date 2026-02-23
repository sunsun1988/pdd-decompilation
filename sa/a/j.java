package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements com.xunmeng.pinduoduo.sensitive_api.m.a {
    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        if (!com.xunmeng.pinduoduo.sensitive_api_impl.c.q() || com.xunmeng.pinduoduo.app_status.c.a()) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074IK\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
        com.xunmeng.pinduoduo.sa.e.f.a(str, str2, str3);
        return true;
    }
}
