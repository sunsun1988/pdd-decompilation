package com.xunmeng.pinduoduo.app_push_base;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static boolean a(int i) {
        int a2;
        if (RomOsUtil.b()) {
            String k = RomOsUtil.k();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072en\u0005\u0007%s", "0", k);
            try {
                if (AbTest.instance().isFlowControl("ab_push_version_util_miui_125_5620", true)) {
                    if (k.length() >= 4) {
                        a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(k.substring(1, 3));
                    } else {
                        a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(k.substring(1));
                    }
                } else {
                    a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(k.substring(1));
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072eO\u0005\u0007%d", "0", Integer.valueOf(a2));
                if (a2 != i) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                Logger.e("Pdd.PushBase.VersionUtils", "parse MIUI version exception", th);
            }
        }
        return false;
    }

    public static boolean b() {
        if (RomOsUtil.c() && 30 == Build.VERSION.SDK_INT) {
            return true;
        }
        return false;
    }
}
