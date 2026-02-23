package com.xunmeng.pinduoduo.app_lego.v8;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ViewSwitcher;
import com.aimi.android.hybrid.b.n;
import com.aimi.android.hybrid.bridge.Bridge;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.WebSceneTimingInfo;
import com.xunmeng.pinduoduo.meepo.core.base.p;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements Page {
    private Fragment ac;
    private String ad;
    private com.xunmeng.pinduoduo.lego.v8.core.c ae;
    private com.xunmeng.pinduoduo.meepo.core.base.j ab = new com.xunmeng.pinduoduo.meepo.core.base.j();
    private com.xunmeng.pinduoduo.meepo.core.base.g af = new com.xunmeng.pinduoduo.meepo.core.e.a();
    private List<com.xunmeng.pinduoduo.web.meepo.ui.a> ag = new ArrayList();
    private com.xunmeng.pinduoduo.meepo.core.base.l ah = new com.xunmeng.pinduoduo.meepo.core.a.a(this);
    private String ai = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean A() {
        boolean z;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.ag));
        boolean z2 = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.web.meepo.ui.a aVar = (com.xunmeng.pinduoduo.web.meepo.ui.a) V.next();
            if (aVar != null && aVar.a()) {
                z = true;
            } else {
                z = false;
            }
            z2 |= z;
        }
        return z2;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void c(View view) {
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.af.u();
        i iVar = new i(view, this);
        this.af = iVar;
        iVar.t(u);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Context m() {
        return this.ac.getContext();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Activity n() {
        FragmentActivity activity = this.ac.getActivity();
        if (activity != null) {
            return activity;
        }
        Context context = this.ac.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return activity;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.a t() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.ae;
        if (cVar != null) {
            return (com.aimi.android.hybrid.b.a) cVar.bn();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.i v() {
        return new com.xunmeng.pinduoduo.meepo.core.base.i();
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
    public void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ad = str;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void B(String str) {
        this.ai = str;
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

    public void a(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.ae = cVar;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void aa(boolean z) {
        com.xunmeng.pinduoduo.meepo.core.base.f.A(this, z);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void b(Fragment fragment) {
        this.ac = fragment;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void e(String str) {
        this.ad = str;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void f(String str) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void j(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String C() {
        return this.ai;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String D() {
        return "Lego";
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
        return this.ac;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String o() {
        return this.ad;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.i p() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void q() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.l r() {
        return this.ah;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public WebSceneTimingInfo s() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.g u() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.j w() {
        return this.ab;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String x() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public n y() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.c.c z() {
        return null;
    }
}
