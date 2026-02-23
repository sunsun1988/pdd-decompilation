package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static byte[] c(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        if (file == null || !com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e) {
            e = e;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            com.android.meco.base.utils.c.a(fileInputStream);
            com.android.meco.base.utils.c.a(byteArrayOutputStream);
            throw th;
        }
        try {
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        com.android.meco.base.utils.c.a(fileInputStream);
                        com.android.meco.base.utils.c.a(byteArrayOutputStream);
                        return byteArray;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                com.android.meco.base.utils.c.a(fileInputStream);
                com.android.meco.base.utils.c.a(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            PLog.logW("Web.InnerFileUtils", Log.getStackTraceString(e), "0");
            com.android.meco.base.utils.c.a(fileInputStream);
            com.android.meco.base.utils.c.a(byteArrayOutputStream);
            return null;
        }
    }

    public static void f(File file, byte[] bArr) {
        if (file != null && bArr != null && bArr.length != 0) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file.getParentFile())) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.web_util.InnerFileUtils#writeInnerFile");
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArr, 0, bArr.length);
                        com.android.meco.base.utils.c.a(fileOutputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        PLog.logW("Web.InnerFileUtils", Log.getStackTraceString(e), "0");
                        com.android.meco.base.utils.c.a(fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        com.android.meco.base.utils.c.a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    public static File a() {
        return NewBaseApplication.c().getFilesDir();
    }

    public static byte[] b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return c(new File(a(), str));
        }
        return null;
    }

    public static void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(a(), str);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                StorageApi.a.a(file, "com.xunmeng.pinduoduo.web_util.InnerFileUtils");
            }
        }
    }

    public static void e(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str)) {
            f(new File(a(), str), bArr);
        }
    }
}
