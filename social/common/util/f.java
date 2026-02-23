package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    public static void a(Activity activity, boolean z) {
        if (com.xunmeng.pinduoduo.basekit.util.i.f8802a) {
            com.xunmeng.pinduoduo.basekit.util.i.b(activity, z);
        } else if (com.xunmeng.pinduoduo.basekit.util.n.f8803a) {
            com.xunmeng.pinduoduo.basekit.util.n.b(activity, z);
            if (Build.VERSION.SDK_INT >= 23) {
                c(activity.getWindow(), z);
            }
        } else {
            c(activity.getWindow(), z);
        }
    }

    public static boolean b(Activity activity) {
        if ((activity instanceof BaseActivity) && ((BaseActivity) activity).isSuitForDarkMode()) {
            return true;
        }
        return false;
    }

    private static void c(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            window.clearFlags(201326592);
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            if (z) {
                window.getDecorView().setSystemUiVisibility(systemUiVisibility | 1024 | TDnsSourceType.kDSourceProxy | 8192);
                window.addFlags(Integer.MIN_VALUE);
                return;
            }
            window.getDecorView().setSystemUiVisibility((systemUiVisibility & (-8193)) | 1024);
        }
    }
}
