package com.xunmeng.pinduoduo.apm.leak;

import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static String c;
    private static String d;

    static {
        try {
            d = com.xunmeng.pinduoduo.apm.common.c.h().F() + File.separator + "leak" + File.separator;
            c = com.xunmeng.pinduoduo.apm.common.c.h().F() + File.separator + "leak_600" + File.separator;
        } catch (Throwable unused) {
        }
    }

    public static File a() {
        File file = new File(c);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.apm.leak.d_9#getPapmLeakFilesDir");
        }
        return file;
    }

    public static void b() {
        File file = new File(d);
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.apm.common.utils.d.i(file);
        }
    }
}
