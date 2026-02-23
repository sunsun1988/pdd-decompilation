package com.xunmeng.pinduoduo.ut.util;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static int d = -1;

    public static boolean c(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075v7\u0005\u0007%s", "0", Integer.valueOf(i));
        boolean hasPermission = com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "OVERLAY");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075v8\u0005\u0007%s", "0", Boolean.valueOf(hasPermission));
        b.f25183a.putInt("old_float_window_permission_key", hasPermission ? 1 : 0);
        return (i == -1 || hasPermission == i) ? false : true;
    }

    public static boolean a() {
        boolean hasPermission = com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "OVERLAY");
        Logger.logI("FloatWindowPermissionCheckUtil", "checkFloatWindowPermissionChange:" + hasPermission, "0");
        int i = d;
        d = hasPermission ? 1 : 0;
        if (i != -1 && hasPermission != i) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        boolean hasPermission = com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "OVERLAY");
        Logger.logI("FloatWindowPermissionCheckUtil", "checkFloatWindowPermissionChange:" + hasPermission, "0");
        int i = b.f25183a.getInt("old_float_window_permission_key", -1);
        b.f25183a.putInt("old_float_window_permission_key", hasPermission ? 1 : 0);
        if (i != -1 && hasPermission != i) {
            return true;
        }
        return false;
    }
}
