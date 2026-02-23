package com.xunmeng.pinduoduo.arch.vita.utils;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static boolean b(List<String> list, String str, String str2) {
        String str3;
        String str4;
        File file;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str5 = (String) V.next();
            int n = com.xunmeng.pinduoduo.aop_defensor.l.n(str5, 47);
            if (n >= 0) {
                str4 = com.xunmeng.pinduoduo.aop_defensor.i.b(str5, 0, n);
                str3 = com.xunmeng.pinduoduo.aop_defensor.i.a(str5, n + 1);
            } else {
                str3 = str5;
                str4 = com.pushsdk.a.d;
            }
            File file2 = new File(str, str5);
            if (!ac.d(str4)) {
                File file3 = new File(str2, str4);
                if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file3) && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file3, "com.xunmeng.pinduoduo.arch.vita.utils.d_0#a")) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fd\u0005\u0007%s\u0005\u0007%s", "0", str2, str4);
                    return false;
                }
                file = new File(file3, str3);
            } else {
                file = new File(str2, str5);
            }
            if (!c(file2, file)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Fj\u0005\u0007%s\u0005\u0007%s", "0", file2, file);
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        boolean c;
        File file = new File(str);
        File file2 = new File(str2);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dx\u0005\u0007%s", "0", file.getAbsolutePath());
            return false;
        }
        if (file2.getParentFile() != null && !com.xunmeng.pinduoduo.aop_defensor.l.G(file2.getParentFile())) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2.getParentFile(), "com.xunmeng.pinduoduo.arch.vita.utils.d_0#a");
        }
        if (file.isFile()) {
            if (StorageApi.b(file, file2, "com.xunmeng.pinduoduo.arch.vita.utils.d_0")) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    c = file2.toPath().equals(Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072DE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(c), str, str2);
                } catch (Exception e) {
                    Logger.e("Vita.FileUtils", "Files move error", e);
                    c = c(file, file2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072DF\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(c), str);
                }
            } else {
                c = c(file, file2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072E6\u0005\u0007%s", "0", Boolean.valueOf(c));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072E7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(c), str, str2);
            return c;
        } else if (file.isDirectory()) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
                boolean b = StorageApi.b(file, file2, "com.xunmeng.pinduoduo.arch.vita.utils.d_0");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ee\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(b), str, str2);
                return b;
            }
            if (file2.isFile()) {
                boolean d = com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file2, "BS");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ef\u0005\u0007%s", "0", Boolean.valueOf(d));
                if (!d) {
                    return false;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Eg\u0005\u0007%s", "0", file2.getAbsolutePath());
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                boolean z = true;
                for (File file3 : listFiles) {
                    if (!a(str + File.separator + file3.getName(), str2 + File.separator + file3.getName())) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072EE\u0005\u0007%s", "0", file3.getAbsolutePath());
                        z = false;
                    }
                }
                return z;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Eh", "0");
            return false;
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072EF\u0005\u0007%s", "0", file.getName());
            return false;
        }
    }

    public static boolean c(File file, File file2) {
        FileOutputStream fileOutputStream;
        if (!file.isFile()) {
            return false;
        }
        if (file2.getParentFile() != null && !com.xunmeng.pinduoduo.aop_defensor.l.G(file2.getParentFile())) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2.getParentFile(), "com.xunmeng.pinduoduo.arch.vita.utils.d_0#a");
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.flush();
                            com.aimi.android.common.util.g.d(fileInputStream2);
                            com.aimi.android.common.util.g.d(fileOutputStream);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.e("Vita.FileUtils", "copy file fail when copy folder", e);
                        com.aimi.android.common.util.g.d(fileInputStream);
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        com.aimi.android.common.util.g.d(fileInputStream);
                        com.aimi.android.common.util.g.d(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    com.aimi.android.common.util.g.d(fileInputStream);
                    com.aimi.android.common.util.g.d(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void d(String str, String str2) throws Exception {
        FileOutputStream fileOutputStream;
        InputStream open;
        String str3;
        String[] list = com.xunmeng.pinduoduo.arch.vita.b.a.C().getAssets().list(str);
        if (list != null && list.length > 0) {
            for (String str4 : list) {
                if (str != null && !com.pushsdk.a.d.equals(str) && !File.separator.equals(str)) {
                    if (str.endsWith(File.separator)) {
                        str3 = str + str4;
                    } else {
                        str3 = str + File.separator + str4;
                    }
                } else {
                    str3 = str4;
                }
                d(str3, str2 + File.separator + str4);
            }
            return;
        }
        InputStream inputStream = null;
        try {
            File file = new File(str2);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file.getParentFile(), "com.xunmeng.pinduoduo.arch.vita.utils.d_0#c");
            }
            open = com.xunmeng.pinduoduo.arch.vita.b.a.C().getAssets().open(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    xmg.mobilebase.sevenfaith.a.a.a.b.g(open);
                    xmg.mobilebase.sevenfaith.a.a.a.b.g(fileOutputStream);
                    return;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = open;
            th = th;
            xmg.mobilebase.sevenfaith.a.a.a.b.g(inputStream);
            xmg.mobilebase.sevenfaith.a.a.a.b.g(fileOutputStream);
            throw th;
        }
    }

    public static long e(File file) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return 0L;
        }
        if (file.isDirectory()) {
            return f(file);
        }
        return file.length();
    }

    private static long f(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return 0L;
        }
        long j = 0;
        for (File file2 : listFiles) {
            j += g(file2);
            if (j < 0) {
                break;
            }
        }
        return j;
    }

    private static long g(File file) {
        if (file.isDirectory()) {
            return f(file);
        }
        return file.length();
    }
}
