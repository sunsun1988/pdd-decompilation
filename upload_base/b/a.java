package com.xunmeng.pinduoduo.upload_base.b;

import android.media.ExifInterface;
import com.android.efix.d;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25150a;

    public static int b(String str) {
        e c = d.c(new Object[]{str}, null, f25150a, true, 17968);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!c(str)) {
            return 0;
        }
        try {
            return e(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return 0;
        }
    }

    public static boolean c(String str) {
        e c = d.c(new Object[]{str}, null, f25150a, true, 17971);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            return "image/jpeg".equals(d(new FileInputStream(str)));
        } catch (Exception unused) {
            return false;
        }
    }

    public static String d(InputStream inputStream) {
        e c = d.c(new Object[]{inputStream}, null, f25150a, true, 17972);
        if (c.f1422a) {
            return (String) c.b;
        }
        String f = f(g(inputStream, 8), true);
        if (f == null) {
            return com.pushsdk.a.d;
        }
        if (f.startsWith("ffd8")) {
            return "image/jpeg";
        }
        if (f.startsWith("89504e47")) {
            return "image/png";
        }
        if (f.startsWith("47494638")) {
            return "image/gif";
        }
        if (!f.startsWith("424d")) {
            return com.pushsdk.a.d;
        }
        return "image/bmp";
    }

    private static int e(int i) {
        if (i != 3) {
            if (i != 6) {
                if (i != 8) {
                    return 0;
                }
                return 270;
            }
            return 90;
        }
        return 180;
    }

    private static String f(byte[] bArr, boolean z) {
        String str;
        e c = d.c(new Object[]{bArr, new Byte(z ? (byte) 1 : (byte) 0)}, null, f25150a, true, 17979);
        if (c.f1422a) {
            return (String) c.b;
        }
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

    private static byte[] g(InputStream inputStream, int i) {
        e c = d.c(new Object[]{inputStream, new Integer(i)}, null, f25150a, true, 17982);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[i];
        try {
            try {
                byte[] h = h(bArr, inputStream.read(bArr));
                try {
                    inputStream.close();
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                return h;
            } catch (IOException e2) {
                ThrowableExtension.printStackTrace(e2);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    ThrowableExtension.printStackTrace(e3);
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                ThrowableExtension.printStackTrace(e4);
            }
            throw th;
        }
    }

    private static byte[] h(byte[] bArr, int i) {
        e c = d.c(new Object[]{bArr, new Integer(i)}, null, f25150a, true, 17985);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (bArr.length == i) {
            return bArr;
        }
        if (i <= 0 || i >= bArr.length) {
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }
}
