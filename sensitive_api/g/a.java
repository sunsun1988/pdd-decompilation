package com.xunmeng.pinduoduo.sensitive_api.g;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.l.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static volatile Class<? extends b> c;
    private static volatile a d;
    private static volatile b e;
    private b f = new com.xunmeng.pinduoduo.sensitive_api.l.a();

    public static a a() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    private static void g() {
        c = com.xunmeng.pinduoduo.sensitive_api_impl.k.b.class;
    }

    public b b() {
        if (c == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nh", "0");
            return this.f;
        }
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    try {
                        e = c.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception unused) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ni\u0005\u0007%s", "0", c.getName());
                        return this.f;
                    }
                }
            }
        }
        return e;
    }

    private a() {
        h();
    }

    static {
        g();
    }

    private void h() {
    }
}
