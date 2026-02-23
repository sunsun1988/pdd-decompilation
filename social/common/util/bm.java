package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import com.aimi.android.common.util.BarUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bm {
    public static void a(Activity activity, int i) {
        try {
            Window window = activity.getWindow();
            if (BarUtils.g(activity.getResources())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000750K", "0");
                if (Build.VERSION.SDK_INT >= 21) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000750L", "0");
                    window.setNavigationBarColor(i);
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000750M", "0");
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            PLog.logI("NavigationBarUtils", "onlyHideNavBar Exception:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }
}
