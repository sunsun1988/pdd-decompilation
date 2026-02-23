package com.xunmeng.pinduoduo.az;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static byte[] c(InputStream inputStream, int i) {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[i];
        try {
            try {
                byte[] d = d(bArr, inputStream.read(bArr));
                try {
                    inputStream.close();
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                return d;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
                throw th;
            }
        } catch (IOException e3) {
            ThrowableExtension.printStackTrace(e3);
            try {
                inputStream.close();
            } catch (IOException e4) {
                ThrowableExtension.printStackTrace(e4);
            }
            return null;
        }
    }

    private static byte[] d(byte[] bArr, int i) {
        if (bArr.length == i) {
            return bArr;
        }
        if (i > 0 && i < bArr.length) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, i);
            return bArr2;
        }
        return null;
    }

    public static String a(InputStream inputStream) {
        String e = e(c(inputStream, 8), true);
        if (e == null) {
            return com.pushsdk.a.d;
        }
        if (e.startsWith("ffd8")) {
            return "image/jpeg";
        }
        if (e.startsWith("89504e47")) {
            return "image/png";
        }
        if (e.startsWith("47494638")) {
            return "image/gif";
        }
        if (!e.startsWith("424d")) {
            return com.pushsdk.a.d;
        }
        return "image/bmp";
    }

    public static String b(InputStream inputStream) {
        String e = e(c(inputStream, 8), true);
        if (e == null) {
            return com.pushsdk.a.d;
        }
        if (e.startsWith("ffd8")) {
            return ".jpg";
        }
        if (e.startsWith("89504e47")) {
            return ".png";
        }
        if (e.startsWith("47494638")) {
            return ".gif";
        }
        if (e.startsWith("424d")) {
            return ".bmp";
        }
        return e;
    }

    private static String e(byte[] bArr, boolean z) {
        String str;
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            if (z) {
                str = "%02x";
            } else {
                str = "%02X";
            }
            sb.append(h.h(str, Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
