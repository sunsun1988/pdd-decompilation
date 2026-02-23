package com.xunmeng.pinduoduo.float_window_base.d;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.sensitive_api.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static boolean c(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            intent.setFlags(268435456);
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.float_window_base.permission.a_1#a");
            return true;
        } catch (Exception e) {
            Logger.e("Pdd.FloatPermissionCompat", e);
            return false;
        }
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 18 && b(context)) {
            return;
        }
        k(context);
    }

    private static boolean d(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.putExtra("extra_pkgname", l.F(context));
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        if (c(context, intent)) {
            return true;
        }
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        return c(context, intent);
    }

    private static boolean e(Context context) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT <= 21) {
            intent.setClassName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity");
            return c(context, intent);
        }
        return false;
    }

    private static boolean f(Context context) {
        Intent d;
        Intent intent = new Intent();
        intent.putExtra("packagename", l.F(context));
        intent.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
        intent.setAction("secure.intent.action.softPermissionDetail");
        if (c(context, intent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 26) {
            d = new Intent("com.iqoo.secure");
            d.setClassName("com.iqoo.secure", "com.iqoo.secure.MainActivity");
        } else {
            d = d.d(context.getPackageManager(), "com.iqoo.secure", "com.xunmeng.pinduoduo.float_window_base.permission.a_1");
        }
        return c(context, d);
    }

    private static boolean h(Context context) {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.setClassName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity");
        intent.putExtra("packageName", l.F(context));
        return c(context, intent);
    }

    private static boolean i(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$OverlaySettingsActivity");
        if (c(context, intent)) {
            return true;
        }
        intent.setClassName("com.qihoo360.mobilesafe", "com.qihoo360.mobilesafe.ui.index.AppEnterActivity");
        return c(context, intent);
    }

    private static boolean j(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Intent intent = new Intent("com.smartisanos.security.action.SWITCHED_PERMISSIONS_NEW");
            intent.setClassName("com.smartisanos.security", "com.smartisanos.security.SwitchedPermissions");
            intent.putExtra("index", 17);
            return c(context, intent);
        }
        Intent intent2 = new Intent("com.smartisanos.security.action.SWITCHED_PERMISSIONS");
        intent2.setClassName("com.smartisanos.security", "com.smartisanos.security.SwitchedPermissions");
        intent2.putExtra("permission", new String[]{"android.permission.SYSTEM_ALERT_WINDOW"});
        return c(context, intent2);
    }

    private static boolean k(Context context) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 23) {
            intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        } else {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        }
        intent.setFlags(268435456);
        intent.setData(r.a("package:" + l.F(context)));
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.float_window_base.permission.a_1#j");
            return true;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    private static boolean b(Context context) {
        if (RomOsUtil.a()) {
            return e(context);
        }
        if (RomOsUtil.e()) {
            return h(context);
        }
        if (RomOsUtil.d()) {
            return g(context);
        }
        if (RomOsUtil.c()) {
            return f(context);
        }
        if (RomOsUtil.f()) {
            return i(context);
        }
        if (RomOsUtil.g()) {
            return j(context);
        }
        if (RomOsUtil.b()) {
            return d(context);
        }
        return false;
    }

    private static boolean g(Context context) {
        return false;
    }
}
