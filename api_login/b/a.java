package com.xunmeng.pinduoduo.api_login.b;

import com.xunmeng.pinduoduo.api_login.interfaces.c;
import com.xunmeng.pinduoduo.login.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a c;
    private c d = g();

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    private c g() {
        return new f();
    }

    private a() {
        f();
    }

    static {
        e();
    }

    private static void e() {
    }

    private void f() {
    }

    public c b() {
        return this.d;
    }
}
