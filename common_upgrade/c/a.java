package com.xunmeng.pinduoduo.common_upgrade.c;

import android.app.PddActivityThread;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static String c = "";

    public static String a() {
        String str;
        if (AbTest.instance().isFlowControl("not_support_multi_architecture", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073eF", "0");
            return com.pushsdk.a.d;
        } else if (!TextUtils.isEmpty(c)) {
            return c;
        } else {
            String k = n.k(PddActivityThread.getApplication());
            c = k;
            if (TextUtils.isEmpty(k)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073eX", "0");
                HashMap hashMap = new HashMap();
                l.I(hashMap, "event", "failed_apk_arch");
                c.a(10295L, null, hashMap, null, null);
                ArrayList arrayList = new ArrayList();
                if (Build.VERSION.SDK_INT >= 21) {
                    Collections.addAll(arrayList, Build.SUPPORTED_ABIS);
                }
                if (l.u(arrayList) == 0) {
                    arrayList.add(Build.CPU_ABI);
                    arrayList.add(Build.CPU_ABI2);
                }
                if (arrayList.contains("arm64-v8a")) {
                    str = "ARM64";
                } else {
                    str = "ARM32";
                }
                c = str;
            }
            return c;
        }
    }

    public static String b() {
        if (n.j()) {
            return "arm64-v8a";
        }
        return "armeabi-v7a";
    }
}
