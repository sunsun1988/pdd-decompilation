package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    public static DisplayMetrics a(Activity activity) {
        final DisplayMetrics displayMetrics = new DisplayMetrics();
        if (activity == null) {
            return displayMetrics;
        }
        WindowManager windowManager = activity.getWindowManager();
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(windowManager.getDefaultDisplay()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(displayMetrics) { // from class: com.xunmeng.pinduoduo.social.common.util.r
                    private final DisplayMetrics b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((Display) obj).getRealMetrics(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = displayMetrics;
                    }
                });
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(windowManager.getDefaultDisplay()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(displayMetrics) { // from class: com.xunmeng.pinduoduo.social.common.util.s
                    private final DisplayMetrics b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        com.xunmeng.pinduoduo.aop_defensor.d.e((Display) obj, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = displayMetrics;
                    }
                });
            }
        }
        return displayMetrics;
    }

    public static void b(Activity activity) {
        DisplayMetrics a2 = a(activity);
        PLog.logI("SocialDisplayUtils", "---printDisplayMetrics---widthPixels=" + a2.widthPixels + ", heightPixels=" + a2.heightPixels + ", density=" + a2.density + ", densityDpi=" + a2.densityDpi, "0");
    }
}
