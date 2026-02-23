package com.xunmeng.pinduoduo.fastjs.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q {
    public static boolean b(File file) {
        boolean z;
        if (file != null && com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            try {
                if (file.isDirectory()) {
                    z = StorageApi.j(file, "com.xunmeng.pinduoduo.fastjs.utils.FileUtils");
                } else {
                    z = StorageApi.h(file, "com.xunmeng.pinduoduo.fastjs.utils.FileUtils");
                }
            } catch (Throwable th) {
                Logger.i("FASTJS.FileUtils", "deleteFileOrDir", th);
                z = false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ss\u0005\u0007%b", "0", Boolean.valueOf(z));
            return z;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rW", "0");
        return true;
    }

    public static long a(File file) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return 0L;
        }
        return c(file);
    }

    private static long c(File file) {
        long length = file.length();
        if (file.isFile()) {
            return length;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                length += c(file2);
            }
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073rV\u0005\u0007%s\u0005\u0007%s", "0", file.getAbsolutePath(), Long.valueOf(length));
        return length;
    }
}
