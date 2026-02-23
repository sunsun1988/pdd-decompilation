package com.xunmeng.pinduoduo.util;

import android.content.Context;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n {
    public static boolean a(Context context, String str) {
        File E = com.xunmeng.pinduoduo.aop_defensor.l.E(context);
        return com.xunmeng.pinduoduo.aop_defensor.l.G(new File(E, "lib" + File.separator + str));
    }

    public static boolean b(Context context, String str) {
        return com.xunmeng.pinduoduo.aop_defensor.l.G(new File(context.getApplicationInfo().nativeLibraryDir, str));
    }

    public static boolean d(Context context) {
        if (c(context, "libpdd_secure.so") && c(context, "libuser_env.so")) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context, String str) {
        if (!a(context, str) && !b(context, str)) {
            return false;
        }
        return true;
    }
}
