package com.xunmeng.pinduoduo.chat.base.lego;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.ViewSwitcher;
import com.aimi.android.hybrid.bridge.Bridge;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.WebSceneTimingInfo;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.meepo.core.model.ErrorViewContent;
import com.xunmeng.pinduoduo.meepo.core.model.HeaderRefreshConfig;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class al implements Page {
    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.l r() {
        return new com.xunmeng.pinduoduo.meepo.core.base.l() { // from class: com.xunmeng.pinduoduo.chat.base.lego.al.1
            @Override // com.xunmeng.pinduoduo.meepo.core.base.l
            public List<com.xunmeng.pinduoduo.meepo.core.base.a> b(Class<? extends com.xunmeng.pinduoduo.meepo.core.base.c> cls) {
                return null;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public WebSceneTimingInfo s() {
        return new WebSceneTimingInfo();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.a t() {
        return new com.aimi.android.hybrid.b.a();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.g u() {
        return new com.xunmeng.pinduoduo.meepo.core.base.g() { // from class: com.xunmeng.pinduoduo.chat.base.lego.al.2
            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public ViewSwitcher C() {
                return com.xunmeng.pinduoduo.meepo.core.base.h.j(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public com.xunmeng.pinduoduo.meepo.core.base.b u() {
                return com.xunmeng.pinduoduo.meepo.core.base.h.c(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public View x(View view) {
                return com.xunmeng.pinduoduo.meepo.core.base.h.e(this, view);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void g(String str, Map<String, String> map) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void l(String str, String str2) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void e(HeaderRefreshConfig headerRefreshConfig) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void f(String str) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void h(int i) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void k(String str) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void o(ErrorViewContent errorViewContent) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void t(com.xunmeng.pinduoduo.meepo.core.base.b bVar) {
                com.xunmeng.pinduoduo.meepo.core.base.h.b(this, bVar);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void A() {
                com.xunmeng.pinduoduo.meepo.core.base.h.h(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void B() {
                com.xunmeng.pinduoduo.meepo.core.base.h.i(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public boolean a() {
                return false;
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void b() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void c() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void d() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public View i() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public View j() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void m() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void n() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void p() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void q() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public com.xunmeng.pinduoduo.meepo.core.base.m r() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void s() {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void v() {
                com.xunmeng.pinduoduo.meepo.core.base.h.a(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void w() {
                com.xunmeng.pinduoduo.meepo.core.base.h.d(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void y() {
                com.xunmeng.pinduoduo.meepo.core.base.h.f(this);
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.base.g
            public void z() {
                com.xunmeng.pinduoduo.meepo.core.base.h.g(this);
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.i v() {
        return new com.xunmeng.pinduoduo.meepo.core.base.i();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.j w() {
        return new com.xunmeng.pinduoduo.meepo.core.base.j();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.c.c z() {
        return new com.xunmeng.pinduoduo.meepo.core.c.c() { // from class: com.xunmeng.pinduoduo.chat.base.lego.al.3
            @Override // com.xunmeng.pinduoduo.meepo.core.c.c
            public <T extends com.xunmeng.pinduoduo.meepo.core.c.b> void c(Class<T> cls, T t) {
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.c.c
            public <T extends com.xunmeng.pinduoduo.meepo.core.c.b> T b(Class<T> cls) {
                return null;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean A() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.i(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String C() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.r(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String D() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.s(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.c E() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.a(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Bridge F() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.b(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public PageTimeStampRecord G() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.c(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.p H() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.d(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Object J() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.f(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.d L() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.h(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean N() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.k(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.a O() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.l(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String S() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.q(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String U() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.u(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View W(View view) {
        return com.xunmeng.pinduoduo.meepo.core.base.f.w(this, view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public ViewSwitcher Y() {
        return com.xunmeng.pinduoduo.meepo.core.base.f.y(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public int Z(int i, int i2) {
        return com.xunmeng.pinduoduo.meepo.core.base.f.z(this, i, i2);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void B(String str) {
        com.xunmeng.pinduoduo.meepo.core.base.f.p(this, str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void I(Object obj) {
        com.xunmeng.pinduoduo.meepo.core.base.f.e(this, obj);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void K(com.xunmeng.pinduoduo.meepo.core.base.d dVar) {
        com.xunmeng.pinduoduo.meepo.core.base.f.g(this, dVar);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void M(boolean z) {
        com.xunmeng.pinduoduo.meepo.core.base.f.j(this, z);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void V(View view) {
        com.xunmeng.pinduoduo.meepo.core.base.f.v(this, view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void aa(boolean z) {
        com.xunmeng.pinduoduo.meepo.core.base.f.A(this, z);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void b(Fragment fragment) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void c(View view) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void e(String str) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void f(String str) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void g(String str) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void j(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void P() {
        com.xunmeng.pinduoduo.meepo.core.base.f.m(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void Q() {
        com.xunmeng.pinduoduo.meepo.core.base.f.n(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void R() {
        com.xunmeng.pinduoduo.meepo.core.base.f.o(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void T() {
        com.xunmeng.pinduoduo.meepo.core.base.f.t(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void X() {
        com.xunmeng.pinduoduo.meepo.core.base.f.x(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public long d() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void h() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View i() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean k() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Fragment l() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Context m() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Activity n() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String o() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.i p() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void q() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String x() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.n y() {
        return null;
    }
}
