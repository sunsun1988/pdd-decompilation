package com.xunmeng.pinduoduo.vita.patch.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static String c(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return g(messageDigest.digest());
        } catch (Exception e) {
            Logger.e("Vita.Md5", "get md5 exception:", e);
            return null;
        }
    }

    public static MessageDigest d(MessageDigest messageDigest, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        int read = inputStream.read(bArr, 0, 1024);
        while (read > -1) {
            messageDigest.update(bArr, 0, read);
            read = inputStream.read(bArr, 0, 1024);
        }
        return messageDigest;
    }

    public static String e(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        return g(d(MessageDigest.getInstance("MD5"), inputStream).digest());
    }

    private static String g(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = l.f(cArr, (b >>> 4) & 15);
            i = i2 + 1;
            cArr2[i2] = l.f(cArr, b & 15);
        }
        return new String(cArr2);
    }

    public static String a(String str) {
        if (d.b(str)) {
            return com.pushsdk.a.d;
        }
        String c = c(str.getBytes());
        if (d.b(c)) {
            return com.pushsdk.a.d;
        }
        return c;
    }

    public static String b(String str) {
        return a(str).toLowerCase();
    }

    public static String f(File file) throws IOException, NoSuchAlgorithmException {
        FileInputStream fileInputStream;
        if (l.G(file)) {
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
            try {
                String e = e(fileInputStream);
                if (!d.b(e)) {
                    String lowerCase = e.toLowerCase();
                    c.a(fileInputStream);
                    return lowerCase;
                }
                c.a(fileInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                c.a(fileInputStream2);
                throw th;
            }
        }
        throw new FileNotFoundException("file is " + file.getAbsolutePath() + ", file not exist!!!");
    }
}
