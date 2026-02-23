package com.xunmeng.pinduoduo.float_window_base.d;

import android.app.PddActivityThread;
import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(Context context) {
        if (context == null) {
            context = PddActivityThread.getApplication();
        }
        boolean b = RomOsUtil.b();
        boolean hasPermission = com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(context, "OVERLAY");
        if (b) {
            if (hasPermission && b()) {
                return true;
            }
            return false;
        }
        return hasPermission;
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "BACKGROUND_START_ACTIVITY");
    }

    public static void c(Context context) {
        b.a(context);
    }
}
