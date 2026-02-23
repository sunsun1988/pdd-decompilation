package com.xunmeng.pinduoduo.home.base.d;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static synchronized void a(String str, String str2) {
        synchronized (f.class) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.apm.common.utils.d.b(str2, d(str));
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Gh", "0");
        }
    }

    public static synchronized String b(String str) {
        synchronized (f.class) {
            if (TextUtils.isEmpty(str)) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073GC", "0");
                return null;
            }
            return com.xunmeng.pinduoduo.apm.common.utils.d.d(l.H(d(str)));
        }
    }

    public static synchronized void c(String str) {
        synchronized (f.class) {
            if (TextUtils.isEmpty(str)) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073GR", "0");
                return;
            }
            if (!StorageApi.h(d(str), "com.xunmeng.pinduoduo.home.base.cache.HomeDiskCache")) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073He\u0005\u0007%s", "0", str);
            }
        }
    }

    private static File d(String str) {
        return new File(e(), str);
    }

    private static File e() {
        File file = new File(l.H(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(NewBaseApplication.getContext(), SceneType.HOME)), "pdd_home_cache");
        if (!l.G(file) && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.home.base.cache.a_0#a")) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Ho", "0");
        }
        return file;
    }
}
