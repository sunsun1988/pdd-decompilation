package com.xunmeng.pinduoduo.util;

import android.app.Activity;
import android.os.Build;
import android.view.Window;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {
    public static void a(Window window, int i) {
        if (Build.VERSION.SDK_INT >= 21 && window != null) {
            window.setStatusBarColor(i);
        }
    }

    public static boolean b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 24 && activity != null) {
            return activity.isInMultiWindowMode();
        }
        return false;
    }
}
