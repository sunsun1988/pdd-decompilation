package com.xunmeng.pinduoduo.event.a;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static b e;

    private static b f() {
        b bVar = e;
        if (bVar != null) {
            return bVar;
        }
        synchronized (a.class) {
            if (e == null) {
                Class<? extends b> cls = com.xunmeng.pinduoduo.event.a.a().g;
                if (cls != null) {
                    try {
                        e = cls.newInstance();
                    } catch (Exception e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                }
                if (e == null) {
                    e = (b) com.xunmeng.pinduoduo.event.b.a.a(b.class);
                }
            }
        }
        return e;
    }

    public static boolean a(String str) {
        return f().a(str);
    }

    public static boolean b() {
        return f().b();
    }

    public static boolean c(String str) {
        return f().c(str);
    }

    public static boolean d() {
        return f().d();
    }
}
