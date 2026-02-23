package com.xunmeng.pinduoduo.msg_floating.ui;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.ViewSwitcher;
import com.aimi.android.hybrid.b.n;
import com.aimi.android.hybrid.bridge.Bridge;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.WebSceneTimingInfo;
import com.xunmeng.pinduoduo.meepo.core.base.l;
import com.xunmeng.pinduoduo.meepo.core.base.p;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j implements Page {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.meepo.core.base.j f18212a = new com.xunmeng.pinduoduo.meepo.core.base.j();
    private com.xunmeng.pinduoduo.meepo.core.base.g ab = new com.xunmeng.pinduoduo.meepo.core.e.a();
    private l ac = new com.xunmeng.pinduoduo.meepo.core.a.a(this);
    private com.xunmeng.pinduoduo.meepo.core.base.i ad = new com.xunmeng.pinduoduo.meepo.core.base.i();
    private Fragment ae;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void b(Fragment fragment) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745J\u0005\u0007%s", "0", fragment);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void c(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745K\u0005\u0007%s", "0", view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void e(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745M\u0005\u0007%s", "0", str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void f(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745N\u0005\u0007%s", "0", str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void g(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745O\u0005\u0007%s", "0", str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void j(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007462\u0005\u0007%s", "0", Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public long d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745L", "0");
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745P", "0");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745Q", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746s", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Fragment l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746t", "0");
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Context m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746u", "0");
        Fragment fragment = this.ae;
        if (fragment != null && fragment.getContext() != null) {
            return this.ae.getContext();
        }
        return NewBaseApplication.getContext();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Activity n() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746H", "0");
        Fragment fragment = this.ae;
        if (fragment != null && fragment.getActivity() != null) {
            return this.ae.getActivity();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String o() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007473", "0");
        return "pdd_msg_pop_transfer_general";
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.i p() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007474", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void q() {
        Logger.logI("LFS.MsgPopLegoPage", "exit", "0");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public l r() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007476", "0");
        return this.ac;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public WebSceneTimingInfo s() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007477", "0");
        return new WebSceneTimingInfo();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.a t() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007478", "0");
        return new com.aimi.android.hybrid.b.a();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.g u() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007479", "0");
        return this.ab;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.i v() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747a", "0");
        return this.ad;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.j w() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747b", "0");
        return this.f18212a;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String x() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747c", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public n y() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747d", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.c.c z() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747e", "0");
        return new com.xunmeng.pinduoduo.meepo.core.c.c() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.j.1
            @Override // com.xunmeng.pinduoduo.meepo.core.c.c
            public <T extends com.xunmeng.pinduoduo.meepo.core.c.b> T b(Class<T> cls) {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.meepo.core.c.c
            public <T extends com.xunmeng.pinduoduo.meepo.core.c.b> void c(Class<T> cls, T t) {
            }
        };
    }

    public j(Fragment fragment) {
        this.ae = fragment;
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
    public p H() {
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
}
