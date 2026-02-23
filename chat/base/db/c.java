package com.xunmeng.pinduoduo.chat.base.db;

import android.os.Build;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static boolean b;
    private static boolean c;
    private static boolean d;

    private static void e(File file) {
        File[] listFiles;
        if (file == null) {
            return;
        }
        f(file);
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (l.G(file2)) {
                    e(file2);
                }
            }
        }
    }

    private static void f(File file) {
        int i;
        int i2;
        int i3;
        if (file == null) {
            return;
        }
        try {
            if (file.canRead()) {
                i = 4;
            } else {
                i = 0;
            }
            if (file.canWrite()) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (file.canExecute()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            int i4 = i | i2 | i3;
            if (file.isDirectory()) {
                if (i == 0 || i2 == 0 || i3 == 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072QU\u0005\u0007%s\u0005\u0007%s", "0", file.getPath(), Integer.valueOf(i4));
                    if (!c) {
                        com.xunmeng.pinduoduo.apm.crash.core.a l = com.xunmeng.pinduoduo.apm.crash.core.a.l();
                        l.x(new Exception("chat directory file permission " + i4));
                        c = true;
                    }
                }
            } else if (i == 0 || i2 == 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072QU\u0005\u0007%s\u0005\u0007%s", "0", file.getPath(), Integer.valueOf(i4));
                if (!b) {
                    com.xunmeng.pinduoduo.apm.crash.core.a l2 = com.xunmeng.pinduoduo.apm.crash.core.a.l();
                    l2.x(new Exception("chat file permission " + i4));
                    b = true;
                }
            }
            if (!file.canRead()) {
                file.setReadable(true);
            }
            if (!file.canWrite()) {
                file.setWritable(true);
            }
            if (file.isDirectory() && !file.canExecute()) {
                file.setExecutable(true);
            }
        } catch (Exception e) {
            PLog.logE("ReadWritePermissionHelper", l.s(e), "0");
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    public static void a() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_check_read_write_permission_6220", true) && !d) {
            d = true;
            if (Build.VERSION.SDK_INT >= 24) {
                f(NewBaseApplication.b.getDataDir());
                f(l.E(NewBaseApplication.b));
                e(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(NewBaseApplication.b, SceneType.CHAT));
                e(com.xunmeng.pinduoduo.sensitive_api.storage.l.c(NewBaseApplication.b, SceneType.DATA_BASES));
            }
        }
    }
}
