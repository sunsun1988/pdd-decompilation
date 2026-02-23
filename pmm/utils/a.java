package com.xunmeng.pinduoduo.pmm.utils;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static long a(File file) {
        if (!l.G(file)) {
            return 0L;
        }
        return b(file);
    }

    private static long b(File file) {
        long length = file.length();
        if (file.isFile()) {
            return length;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                length += b(file2);
            }
        }
        return length;
    }
}
