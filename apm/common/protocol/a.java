package com.xunmeng.pinduoduo.apm.common.protocol;

import android.app.Application;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a r;
    private String l;
    private String m;
    private String n;
    private int o = -1;
    private int p = -1;
    private Map<String, String> q = new ConcurrentHashMap();

    public static a a() {
        if (r != null) {
            return r;
        }
        synchronized (a.class) {
            if (r != null) {
                return r;
            }
            r = new a();
            return r;
        }
    }

    public static boolean g(String str) {
        return str.startsWith("100000000000");
    }

    public String d() {
        if (TextUtils.isEmpty(this.l)) {
            this.l = com.xunmeng.pinduoduo.apm.common.c.h().o().p(com.xunmeng.pinduoduo.apm.common.c.h().n());
        }
        return this.l;
    }

    public String e() {
        if (TextUtils.isEmpty(this.m)) {
            com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
            if (o != null) {
                this.m = o.d();
            } else {
                this.m = "1000000000004";
            }
        }
        return this.m;
    }

    public String h() {
        if (TextUtils.isEmpty(this.n) || l.S("unknown", this.n)) {
            this.n = com.xunmeng.pinduoduo.apm.common.c.h().o().l();
        }
        return this.n;
    }

    public boolean i() {
        int i = this.o;
        if (i == -1) {
            if (!com.xunmeng.pinduoduo.apm.common.utils.c.b() && !com.xunmeng.pinduoduo.apm.common.utils.c.c()) {
                return false;
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            return true;
        }
    }

    public boolean j() {
        int i = this.p;
        if (i == -1) {
            return com.xunmeng.pinduoduo.apm.common.utils.b.k(com.xunmeng.pinduoduo.apm.common.c.h().n());
        }
        if (i == 1) {
            return true;
        }
        return false;
    }

    private a() {
    }

    public void b() {
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        this.p = com.xunmeng.pinduoduo.apm.common.utils.b.k(n) ? 1 : 0;
        this.n = o.l();
        this.m = o.d();
        this.o = com.xunmeng.pinduoduo.apm.common.utils.c.a() ? 1 : 0;
    }

    public boolean f() {
        return g(e());
    }

    public boolean k() {
        return com.xunmeng.pinduoduo.apm.common.c.h().o().i();
    }

    public Map<String, String> c() {
        return this.q;
    }
}
