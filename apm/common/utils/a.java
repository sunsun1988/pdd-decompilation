package com.xunmeng.pinduoduo.apm.common.utils;

import android.util.Base64;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    public static String a(String str) {
        try {
            return d(str, Base64.decode("cGRkYW5kcm9pZC5jYXRvbg==", 0));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.AesUtil", com.pushsdk.a.d, e);
            return com.pushsdk.a.d;
        }
    }

    public static byte[] c(String str, byte[] bArr) throws Exception {
        KeyGenerator.getInstance("AES").init(TDnsSourceType.kDSourceSession);
        Cipher cipher = Cipher.getInstance(new String(Base64.decode("QUVTL0VDQi9QS0NTNVBhZGRpbmc=", 0), Charset.forName("UTF-8")));
        cipher.init(1, new SecretKeySpec(bArr, "AES"));
        return cipher.doFinal(str.getBytes("utf-8"));
    }

    public static String d(String str, byte[] bArr) throws Exception {
        return b(c(str, bArr));
    }
}
