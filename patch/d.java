package com.xunmeng.pinduoduo.patch;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (!l.G(file)) {
            return true;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file2 : listFiles) {
                    if (file2.isFile()) {
                        if (!StorageApi.a.a(file2, "com.xunmeng.pinduoduo.patch.a_5")) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !b(file2)) {
                        return false;
                    }
                }
            }
            return StorageApi.a.a(file, "com.xunmeng.pinduoduo.patch.a_5");
        }
        return false;
    }

    public static boolean a(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return b(file);
        }
        return c(file);
    }

    private static boolean c(File file) {
        if (file != null && (!l.G(file) || (file.isFile() && StorageApi.a.a(file, "com.xunmeng.pinduoduo.patch.a_5")))) {
            return true;
        }
        return false;
    }
}
