package com.xunmeng.pinduoduo.home.base.d;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static volatile Boolean e;

    public static boolean a() {
        if (e == null) {
            synchronized (d.class) {
                if (e == null) {
                    e = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_home_new_disk_cache_6490", true));
                }
            }
        }
        return p.g(e);
    }

    public static void b(String str, String str2) {
        if (a()) {
            f.a(str, str2);
            com.aimi.android.common.util.c.f1119a.put(str, str2);
            return;
        }
        com.aimi.android.common.util.c.f1119a.put(str, str2);
    }

    public static String c(String str) {
        if (a()) {
            String b = f.b(str);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Gn\u0005\u0007%s", "0", str);
            if (TextUtils.isEmpty(b)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Gx\u0005\u0007%s", "0", str);
                b = com.aimi.android.common.util.c.f1119a.get(str);
                if (!TextUtils.isEmpty(b)) {
                    f.a(str, b);
                }
            }
            return b;
        }
        return com.aimi.android.common.util.c.f1119a.get(str);
    }

    public static void d(String str) {
        if (a()) {
            f.c(str);
            com.aimi.android.common.util.c.f1119a.remove(str);
            return;
        }
        com.aimi.android.common.util.c.f1119a.remove(str);
    }
}
