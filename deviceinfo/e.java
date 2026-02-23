package com.xunmeng.pinduoduo.deviceinfo;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private b D;

    /* renamed from: a  reason: collision with root package name */
    public final String f14321a = "unknown";

    public String A() {
        return this.D.B();
    }

    public String B() {
        return this.D.C();
    }

    public String C() {
        return this.D.D();
    }

    public String b() {
        return this.D.c();
    }

    public String c() {
        return this.D.d();
    }

    public String d() {
        return this.D.e();
    }

    public String e() {
        return this.D.f();
    }

    public String f() {
        return this.D.t();
    }

    public String g() {
        return this.D.u();
    }

    public String h() {
        return this.D.v();
    }

    public String i() {
        return this.D.w();
    }

    public String j() {
        return this.D.x();
    }

    public String k() {
        return this.D.y();
    }

    public String l() {
        int g = this.D.g();
        if (g == -1) {
            return "unknown";
        }
        return String.valueOf(g);
    }

    public String m() {
        int h = this.D.h();
        if (h == -1) {
            return "unknown";
        }
        return String.valueOf(h);
    }

    public String n() {
        String valueOf = String.valueOf(this.D.i());
        if (l.R("-1.0", valueOf)) {
            return "unknown";
        }
        return valueOf;
    }

    public String o() {
        int j = this.D.j();
        if (j == -1) {
            return "unknown";
        }
        return String.valueOf(j);
    }

    public String p() {
        String valueOf = String.valueOf(this.D.k());
        if (l.R("-1.0", valueOf)) {
            return "unknown";
        }
        return valueOf + "Hz";
    }

    public String q() {
        return String.valueOf(this.D.l());
    }

    public String r() {
        return String.valueOf(this.D.m());
    }

    public String s() {
        return String.valueOf(this.D.n());
    }

    public String t() {
        long o = this.D.o();
        if (o == -1) {
            return "unknown";
        }
        return com.xunmeng.pinduoduo.deviceinfo.a.a.a(o, 1000);
    }

    public String u() {
        long p = this.D.p();
        if (p == -1) {
            return "unknown";
        }
        return com.xunmeng.pinduoduo.deviceinfo.a.a.a(p, 1000);
    }

    public String v() {
        int q = this.D.q();
        if (q == -1) {
            return "unknown";
        }
        return String.valueOf(q);
    }

    public String w() {
        return this.D.r();
    }

    public String x() {
        return this.D.s();
    }

    public String y() {
        return this.D.z();
    }

    public String z() {
        return this.D.A();
    }

    public e(Context context) {
        if (this.D == null) {
            this.D = new b(context);
        }
    }
}
