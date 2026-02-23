package com.xunmeng.pinduoduo.web.meepo.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.ViewSwitcher;
import com.aimi.android.hybrid.bridge.Bridge;
import com.aimi.android.hybrid.module.AMNotification;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.meepo.core.base.WebSceneTimingInfo;
import com.xunmeng.pinduoduo.meepo.core.base.o;
import com.xunmeng.pinduoduo.meepo.core.base.p;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageVisibleToUserChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.util.ao;
import com.xunmeng.pinduoduo.web.modules.WebScene;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.pinduoduo.web_util.AppWebRegistryUtil;
import com.xunmeng.pinduoduo.web_util.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i extends o implements j {
    public static com.android.efix.a ab;
    private String af;
    private Fragment an;
    private String at;
    private p au;
    private String av;
    private k ax;
    private String ae = com.xunmeng.pinduoduo.aop_defensor.h.h("Web.WebMeepoPage, H:%s", Integer.toHexString(System.identityHashCode(this)));
    private boolean ag = false;
    private WebSceneTimingInfo ah = new WebSceneTimingInfo();
    private com.xunmeng.pinduoduo.meepo.core.base.i ai = new com.xunmeng.pinduoduo.meepo.core.base.i();
    private com.xunmeng.pinduoduo.meepo.core.message.c aj = new com.xunmeng.pinduoduo.meepo.core.message.c();
    private PageTimeStampRecord ak = new PageTimeStampRecord();
    private com.xunmeng.pinduoduo.meepo.core.base.j al = new com.xunmeng.pinduoduo.meepo.core.base.j();
    private com.xunmeng.pinduoduo.meepo.core.base.g am = new com.xunmeng.pinduoduo.meepo.core.e.a();
    private com.aimi.android.hybrid.b.a ao = new com.aimi.android.hybrid.b.a();
    private List<a> ap = new ArrayList();
    private com.xunmeng.pinduoduo.meepo.core.message.a aq = new com.xunmeng.pinduoduo.meepo.core.message.a();
    private volatile boolean ar = false;
    private boolean as = false;
    private final boolean aw = com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_set_page_visible_when_on_start_5870", true);
    private boolean ay = AbTest.isTrue("ab_hw_web_snapshot_69400", com.xunmeng.pinduoduo.operation.a.a.f18618a);

    private void aA(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, ab, false, 18731).f1422a && str != null && (n() instanceof com.aimi.android.common.interfaces.c)) {
            HashMap hashMap = new HashMap(4);
            HashMap hashMap2 = new HashMap(4);
            ao.a(str, hashMap, hashMap2);
            com.aimi.android.common.interfaces.c cVar = (com.aimi.android.common.interfaces.c) n();
            cVar.setPassThroughContext(hashMap);
            cVar.setExPassThroughContext(hashMap2);
        }
    }

    private void aB(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ab, false, 18742).f1422a || this.ar) {
            return;
        }
        if (q.v(this)) {
            if (this.as) {
                this.ar = true;
                PLog.logI(this.ae, "\u0005\u00075Y0\u0005\u0007%s", "0", str);
                ((OnPageVisibleToUserChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPageVisibleToUserChangedEvent.class).c(this).e()).onPageVisibleToUserChanged(this.ar);
                return;
            }
            return;
        }
        this.ar = true;
        PLog.logI(this.ae, "\u0005\u00075Y0\u0005\u0007%s", "0", str);
        ((OnPageVisibleToUserChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPageVisibleToUserChangedEvent.class).c(this).e()).onPageVisibleToUserChanged(this.ar);
    }

    private void aC() {
        if (com.android.efix.d.c(new Object[0], this, ab, false, 18748).f1422a) {
            return;
        }
        if (this.ax == null) {
            this.ax = new k(this);
        }
        this.ax.b();
    }

    private void az(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, ab, false, 18707).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.am.u();
        b bVar = new b(view, this);
        this.am = bVar;
        bVar.t(u);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean A() {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18735);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.ap));
        boolean z2 = false;
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null && aVar.a()) {
                z = true;
            } else {
                z = false;
            }
            z2 |= z;
        }
        return z2;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public String C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18743);
        if (c.f1422a) {
            return (String) c.b;
        }
        return PreRenderUtil.v(this);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public Bridge F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18729);
        if (c.f1422a) {
            return (Bridge) c.b;
        }
        return this.ao.h();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void M(boolean z) {
        String str;
        Fragment fragment;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ab, false, 18738).f1422a) {
            return;
        }
        if (this.as != z) {
            if (q.v(this)) {
                if (this.ar && !z) {
                    this.ar = z;
                    PLog.logI(this.ae, "\u0005\u00075Xo", "0");
                    ((OnPageVisibleToUserChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPageVisibleToUserChangedEvent.class).c(this).e()).onPageVisibleToUserChanged(this.ar);
                } else if (!this.ar && (fragment = this.an) != null && fragment.isResumed() && z) {
                    this.ar = z;
                    PLog.logI(this.ae, "\u0005\u00075Xp", "0");
                    ((OnPageVisibleToUserChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPageVisibleToUserChangedEvent.class).c(this).e()).onPageVisibleToUserChanged(this.ar);
                }
            }
            this.as = z;
        }
        if (q.p(this) == z) {
            return;
        }
        com.xunmeng.pinduoduo.web_util.e.a(this, z);
        this.al.a("PAGE_VISIBILE", Boolean.valueOf(z));
        if (q.o(this)) {
            Object g = this.ao.i().g("WebScene");
            if (g instanceof WebScene) {
                ((WebScene) g).notifyWebVisibilityChange();
            }
            AMNotification aMNotification = AMNotification.get();
            com.aimi.android.hybrid.b.i p = p();
            if (z) {
                str = "onPageShow";
            } else {
                str = "onPageHide";
            }
            aMNotification.sendNotification(p, str, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void P() {
        if (com.android.efix.d.c(new Object[0], this, ab, false, 18739).f1422a || !this.ar) {
            return;
        }
        this.ar = false;
        PLog.logI(this.ae, "\u0005\u00075XE", "0");
        ((OnPageVisibleToUserChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPageVisibleToUserChangedEvent.class).c(this).e()).onPageVisibleToUserChanged(this.ar);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, ab, false, 18740).f1422a || !this.aw) {
            return;
        }
        aB("onStart");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void R() {
        if (com.android.efix.d.c(new Object[0], this, ab, false, 18741).f1422a || this.aw) {
            return;
        }
        aB("onResume");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void T() {
        com.android.meco.base.d.a mecoExtension;
        if (!com.android.efix.d.c(new Object[0], this, ab, false, 18744).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_get_meco_extension_5850", true) && FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO) {
            View i = i();
            if (i instanceof FastJsWebView) {
                FastJsWebView fastJsWebView = (FastJsWebView) i;
                if (!fastJsWebView.M_() && (mecoExtension = fastJsWebView.getMecoExtension()) != null) {
                    String htmlLoadState = mecoExtension.getHtmlLoadState();
                    this.at = htmlLoadState;
                    PLog.logI(this.ae, "\u0005\u00075Yd\u0005\u0007%s", "0", htmlLoadState);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void V(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, ab, false, 18703).f1422a) {
            return;
        }
        this.am.y();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public View W(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, ab, false, 18705);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (!w().o()) {
            return view;
        }
        az(view);
        return this.am.x(view);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void X() {
        k kVar;
        if (!com.android.efix.d.c(new Object[0], this, ab, false, 18749).f1422a && this.ay && (kVar = this.ax) != null) {
            kVar.d();
            this.ax = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public ViewSwitcher Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18745);
        if (c.f1422a) {
            return (ViewSwitcher) c.b;
        }
        return this.am.C();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public int Z(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, ab, false, 18746);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!this.ay || this.ax == null) {
            return -1;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            Logger.logW(this.ae, "\u0005\u00075YC", "0");
            return -1;
        }
        return this.ax.c(i, i2);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void aa(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ab, false, 18747).f1422a && this.ay) {
            if (this.ax == null) {
                this.ax = new k(this);
            }
            this.ax.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.j
    public void ac(a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, ab, false, 18736).f1422a) {
            return;
        }
        this.ap.add(aVar);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void c(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, ab, false, 18699).f1422a) {
            return;
        }
        if (!w().o()) {
            az(view);
        }
        if (this.ay) {
            aC();
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void e(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ab, false, 18713).f1422a) {
            return;
        }
        PLog.logI(this.ae, "\u0005\u00075WA\u0005\u0007%s", "0", str);
        this.af = str;
        if ((n() instanceof BaseActivity) && (n() instanceof com.xunmeng.pinduoduo.web.i)) {
            BaseActivity baseActivity = (BaseActivity) n();
            if (baseActivity.currentFragment() == this.an) {
                baseActivity.updatePageStack(4, this.af);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void f(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ab, false, 18709).f1422a) {
            return;
        }
        u().f(str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void g(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ab, false, 18716).f1422a) {
            return;
        }
        e(str);
        boolean z = !q.v(this);
        PLog.logI(this.ae, "\u0005\u00075WB\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (z) {
            aA(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, ab, false, 18719).f1422a) {
            return;
        }
        String str = this.ae;
        PLog.logI(str, "replaceToRemote currentWeburl " + o(), "0");
        if (!com.xunmeng.pinduoduo.web.j.c.g(o())) {
            String f = com.xunmeng.pinduoduo.web.j.c.f(o());
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_amcomponent_remote_https_5230", true)) {
                f = com.xunmeng.pinduoduo.web.j.c.b(f);
            }
            g(f);
            u().f(f);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public View i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18711);
        if (c.f1422a) {
            return (View) c.b;
        }
        return u().j();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Context m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18721);
        if (c.f1422a) {
            return (Context) c.b;
        }
        return this.an.getContext();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Activity n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18723);
        if (c.f1422a) {
            return (Activity) c.b;
        }
        return this.an.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.i p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18727);
        if (c.f1422a) {
            return (com.aimi.android.hybrid.b.i) c.b;
        }
        return this.ao.h();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void q() {
        if (!com.android.efix.d.c(new Object[0], this, ab, false, 18725).f1422a && n() != null) {
            n().finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.n y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ab, false, 18734);
        if (c.f1422a) {
            return (com.aimi.android.hybrid.b.n) c.b;
        }
        View j = u().j();
        if (j instanceof com.aimi.android.hybrid.b.n) {
            return (com.aimi.android.hybrid.b.n) j;
        }
        PLog.logE(this.ae, "\u0005\u00075WT", "0");
        return null;
    }

    public i(p pVar) {
        this.au = pVar;
    }

    static {
        AppWebRegistryUtil.subscriberRegister();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public String D() {
        return "web";
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.c E() {
        return this.aj;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public PageTimeStampRecord G() {
        return this.ak;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public p H() {
        return this.au;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean N() {
        return this.ar;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.message.a O() {
        return this.aq;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public String S() {
        return this.av;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public String U() {
        return this.at;
    }

    public boolean ad() {
        return this.ar;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public boolean k() {
        return this.ag;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public Fragment l() {
        return this.an;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String o() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public WebSceneTimingInfo s() {
        return this.ah;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.aimi.android.hybrid.b.a t() {
        return this.ao;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.g u() {
        return this.am;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.i v() {
        return this.ai;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public com.xunmeng.pinduoduo.meepo.core.base.j w() {
        return this.al;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public String x() {
        return "web";
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.o, com.xunmeng.pinduoduo.meepo.core.base.Page
    public void B(String str) {
        this.av = str;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void b(Fragment fragment) {
        this.an = fragment;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.Page
    public void j(boolean z) {
        this.ag = z;
    }
}
