package com.xunmeng.pinduoduo.sensitive_api.e;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static Class<c> k;

    private static c l() {
        try {
            return k.newInstance();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private static void m() {
        k = com.xunmeng.pinduoduo.sensitive_api_impl.g.b.class;
    }

    public static Context a() {
        return l().a();
    }

    public static int b() {
        return l().e();
    }

    public static boolean c() {
        return l().f();
    }

    public static boolean d() {
        return l().b();
    }

    public static void e() {
        l().d();
    }

    public static boolean f() {
        return l().c();
    }

    public static boolean g() {
        return l().i();
    }

    public static a h() {
        return l().g();
    }

    public static boolean i() {
        return l().h();
    }

    public static boolean j(String str, boolean z) {
        return l().j(str, z);
    }

    static {
        m();
    }
}
