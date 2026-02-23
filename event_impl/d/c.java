package com.xunmeng.pinduoduo.event_impl.d;

import android.os.Build;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import java.security.GeneralSecurityException;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.ByteString;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final Random d = new Random();

    public static Cipher a(int i, ByteString byteString, ByteString byteString2) throws GeneralSecurityException {
        if (Build.VERSION.SDK_INT >= 19) {
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(TDnsSourceType.kDSourceSession, byteString2.toByteArray());
            SecretKeySpec secretKeySpec = new SecretKeySpec(byteString.toByteArray(), "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(i, secretKeySpec, gCMParameterSpec);
            return cipher;
        }
        throw new RuntimeException("Not support GCM method");
    }

    public static byte[] b(int i) {
        byte[] bArr = new byte[i];
        d.nextBytes(bArr);
        return bArr;
    }

    public static byte[] c() {
        return b(16);
    }
}
