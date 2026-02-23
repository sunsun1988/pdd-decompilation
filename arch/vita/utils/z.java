package com.xunmeng.pinduoduo.arch.vita.utils;

import android.app.PddActivityThread;
import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class z {
    public static void e(final File file, final Set<String> set) {
        file.listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.arch.vita.utils.z.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2.isDirectory()) {
                    z.f(file, file2, set);
                } else {
                    String g = z.g(file2, file);
                    if (!set.contains(g) && !g.endsWith(".manifest") && !g.endsWith(".dirty")) {
                        StorageApi.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.utils.o_0$1");
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072DS\u0005\u0007%s", "0", file2.getAbsolutePath());
                    }
                }
                return false;
            }
        });
    }

    public static void f(final File file, File file2, final Set<String> set) {
        file2.listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.arch.vita.utils.z.2
            @Override // java.io.FileFilter
            public boolean accept(File file3) {
                if (file3.isDirectory()) {
                    z.f(file, file3, set);
                    return false;
                }
                String g = z.g(file3, file);
                if (!set.contains(g) && !g.endsWith(".manifest")) {
                    StorageApi.a.a(file3, "com.xunmeng.pinduoduo.arch.vita.utils.o_0$2");
                    return false;
                }
                return false;
            }
        });
    }

    public static boolean j(String str, FileInputStream fileInputStream) {
        try {
            Signature signature = Signature.getInstance("SHA256WithRSA");
            signature.initVerify(q(com.xunmeng.pinduoduo.basekit.commonutil.a.b("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCrk8GtjzMCjEJo10ykGYKv3tmNVutw1ZbnxoYk2k+I3Mu/+ZVc0b3DyHsnr/RfnkPRborUAlyRkER4D3xH9RHdZNFyTJTVuoObNeabUTbTBz+E7u4e803zlYtRE+ZmmBArXTvHKt88irzhRen4zxVaU6EbcqxurZGL/vOjQU1kVQIDAQAB")));
            byte[] bArr = new byte[32768];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (-1 != read) {
                    signature.update(bArr, 0, read);
                } else {
                    return signature.verify(com.xunmeng.pinduoduo.basekit.commonutil.a.b(str));
                }
            }
        } catch (Exception e) {
            Logger.e("Vita.VitaUtils", "verifySign failed", e);
            return false;
        }
    }

    public static void k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Logger.e("Vita.VitaUtils", "close input stream exception", e);
            }
        }
    }

    public static void m(ZipInputStream zipInputStream, String str) throws Exception {
        File file = new File(str);
        if (!file.exists()) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.vita.utils.o_0#a");
        }
        byte[] bArr = new byte[1024];
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("../")) {
                nextEntry = zipInputStream.getNextEntry();
            } else {
                File file2 = new File(str + File.separator + name);
                if (nextEntry.isDirectory()) {
                    if (!file2.exists()) {
                        com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.utils.o_0#a");
                    }
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String absolutePath = file2.getAbsolutePath();
                    File file3 = new File(absolutePath.substring(0, absolutePath.lastIndexOf(File.separator)));
                    if (!file3.exists()) {
                        com.xunmeng.pinduoduo.app_storage.monitor.a.a(file3, "com.xunmeng.pinduoduo.arch.vita.utils.o_0#a");
                    }
                    FileOutputStream fileOutputStream = null;
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                        while (true) {
                            try {
                                int read = zipInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, read);
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                k(fileOutputStream);
                                throw th;
                            }
                        }
                        k(fileOutputStream2);
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        zipInputStream.closeEntry();
    }

    public static float o(float f) {
        return new BigDecimal(f).setScale(2, 4).floatValue();
    }

    private static PublicKey q(byte[] bArr) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static boolean a(Context context) {
        return com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.aop_defensor.l.F(context), PddActivityThread.currentProcessName());
    }

    public static boolean b() {
        try {
            return PddActivityThread.currentApplication().getApplicationContext().getPackageName().equals(PddActivityThread.currentProcessName());
        } catch (Exception e) {
            Logger.e("Vita.VitaUtils", "get isMainProcess exception", e);
            return false;
        }
    }

    public static boolean c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                d(file2);
            }
            StorageApi.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.utils.o_0");
        }
    }

    public static String g(File file, File file2) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(file2.getAbsolutePath());
        if (m >= com.xunmeng.pinduoduo.aop_defensor.l.m(file.getAbsolutePath())) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.a(file.getAbsolutePath(), m + 1);
    }

    @Deprecated
    public static boolean h(String str, String str2) {
        return v.a(str, str2);
    }

    @Deprecated
    public static boolean i(String str, String str2) {
        return v.c(str, str2);
    }

    public static long l() {
        StatFs statFs = new StatFs(com.xunmeng.pinduoduo.aop_defensor.l.H(Environment.getDataDirectory()));
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static String n(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith(File.separator)) {
            return com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        return str;
    }

    public static boolean p(String str) {
        return TextUtils.equals("0.0.0", com.xunmeng.pinduoduo.arch.vita.b.a.g().c(str));
    }
}
