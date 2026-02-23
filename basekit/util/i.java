package com.xunmeng.pinduoduo.basekit.util;

import android.app.Activity;
import android.app.PddActivityThread;
import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8802a = d();

    private static boolean e() {
        return com.xunmeng.pinduoduo.aop_defensor.l.S("meizu", Build.MANUFACTURER);
    }

    public static boolean b(Activity activity, boolean z) {
        return z.a(activity, z);
    }

    public static String c() {
        String str;
        try {
            str = com.xunmeng.pinduoduo.sensitive_api.m.v(PddActivityThread.getApplication().getContentResolver(), "mz_app_clone_enabled_pkgs", "com.xunmeng.pinduoduo.basekit.util.FlymeUtils");
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            str = null;
        }
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    private static boolean d() {
        boolean e = e();
        try {
            if (Build.class.getMethod("hasSmartBar", new Class[0]) == null && !e) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return e();
        }
    }
}
