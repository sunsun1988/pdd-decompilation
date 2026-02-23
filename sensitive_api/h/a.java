package com.xunmeng.pinduoduo.sensitive_api.h;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.sensitive_api.e.b;
import com.xunmeng.pinduoduo.sensitive_api.g;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a(String str, String str2, String str3) {
        f().a(str, str2, str3);
    }

    public static void b(int i, String str, String str2, String str3) {
        f().c(i, str, str2, str3);
    }

    @Deprecated
    public static void c(String str, String str2, String str3) {
        f().b(str, str2, str3);
    }

    public static void d(String str, String str2, String str3) {
        f().d(str, str2, str3);
    }

    public static void e(String str, String str2) {
        f().e(str, str2);
    }

    private static g f() {
        try {
            return b.h().h().newInstance();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }
}
