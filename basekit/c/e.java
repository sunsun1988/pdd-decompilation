package com.xunmeng.pinduoduo.basekit.c;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    public static boolean a(Activity activity) {
        if (!RomOsUtil.p() && !RomOsUtil.q()) {
            return false;
        }
        String configuration = activity.getResources().getConfiguration().toString();
        if (TextUtils.isEmpty(configuration)) {
            return false;
        }
        if (!configuration.contains("hwMultiwindow-magic") && !configuration.contains("hw-magic-windows")) {
            return false;
        }
        return true;
    }

    public static boolean b(Activity activity) {
        if (!RomOsUtil.p() && !RomOsUtil.q()) {
            return false;
        }
        String configuration = activity.getResources().getConfiguration().toString();
        if (TextUtils.isEmpty(configuration) || !configuration.contains("split-screen-primary")) {
            return false;
        }
        return true;
    }

    public static boolean c(Activity activity) {
        if (!RomOsUtil.p() && !RomOsUtil.q()) {
            return false;
        }
        String configuration = activity.getResources().getConfiguration().toString();
        if (TextUtils.isEmpty(configuration) || !configuration.contains("hwMultiwindow-freeform")) {
            return false;
        }
        return true;
    }

    public static boolean d(Activity activity) {
        if (!RomOsUtil.p() && !RomOsUtil.q()) {
            return false;
        }
        String configuration = activity.getResources().getConfiguration().toString();
        if (TextUtils.isEmpty(configuration)) {
            return false;
        }
        if (!configuration.contains("hwMultiwindow-primary") && !configuration.contains("hwMultiwindow-secondary")) {
            return false;
        }
        return true;
    }
}
