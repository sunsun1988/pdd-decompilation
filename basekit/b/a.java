package com.xunmeng.pinduoduo.basekit.b;

import com.xunmeng.pinduoduo.appstartup.a.f;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static b b;
    private static Class<? extends b> c;

    private static synchronized b d() {
        synchronized (a.class) {
            if (b == null) {
                e(c);
                b bVar = b;
                if (bVar != null) {
                    return bVar;
                }
                b = new c();
            }
            return b;
        }
    }

    private static void e(Class<? extends b> cls) {
        if (cls != null) {
            try {
                b = cls.newInstance();
            } catch (Exception unused) {
            }
        }
    }

    private static void f() {
        c = f.class;
    }

    public static void a(Map<String, String> map) {
        d().a(map);
    }

    static {
        f();
    }
}
