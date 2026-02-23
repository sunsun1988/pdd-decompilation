package com.xunmeng.pinduoduo.arch.config.internal;

import com.xunmeng.pinduoduo.arch.config.n;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a i;

    public static a a() {
        if (i == null) {
            synchronized (a.class) {
                if (i == null) {
                    i = new a();
                }
            }
        }
        return i;
    }

    private a() {
        j();
    }

    public void b(String str) {
        n.a().e(str);
    }

    public void c(String str, boolean z) {
        n.a().f(str, z);
    }

    public String d() {
        return n.a().g();
    }

    public String e() {
        return n.a().h();
    }

    public boolean f() {
        return n.a().j();
    }

    public Object g() {
        return n.a().m();
    }

    public String h(String str, String str2) {
        return n.a().d(str, str2);
    }

    private void j() {
        n.b();
    }
}
