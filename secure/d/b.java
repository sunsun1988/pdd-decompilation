package com.xunmeng.pinduoduo.secure.d;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static byte[] c(String str) throws IOException {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(fileInputStream.available());
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
            c.b(fileInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray == null) {
                byteArray = com.pushsdk.a.d.getBytes();
            }
            c.a(fileInputStream);
            c.a(byteArrayOutputStream);
            return byteArray;
        } catch (Throwable th4) {
            th = th4;
            c.a(fileInputStream);
            c.a(byteArrayOutputStream);
            throw th;
        }
    }

    public static void d(String str, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            c.b(byteArrayInputStream, fileOutputStream);
            c.a(byteArrayInputStream);
            c.a(fileOutputStream);
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream2 = byteArrayInputStream;
            c.a(byteArrayInputStream2);
            c.a(fileOutputStream);
            throw th;
        }
    }

    public static void a(Context context, String str, byte[] bArr) {
        String e = e(context, str);
        if (e != null) {
            try {
                d(e, bArr);
            } catch (IOException e2) {
                e.h("Pdd.FileUtil", "saveCacheFile, %s, " + e2, str);
            }
        }
    }

    public static byte[] b(Context context, String str) {
        String e = e(context, str);
        if (e != null) {
            try {
                return c(e);
            } catch (IOException e2) {
                e.h("Pdd.FileUtil", "getFileCache, %s, " + e2, str);
                return null;
            }
        }
        return null;
    }

    private static String e(Context context, String str) {
        File E = l.E(context);
        if (E != null) {
            File file = new File(E, "secure");
            if (!l.G(file)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.secure.util.a_1#b");
            }
            return l.H(new File(file, str + ".cache"));
        }
        return null;
    }
}
