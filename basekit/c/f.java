package com.xunmeng.pinduoduo.basekit.c;

import android.app.Activity;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public static boolean a(Activity activity) {
        if (!e.a(activity) && !g(activity) && !h.a(activity) && !e(activity)) {
            return false;
        }
        return true;
    }

    public static boolean b(Activity activity) {
        return e.d(activity);
    }

    public static boolean c(Activity activity) {
        boolean z;
        String configuration = activity.getResources().getConfiguration().toString();
        if (!configuration.contains("split-screen-primary") && !configuration.contains("split-screen-secondary")) {
            z = false;
        } else {
            z = true;
        }
        Logger.logI("Pdd.MultiWindowHelper", "isInSpiltWindow:" + z, "0");
        return z;
    }

    public static boolean d(Activity activity) {
        boolean z;
        if (!activity.getResources().getConfiguration().toString().contains("freeform") && !f(activity)) {
            z = false;
        } else {
            z = true;
        }
        Logger.logI("Pdd.MultiWindowHelper", "isInFreeFormWindow:" + z, "0");
        return z;
    }

    public static boolean e(Activity activity) {
        if (!RomOsUtil.m() && !l.S("oneplus", Build.MANUFACTURER)) {
            return false;
        }
        boolean contains = activity.getResources().getConfiguration().toString().contains("oplus-magic-windows");
        Logger.logI("Pdd.MultiWindowHelper", "isOppoInMagicWindow:" + contains, "0");
        return contains;
    }

    private static boolean f(Activity activity) {
        if (!RomOsUtil.m() && !l.S("oneplus", Build.MANUFACTURER)) {
            return false;
        }
        boolean contains = activity.getResources().getConfiguration().toString().contains("mWindowingMode=100");
        Logger.logI("Pdd.MultiWindowHelper", "isOppoInFreeFormWindow:" + contains, "0");
        return contains;
    }

    private static boolean g(Activity activity) {
        if (!RomOsUtil.c()) {
            return false;
        }
        boolean contains = activity.getResources().getConfiguration().toString().contains("multi-landscape");
        Logger.logI("Pdd.MultiWindowHelper", "isVivoInMagicWindow:" + contains, "0");
        return contains;
    }
}
