package com.xunmeng.pinduoduo.faceantispoofing.b.a;

import android.util.Base64;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static byte[] a(String str) {
        if (str == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073lQ", "0");
            return new byte[0];
        }
        return Base64.decode(str, 2);
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073lQ", "0");
            return com.pushsdk.a.d;
        }
        return Base64.encodeToString(bArr, 2);
    }
}
