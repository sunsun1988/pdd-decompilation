package com.xunmeng.pinduoduo.social.common.n;

import android.os.Build;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.social.common.util.ci;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static volatile a o;
    private Boolean q = null;
    private Boolean r = null;
    private Boolean s = null;
    private Boolean t = null;
    private Boolean u = null;

    /* renamed from: a  reason: collision with root package name */
    public boolean f22045a = false;
    public boolean b = false;
    public boolean c = true;
    private final boolean p = ci.aD();

    public void e() {
        this.f22045a = true;
        this.c = false;
    }

    public void f() {
        this.b = true;
    }

    public void h() {
        this.f22045a = false;
        this.b = false;
        g(true);
    }

    public static a d() {
        a aVar = o;
        if (aVar == null) {
            synchronized (a.class) {
                aVar = o;
                if (aVar == null) {
                    aVar = new a();
                    o = aVar;
                }
            }
        }
        return aVar;
    }

    public boolean j() {
        if (this.r == null) {
            this.r = Boolean.valueOf(ci.aF());
        }
        if (i() && p.g(this.r) && Build.VERSION.SDK_INT >= 28) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.s == null) {
            this.s = Boolean.valueOf(ci.aG());
        }
        return p.g(this.s);
    }

    public boolean l() {
        if (this.q == null) {
            this.q = Boolean.valueOf(ci.aE());
        }
        if (i() && p.g(this.q)) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.t == null) {
            this.t = Boolean.valueOf(ci.aH());
        }
        if (i() && p.g(this.t)) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.u == null) {
            this.u = Boolean.valueOf(ci.aI());
        }
        if (i() && p.g(this.u)) {
            return true;
        }
        return false;
    }

    private a() {
    }

    public void g(boolean z) {
        this.c = z;
    }

    public boolean i() {
        return this.p;
    }
}
