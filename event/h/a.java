package com.xunmeng.pinduoduo.event.h;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static b f;

    private static b g() {
        b bVar = f;
        if (bVar != null) {
            return bVar;
        }
        synchronized (a.class) {
            if (f == null) {
                Class<? extends b> cls = com.xunmeng.pinduoduo.event.a.a().d;
                if (cls != null) {
                    try {
                        f = cls.newInstance();
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
                if (f == null) {
                    f = (b) com.xunmeng.pinduoduo.event.b.a.a(b.class);
                }
            }
        }
        return f;
    }

    public static void a(String str, String str2) {
        g().a(str, str2);
    }

    public static void b(String str, String str2, Object... objArr) {
        g().b(str, str2, objArr);
    }

    public static void c(String str, String str2) {
        g().c(str, str2);
    }

    public static void d(String str, String str2, Object... objArr) {
        g().d(str, str2, objArr);
    }

    public static void e(String str, Throwable th) {
        g().e(str, th);
    }

    private a() {
    }
}
