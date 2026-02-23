package com.xunmeng.pinduoduo.faceantispoofing.b;

import com.xunmeng.core.log.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static com.xunmeng.pinduoduo.faceantispoofing.b.a.b i;

    public static boolean b(String str, String str2, String str3) {
        try {
            m.g(str3);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
            SecretKeySpec secretKeySpec = new SecretKeySpec(c(str), new String(com.xunmeng.pinduoduo.faceantispoofing.b.a.a.a("QUVT")));
            Cipher cipher = Cipher.getInstance(new String(com.xunmeng.pinduoduo.faceantispoofing.b.a.a.a("QUVTL0NCQy9QS0NTNVBhZGRpbmc=")));
            cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[16]));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            CipherOutputStream cipherOutputStream = new CipherOutputStream(bufferedOutputStream, cipher);
            FileInputStream fileInputStream = new FileInputStream(new File(str2));
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    cipherOutputStream.write(bArr, 0, read);
                } else {
                    cipherOutputStream.flush();
                    cipherOutputStream.close();
                    bufferedInputStream.close();
                    fileInputStream.close();
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            Logger.logE("FaceAntiSpoofing.CipherUtil", "e: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return false;
        }
    }

    public static byte d(String str) {
        return (byte) Integer.parseInt(str, 16);
    }

    public static String e(String str, String str2) {
        com.xunmeng.pinduoduo.faceantispoofing.b.a.b bVar = i;
        if (bVar == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.faceantispoofing.b.a.a.b(bVar.c(str, str2));
    }

    public static String f(String str, String str2) {
        com.xunmeng.pinduoduo.faceantispoofing.b.a.b bVar = i;
        if (bVar == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.faceantispoofing.b.a.a.b(bVar.a(str, str2));
    }

    public static String g(String str, String str2) {
        if (i == null) {
            return null;
        }
        return new String(i.b(str, str2));
    }

    public static String h(String str, String str2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
            return com.xunmeng.pinduoduo.faceantispoofing.b.a.a.b(mac.doFinal(str.getBytes()));
        } catch (Exception e) {
            Logger.logE("FaceAntiSpoofing.CipherUtil", "encrypt HmacSHA256 error: " + e, "0");
            return com.pushsdk.a.d;
        }
    }

    public static byte[] c(String str) {
        byte[] bArr;
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m % 2 == 1) {
            m++;
            bArr = new byte[m / 2];
            str = "0" + str;
        } else {
            bArr = new byte[m / 2];
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < m) {
            int i4 = i2 + 2;
            bArr[i3] = d(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, i4));
            i3++;
            i2 = i4;
        }
        return bArr;
    }

    public static void a(com.xunmeng.pinduoduo.faceantispoofing.b.a.b bVar) {
        i = bVar;
    }
}
