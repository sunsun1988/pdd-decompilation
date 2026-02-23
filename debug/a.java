package com.xunmeng.pinduoduo.debug;

import android.content.Context;
import android.support.v4.util.c;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a c;
    private c<Context> d = g();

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

    private c<Context> g() {
        return new com.xunmeng.pinduoduo.debug.a.a();
    }

    public void b(Context context) {
        c<Context> cVar = this.d;
        if (cVar != null) {
            cVar.accept(context);
        }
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
}
