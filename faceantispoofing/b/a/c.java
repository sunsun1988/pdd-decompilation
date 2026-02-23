package com.xunmeng.pinduoduo.faceantispoofing.b.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.secure_interface.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements b {
    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.b
    public byte[] a(String str, String str2) {
        if (str != null && str2 != null) {
            return d.a().e(str.getBytes(), str2.getBytes());
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073mp\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return new byte[0];
    }

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.b
    public byte[] b(String str, String str2) {
        if (str2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073mq", "0");
            return new byte[0];
        }
        return d.a().d(a.a(str), str2.getBytes());
    }

    @Override // com.xunmeng.pinduoduo.faceantispoofing.b.a.b
    public byte[] c(String str, String str2) {
        if (str == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073mw", "0");
            return new byte[0];
        }
        return d.a().f(str.getBytes(), a.a(str2));
    }
}
