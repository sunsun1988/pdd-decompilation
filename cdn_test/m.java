package com.xunmeng.pinduoduo.cdn_test;

import android.util.Base64;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import javax.crypto.KeyGenerator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {
    public static byte[] a() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(TDnsSourceType.kDSourceSession);
            return keyGenerator.generateKey().getEncoded();
        } catch (Exception unused) {
            return new byte[16];
        }
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return com.pushsdk.a.d;
        }
        return Base64.encodeToString(bArr, 2);
    }
}
