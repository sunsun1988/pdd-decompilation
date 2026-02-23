package com.xunmeng.pinduoduo.chat.api.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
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

    public static boolean a(String str) {
        try {
            return "image/jpeg".equals(b(new FileInputStream(str)));
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b(InputStream inputStream) {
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
                    PLog.logE("ImMimeTypeHelper", "close " + e.getMessage(), "0");
                }
                return d;
            } catch (IOException e2) {
                PLog.logE("ImMimeTypeHelper", com.pushsdk.a.d + e2.getMessage(), "0");
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    PLog.logE("ImMimeTypeHelper", "close " + e3.getMessage(), "0");
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                PLog.logE("ImMimeTypeHelper", "close " + e4.getMessage(), "0");
            }
            throw th;
        }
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
