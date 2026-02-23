package com.xunmeng.pinduoduo.third_party_web;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;
import com.aimi.android.hybrid.bridge.Bridge;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.base.WebSceneTimingInfo;
import com.xunmeng.pinduoduo.meepo.core.base.o;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends o {
    private Fragment ac;
    private String ae;
    private final String ab = "Web.ThirdPartyWebPage";
    private com.xunmeng.pinduoduo.meepo.core.base.g ad = new com.xunmeng.pinduoduo.meepo.core.e.a();
    private boolean af = true;
    private WebSceneTimingInfo ag = new WebSceneTimingInfo();
    private com.xunmeng.pinduoduo.meepo.core.base.i ah = new com.xunmeng.pinduoduo.meepo.core.base.i();
    private com.xunmeng.pinduoduo.meepo.core.base.j ai = new com.xunmeng.pinduoduo.meepo.core.base.j();
    private com.aimi.android.hybrid.b.a aj = new com.aimi.android.hybrid.b.a();

    private void ak() {
        throw new RuntimeException("暂不支持");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public Bridge F() {
        return this.aj.h();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void c(View view) {
        this.ad = new j(view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void f(String str) {
        this.ad.f(str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View i() {
        return this.ad.j();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Context m() {
        Fragment fragment = this.ac;
        if (fragment != null) {
            return fragment.getContext();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Activity n() {
        Fragment fragment = this.ac;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.i p() {
        return this.aj.h();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void q() {
        if (n() != null) {
            n().finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.n y() {
        View j = u().j();
        if (j instanceof com.aimi.android.hybrid.b.n) {
            return (com.aimi.android.hybrid.b.n) j;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000757q", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void b(Fragment fragment) {
        this.ac = fragment;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void e(String str) {
        this.ae = str;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void g(String str) {
        e(str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void j(boolean z) {
        this.af = z;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public String D() {
        return "third_party_web";
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void h() {
        ak();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean k() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Fragment l() {
        return this.ac;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String o() {
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public WebSceneTimingInfo s() {
        return this.ag;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.a t() {
        return this.aj;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.g u() {
        return this.ad;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.i v() {
        return this.ah;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.j w() {
        return this.ai;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String x() {
        return "web";
    }
}
