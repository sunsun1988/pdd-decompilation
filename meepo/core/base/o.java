package com.xunmeng.pinduoduo.meepo.core.base;

import android.os.Process;
import android.view.View;
import android.widget.ViewSwitcher;
import com.aimi.android.hybrid.bridge.Bridge;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class o implements Page {

    /* renamed from: a  reason: collision with root package name */
    public static int f18127a = 1;
    private final long ab;
    private Object ac;
    private d ad;
    private final l ae = new com.xunmeng.pinduoduo.meepo.core.a.a(this);
    private final com.xunmeng.pinduoduo.meepo.core.c.c af = new com.xunmeng.pinduoduo.meepo.core.c.d();

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void I(Object obj) {
        Logger.logI("Uno.AbstractPage", "setTag %s", "0", obj);
        this.ac = obj;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void K(d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ZI\u0005\u0007%s", "0", dVar);
        this.ad = dVar;
    }

    public o() {
        f18127a++;
        this.ab = (Process.myPid() * 1000) + f18127a;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean A() {
        return f.i(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String C() {
        return f.r(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String D() {
        return f.s(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.c E() {
        return f.a(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Bridge F() {
        return f.b(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public PageTimeStampRecord G() {
        return f.c(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public p H() {
        return f.d(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean N() {
        return f.k(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.a O() {
        return f.l(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String S() {
        return f.q(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String U() {
        return f.u(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public ViewSwitcher Y() {
        return f.y(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public int Z(int i, int i2) {
        return f.z(this, i, i2);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Object J() {
        return this.ac;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public d L() {
        return this.ad;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void P() {
        f.m(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void Q() {
        f.n(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void R() {
        f.o(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void T() {
        f.t(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void X() {
        f.x(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public long d() {
        return this.ab;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public l r() {
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.c.c z() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void B(String str) {
        f.p(this, str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void M(boolean z) {
        f.j(this, z);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void V(View view) {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View W(View view) {
        return view;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void aa(boolean z) {
        f.A(this, z);
    }
}
