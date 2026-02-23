package com.xunmeng.pinduoduo.web;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.cmt.CmtProperty;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.util.NavigatorHelper;
import com.aimi.android.hybrid.module.AMNotification;
import com.android.uno_api.c;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityResultEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnBeforeDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateViewEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnFirstCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnFirstDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnHiddenChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnMultiWindowModeChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPauseEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnStopEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnUserVisibleHintEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.web.meepo.event.OnBackPressEvent;
import com.xunmeng.pinduoduo.web.meepo.event.OnReceivedBackPayloadEvent;
import com.xunmeng.pinduoduo.web.meepo.extension.PageShowLoadingSubscriber;
import com.xunmeng.pinduoduo.web.meepo.ui.ptr.UPtrFrameLayout;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.pinduoduo.web.widget.TouchEventInterceptView;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import java.util.HashSet;
import meco.util.SoftInputHelper;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@CmtProperty(pageSn = 10066, periodNum = 3)
@ManualPV
/* loaded from: classes.dex */
public class WebFragment extends BaseFragment implements com.aimi.android.common.interfaces.g, com.xunmeng.pinduoduo.base.a.a, com.xunmeng.pinduoduo.home.api.a, com.xunmeng.pinduoduo.interfaces.l, com.xunmeng.pinduoduo.web.meepo.ui.ptr.a {
    private static int I = 0;
    public static com.android.efix.a d = null;
    public static boolean e = true;
    public static boolean f = true;
    public static boolean i;
    private final com.aimi.android.hybrid.b.a A;
    private final com.xunmeng.pinduoduo.web.prerender.s B;
    private com.xunmeng.pinduoduo.web.n.a C;
    private com.xunmeng.pinduoduo.interfaces.m G;
    private com.xunmeng.pinduoduo.web_util.r H;
    private volatile boolean M;
    private TouchEventInterceptView.b N;
    protected CustomWebView g;
    protected UPtrFrameLayout h;
    private View u;
    private long v;
    private boolean w;
    private final com.xunmeng.pinduoduo.meepo.core.base.p y;
    private final Page z;
    private final String t = com.xunmeng.pinduoduo.aop_defensor.h.h("Pdd.WebFragment, H:%s", Integer.toHexString(System.identityHashCode(this)));
    private final com.xunmeng.pinduoduo.web.meepo.ui.ptr.d x = new com.xunmeng.pinduoduo.web.meepo.ui.ptr.d();

    private void O(LayoutInflater layoutInflater, ViewGroup viewGroup, int i2) {
        if (com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, new Integer(i2)}, this, d, false, 18552).f1422a) {
            return;
        }
        if (i2 != 1 && i2 != -10) {
            if (this.z.w().o()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    this.rootView = com.xunmeng.pinduoduo.aop_defensor.l.N(activity, R.layout.pdd_res_0x7f0c00ab, null);
                    return;
                }
                return;
            }
            this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c00ac, viewGroup, false);
            return;
        }
        this.z.w().a("IMMERSIVE_MODE", false);
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c00aa, viewGroup, false);
    }

    private String P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18563);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.referPageContext != null) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.referPageContext, "refer_page_sn");
            PLog.logI(this.t, "\u0005\u00075RA\u0005\u0007%s", "0", str);
            return str;
        }
        return null;
    }

    private void U() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18576).f1422a) {
            return;
        }
        CustomWebView customWebView = (CustomWebView) this.rootView.findViewById(R.id.pdd_res_0x7f090582);
        this.g = customWebView;
        j(customWebView);
        Z(this.rootView);
        V();
        this.g.W(new com.xunmeng.pinduoduo.widget.nested.a.c(this) { // from class: com.xunmeng.pinduoduo.web.o

            /* renamed from: a  reason: collision with root package name */
            private final WebFragment f26074a;

            @Override // com.xunmeng.pinduoduo.widget.nested.a.c
            public void onScrollChanged(int i2, int i3, int i4, int i5) {
                this.f26074a.s(i2, i3, i4, i5);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26074a = this;
            }
        });
    }

    private void V() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18578).f1422a) {
            return;
        }
        if (PreRenderUtil.B(this.z)) {
            PLog.logD(this.t, "\u0005\u00075Th", "0");
            return;
        }
        if (this.z.w().j()) {
            this.z.u().d();
        }
        if (this.v > 0) {
            this.rootView.setBackgroundColor((int) this.v);
        }
        int l = this.z.w().l("PAGE_STYLE", 0);
        if (l == 3) {
            this.z.u().q();
        }
        if (this.C != null) {
            W();
            X(l);
        }
        this.z.u().w();
    }

    private void W() {
        if (!com.android.efix.d.c(new Object[0], this, d, false, 18580).f1422a && this.C.b()) {
            this.z.u().r().g(0);
            this.z.u().s();
        }
    }

    private void X(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, d, false, 18582).f1422a) {
            return;
        }
        if (i2 == 3) {
            PLog.logI(this.t, "\u0005\u00075Tw", "0");
            return;
        }
        com.xunmeng.pinduoduo.meepo.core.base.m r = this.z.u().r();
        if (this.z.w().d()) {
            r.t();
        }
        if (this.C.e() != null) {
            r.f(com.xunmeng.pinduoduo.aop_defensor.p.g(this.C.e()));
        }
        r.i(com.xunmeng.pinduoduo.aop_defensor.p.b(this.C.d()));
        if (this.C.b()) {
            r.h();
            r.d(com.xunmeng.pinduoduo.x.a.a(com.xunmeng.pinduoduo.aop_defensor.p.b(this.C.c()), 0.0f));
            r.j(com.xunmeng.pinduoduo.x.a.a(com.xunmeng.pinduoduo.aop_defensor.p.b(this.C.d()), 0.0f));
            return;
        }
        r.g(this.C.f());
        r.j(com.xunmeng.pinduoduo.aop_defensor.p.b(this.C.d()));
        r.d(com.xunmeng.pinduoduo.aop_defensor.p.b(this.C.c()));
    }

    private void Y() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18585).f1422a) {
            return;
        }
        if (this.z.w().o()) {
            if (this.v > 0) {
                this.rootView.setBackgroundColor((int) this.v);
            }
        } else {
            this.rootView.setBackgroundColor(0);
        }
        this.z.u().r().k();
        CustomWebView customWebView = (CustomWebView) this.rootView.findViewById(R.id.pdd_res_0x7f090582);
        this.g = customWebView;
        j(customWebView);
    }

    private void Z(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, d, false, 18587).f1422a) {
            return;
        }
        UPtrFrameLayout uPtrFrameLayout = (UPtrFrameLayout) view.findViewById(R.id.pdd_res_0x7f091efb);
        this.h = uPtrFrameLayout;
        uPtrFrameLayout.l(true);
        this.x.a(getActivity(), this.h, this);
    }

    private void ac() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18607).f1422a) {
            return;
        }
        if ((com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_root_view_delete_all_child", "false")) || com.xunmeng.pinduoduo.operation.a.a.f18618a) && (this.rootView instanceof ViewGroup)) {
            Logger.logI(this.t, "\u0005\u00075UV", "0");
            ((ViewGroup) this.rootView).removeAllViews();
        }
    }

    private boolean ad() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18634);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int l = this.z.w().l("PAGE_STYLE", 0);
        return (l == 1 || l == -10) && (getActivity() instanceof i);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public int D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18632);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.g.getWebScrollY();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void E() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18633).f1422a) {
            return;
        }
        this.g.scrollTo(0, 0);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void J() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18629).f1422a) {
            return;
        }
        this.z.u().f(this.z.o());
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18630);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int l = this.z.w().l("PAGE_STYLE", 0);
        if (l == 1 || l == -10 || l == 4 || this.z.w().o()) {
            return false;
        }
        return !this.g.canScrollVertically(-1);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18631);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.z.k();
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18641);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.home.api.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public int S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18643);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.home.api.b.b(this);
    }

    @Override // com.aimi.android.common.interfaces.g
    public void a() {
        if (!com.android.efix.d.c(new Object[0], this, d, false, 18621).f1422a && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18644);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.home.api.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18645);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.home.api.b.d(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18646);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.home.api.b.e(this);
    }

    @Override // com.aimi.android.common.interfaces.g
    public void b() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18623).f1422a) {
            return;
        }
        this.z.u().A();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean defaultSupportSlideBack() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18628);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.z.w().k("SUPPORT_SWIPE_BACK", true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean hasPageContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18561);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.embedded.f.e(this)) {
            return true;
        }
        return super.hasPageContext();
    }

    public void j(CustomWebView customWebView) {
        if (com.android.efix.d.c(new Object[]{customWebView}, this, d, false, 18589).f1422a) {
            return;
        }
        k(customWebView, false);
    }

    public void k(CustomWebView customWebView, boolean z) {
        if (com.android.efix.d.c(new Object[]{customWebView, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 18591).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.a.a.a(this.z);
        int l = this.z.w().l("PAGE_STYLE", 0);
        if (!z) {
            if (l != 1 && l != -10 && l != 4) {
                if (!this.z.w().o()) {
                    this.rootView.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#F4F4F4"));
                }
            } else {
                this.rootView.setBackgroundColor(0);
            }
        }
        new com.xunmeng.pinduoduo.web.j.x().a(customWebView, this.z);
        if (customWebView.getWebViewType() == 8 && !com.aimi.android.common.util.j.l(getContext())) {
            this.z.u().n();
        }
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.b
    public boolean l(UPtrFrameLayout uPtrFrameLayout, View view, View view2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{uPtrFrameLayout, view, view2}, this, d, false, 18593);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int l = this.z.w().l("PAGE_STYLE", 0);
        if (l == 1 || l == -10 || l == 4 || this.z.w().o()) {
            return false;
        }
        return com.xunmeng.pinduoduo.web.meepo.ui.ptr.c.b(uPtrFrameLayout, view, view2);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.a
    public boolean m(UPtrFrameLayout uPtrFrameLayout, View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{uPtrFrameLayout, view}, this, d, false, 18596);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return true ^ view.canScrollVertically(-1);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.a
    public boolean n(UPtrFrameLayout uPtrFrameLayout, View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{uPtrFrameLayout, view}, this, d, false, 18597);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return true ^ view.canScrollVertically(1);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.ui.ptr.b
    public void o() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18598).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onRefreshBegin_start");
        com.xunmeng.pinduoduo.embedded.f.g(this, "pull_refresh");
        this.z.E().b = false;
        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().i(this.z, true);
        ((OnPagePullToRefreshEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPagePullToRefreshEvent.class).c(this.z).e()).onPagePullToRefresh();
        this.z.E().c = true;
        Page page = this.z;
        page.f(page.o());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, d, false, 18558).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        this.z.V(this.rootView);
        if (this.B.d()) {
            PLog.logD(this.t, "\u0005\u00075QQ", "0");
        } else {
            registerEvent("onElasticWebMounted");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        String str;
        if (!com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), intent}, this, d, false, 18614).f1422a && i2 > 1000) {
            for (Object obj : new HashSet(this.A.i().h())) {
                if (obj instanceof com.xunmeng.pinduoduo.web.o.a) {
                    ((com.xunmeng.pinduoduo.web.o.a) obj).onResult(i2, i3, intent);
                }
            }
            ((OnActivityResultEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnActivityResultEvent.class).c(this.z).e()).onActivityResult(i2, i3, intent);
            if (intent != null && intent.hasExtra("pay_load")) {
                str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "pay_load");
            } else {
                str = com.pushsdk.a.d;
            }
            ((OnReceivedBackPayloadEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnReceivedBackPayloadEvent.class).c(this.z).e()).onReceivedPayload(str);
            AMNotification.get().sendNotification(this.z.p(), "onSceneReturn", str);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, d, false, 18541).f1422a) {
            return;
        }
        super.onAttach(context);
        this.z.b(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18609);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onBackPressed_start");
        if (this.z.A()) {
            PLog.logI(this.t, "\u0005\u00075Vh", "0");
            return true;
        } else if (((OnBackPressEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnBackPressEvent.class).c(this.z).e()).onBackPressed()) {
            PLog.logI(this.t, "\u0005\u00075VF", "0");
            return true;
        } else {
            for (Object obj : new HashSet(this.A.i().h())) {
                if ((obj instanceof com.xunmeng.pinduoduo.web.modules.listener.a) && ((com.xunmeng.pinduoduo.web.modules.listener.a) obj).onBackPressed()) {
                    String str = this.t;
                    PLog.logI(str, "back press consumed by hybrid module:" + obj.getClass().getSimpleName(), "0");
                    return true;
                }
            }
            if (this.z.w().o()) {
                b();
                return true;
            } else if (this.z.w().l("PAGE_STYLE", 0) == 1) {
                PLog.logI(this.t, "\u0005\u00075VT", "0");
                NavigatorHelper.a().d();
                return true;
            } else {
                PLog.logI(this.t, "\u0005\u00075VU", "0");
                return false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, d, false, 18545).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_START.key);
        this.z.G().w(this.z);
        this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_START);
        try {
            super.onCreate(bundle);
            I++;
            com.xunmeng.pinduoduo.meepo.core.base.i v = this.z.v();
            com.xunmeng.pinduoduo.meepo.core.message.c E = this.z.E();
            v.r = I;
            if (bundle != null && bundle.getBoolean("is_container_resume", false)) {
                v.s = true;
                E.b = true;
                Logger.logI(this.t, "\u0005\u00075Pe", "0");
                v.t = System.currentTimeMillis();
            } else {
                v.s = false;
                E.b = false;
            }
            if (this.B.a(bundle)) {
                Q(getArguments());
                PLog.logI(this.t, "\u0005\u00075Pf", "0");
                return;
            }
            PLog.logI(this.t, "\u0005\u00075Pg\u0005\u0007%s", "0", TimeStamp.getRealLocalTime());
            registerEvent("LOGIN_TOKEN_CHANGED_4150");
            Q(getArguments());
            PLog.logI(this.t, "WebFragment Url:" + this.z.o() + "||Style:" + this.z.w().l("PAGE_STYLE", 0), "0");
            if (e) {
                e = false;
                ((OnFirstCreateEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnFirstCreateEvent.class).c(this.z).e()).onFirstCreate(bundle);
                this.z.O().b(2);
            }
            ((OnCreateEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnCreateEvent.class).c(this.z).e()).onCreate(bundle);
        } finally {
            com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_END.key);
            this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_END);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18604).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onDestroy_start");
        super.onDestroy();
        if (this.B.i(this.z.o(), P())) {
            PLog.logI(this.t, "\u0005\u00075Ul", "0");
            return;
        }
        ((OnBeforeDestroyEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnBeforeDestroyEvent.class).c(this.z).e()).onBeforeDestroy();
        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().i(this.z, true);
        SoftInputHelper.get().antiRegisterActivity(this.z.d(), this.z.n());
        CustomWebView customWebView = this.g;
        if (customWebView != null) {
            boolean O = customWebView.O();
            if (i && !O) {
                PLog.logI(this.t, "\u0005\u00075Uw\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(O), Boolean.valueOf(i));
            } else {
                PLog.logI(this.t, "\u0005\u00075Uv", "0");
                this.g.N();
            }
        } else {
            PLog.logI(this.t, "\u0005\u00075Ux", "0");
        }
        ac();
        AMNotification.get().remove(this.z.p());
        if (f) {
            f = false;
            ((OnFirstDestroyEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnFirstDestroyEvent.class).c(this.z).e()).onFirstDestroy();
        }
        ((OnDestroyEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnDestroyEvent.class).c(this.z).e()).onDestroy();
        this.z.X();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 18542).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onHiddenChanged_start");
        super.onHiddenChanged(z);
        this.z.M(!z ? 1 : 0);
        PLog.logI(this.t, "\u0005\u00075Ou\u0005\u0007%s", "0", Boolean.valueOf(z));
        ((OnHiddenChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnHiddenChangedEvent.class).c(this.z).e()).onHiddenChanged(z);
    }

    @Override // android.support.v4.app.Fragment
    public void onMultiWindowModeChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 18544).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onMultiWindowModeChanged_start");
        super.onMultiWindowModeChanged(z);
        PLog.logI(this.t, "\u0005\u00075OW\u0005\u0007%b", "0", Boolean.valueOf(z));
        ((OnMultiWindowModeChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnMultiWindowModeChangedEvent.class).c(this.z).e()).onMultiWindowModeChanged(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18600).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onPause_start");
        super.onPause();
        if (this.B.f()) {
            PLog.logI(this.t, "\u0005\u00075TO", "0");
        } else if (getActivity().isFinishing()) {
            Logger.logI(this.t, "\u0005\u00075TP", "0");
            ((OnActivityFinishEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnActivityFinishEvent.class).c(this.z).e()).onActivityFinish();
        } else {
            ((OnPauseEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPauseEvent.class).c(this.z).e()).onPause();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (!com.android.efix.d.c(new Object[]{message0}, this, d, false, 18539).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("onElasticWebMounted", message0.name)) {
            this.z.j(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18560).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onResume_start");
        super.onResume();
        if (this.B.e()) {
            PLog.logD(this.t, "\u0005\u00075QR", "0");
            return;
        }
        this.z.R();
        if (this.w) {
            this.w = false;
            AMNotification.get().sendNotification(this.z.p(), "onApplicationResume", com.pushsdk.a.d);
        }
        AMNotification.get().sendNotification(this.z.p(), "onSceneResume", com.pushsdk.a.d);
        if (!PageShowLoadingSubscriber.enableShowLoading) {
            this.z.u().m();
        }
        PreRenderUtil.k(this.z);
        ((OnResumeEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnResumeEvent.class).c(this.z).e()).onResume();
        String str = this.t;
        PLog.logI(str, "onResume url " + this.z.o(), "0");
        if (this.M) {
            PLog.logI(this.t, "\u0005\u00075Rf", "0");
            PreRenderUtil.i(this.z.o(), P());
        }
        this.M = false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, d, false, 18619).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onSaveInstanceState_start");
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putBoolean("is_container_resume", true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18612).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONSTART.key);
        this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONSTART);
        super.onStart();
        PLog.logI(this.t, "\u0005\u00071nf", "0");
        if (this.B.h()) {
            PLog.logI(this.t, "\u0005\u00075Wg", "0");
            return;
        }
        com.xunmeng.pinduoduo.web_util.r rVar = this.H;
        if (rVar != null) {
            rVar.b(this.z);
        }
        ((OnStartEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnStartEvent.class).c(this.z).e()).onStart();
        this.z.Q();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        com.xunmeng.pinduoduo.web_util.r rVar;
        if (com.android.efix.d.c(new Object[0], this, d, false, 18601).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, "WebFragment_onStop_start");
        super.onStop();
        if (this.B.g()) {
            PLog.logI(this.t, "\u0005\u00075U3", "0");
            return;
        }
        String str = this.t;
        PLog.logI(str, "onStop url " + this.z.o(), "0");
        AMNotification.get().sendNotification(this.z.p(), "onSceneLeave", com.pushsdk.a.d);
        if (!com.xunmeng.pinduoduo.fastjs.utils.a.a()) {
            this.w = true;
        }
        ((OnStopEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnStopEvent.class).c(this.z).e()).onStop();
        if (!isHidden() && (rVar = this.H) != null && rVar.n(this.z)) {
            handleOnStop();
        }
        this.z.P();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, d, false, 18555).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_START.key);
        this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_START);
        try {
            super.onViewCreated(view, bundle);
            SoftInputHelper.get().registerActivity(this.z.d(), this.z.n(), this.z.o());
            if (this.rootView instanceof TouchEventInterceptView) {
                ((TouchEventInterceptView) this.rootView).setTouchEventDispatcher(this.N);
            }
            this.u = this.rootView.findViewById(R.id.pdd_res_0x7f090797);
            if (this.B.c()) {
                V();
                PLog.logI(this.t, "\u0005\u00075Qv", "0");
                return;
            }
            this.z.c(this.rootView);
            if (!ad() && !this.z.w().o()) {
                U();
                ((OnViewCreatedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnViewCreatedEvent.class).c(this.z).e()).onViewCreated(this.rootView, bundle);
                com.xunmeng.pinduoduo.q.b.a().l("web_fragment_load_url");
                com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START.key);
                this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START);
                if (!com.xunmeng.pinduoduo.web.prerender.a.a(this) && com.xunmeng.pinduoduo.web.prerender.a.f(this)) {
                    PLog.logI(this.t, "\u0005\u00075Qw", "0");
                    this.z.u().g(this.z.o(), PreRenderUtil.t());
                } else {
                    com.xunmeng.pinduoduo.web.parallelrequesthtml.a.d.b(this.z);
                    this.z.u().f(this.z.o());
                }
            }
            Y();
            ((OnViewCreatedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnViewCreatedEvent.class).c(this.z).e()).onViewCreated(this.rootView, bundle);
            com.xunmeng.pinduoduo.q.b.a().l("web_fragment_load_url");
            com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START.key);
            this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START);
            if (!com.xunmeng.pinduoduo.web.prerender.a.a(this)) {
            }
            com.xunmeng.pinduoduo.web.parallelrequesthtml.a.d.b(this.z);
            this.z.u().f(this.z.o());
        } finally {
            this.z.G().A(this.z);
            com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_END.key);
            this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_END);
        }
    }

    public void r(final c.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, d, false, 18637).f1422a) {
            return;
        }
        if (aVar != null) {
            if (!isAdded()) {
                Logger.logW(this.t, "\u0005\u00075WX\u0005\u0007%s", "0", toString());
                aVar.a(q(), null);
                return;
            }
            this.g.R(getActivity().getWindow(), new com.xunmeng.pinduoduo.fastjs.api.d() { // from class: com.xunmeng.pinduoduo.web.WebFragment.1
                @Override // com.xunmeng.pinduoduo.fastjs.api.d
                public void a(Bitmap bitmap) {
                    aVar.a(WebFragment.this.q(), bitmap);
                }
            });
            return;
        }
        throw new IllegalArgumentException("callback can not be null");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 18626).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web_util.r rVar = new com.xunmeng.pinduoduo.web_util.r(this);
        this.H = rVar;
        this.epvTracker = rVar;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 18624).f1422a) {
            return;
        }
        super.setUserVisibleHint(z);
        this.z.M(z);
        PLog.logI(this.t, "\u0005\u00075Wy\u0005\u0007%b", "0", Boolean.valueOf(z));
        ((OnUserVisibleHintEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnUserVisibleHintEvent.class).c(this.z).e()).setUserVisibleHint(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 18625);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_web_popup_4750", true)) {
            return false;
        }
        return super.supportPopup();
    }

    private void Q(Bundle bundle) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{bundle}, this, d, false, 18565).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_START.key);
        this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_START);
        try {
            if (bundle == null) {
                PLog.logI(this.t, "\u0005\u000756y", "0");
            } else if (!bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
                PLog.logI(this.t, "\u0005\u000756T", "0");
            } else {
                ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
                if (forwardProps == null) {
                    PLog.logI(this.t, "\u0005\u000756U", "0");
                } else {
                    String a2 = com.xunmeng.pinduoduo.web.j.c.a(forwardProps.getUrl());
                    com.xunmeng.pinduoduo.web.j.e.e().g(this.z, a2);
                    this.z.e(a2);
                    com.xunmeng.pinduoduo.web.i.a.d.e(a2, true);
                    if (!TextUtils.isEmpty(forwardProps.getProps())) {
                        T(forwardProps);
                        this.z.G().B(forwardProps);
                        JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                        if (!TextUtils.isEmpty(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL))) {
                            String a3 = com.xunmeng.pinduoduo.web.j.c.a(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
                            com.xunmeng.pinduoduo.web.j.e.e().g(this.z, a3);
                            this.z.e(a3);
                        }
                        this.v = jSONObject.optLong("background_color");
                        int optInt = jSONObject.optInt("activity_style_");
                        this.z.w().a("PAGE_STYLE", Integer.valueOf(optInt));
                        if (optInt == 1 || optInt == -10) {
                            NavigatorHelper.a().e(this);
                        }
                        if (Boolean.parseBoolean(com.xunmeng.pinduoduo.arch.config.m.j().y("enable_bottom_sheet_web", "false")) && !com.xunmeng.pinduoduo.web.prerender.a.a(this)) {
                            com.xunmeng.pinduoduo.meepo.core.base.j w = this.z.w();
                            if (jSONObject.optInt("uno_is_bottom_sheet_container_", 0) == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            w.a("IS_BOTTOM_SHEET_CONTAINER", Boolean.valueOf(z2));
                        }
                        this.z.w().c(jSONObject.optBoolean("hide_back_button"));
                        this.z.w().i(jSONObject.optBoolean("never_pull_refresh"));
                        this.z.E().f = com.xunmeng.pinduoduo.web.j.q.a(jSONObject);
                        this.z.w().a("NORMAL_UI_STYLE", jSONObject.optString("NORMAL_UI_STYLE"));
                        this.z.w().a("IS_INSET_WEBVIEW", Boolean.valueOf(jSONObject.optBoolean("IS_INSET_WEBVIEW", false)));
                        this.z.w().a("INSET_PAGE_CREATE_TIME", Long.valueOf(jSONObject.optLong("INSET_PAGE_CREATE_TIME", -1L)));
                        this.z.w().a("IS_FAKE_ISOLATE", Boolean.valueOf(jSONObject.optBoolean("IS_FAKE_ISOLATE", false)));
                        if (jSONObject.optBoolean("IS_MAIN_WEBVIEW", false)) {
                            this.z.O().b(1);
                        }
                        this.z.w().a("UNO_HTML_DATA", jSONObject.optString("UNO_HTML_DATA"));
                        String optString = jSONObject.optString("PAGE_SCENE", "DEFAULT");
                        this.z.w().a("PAGE_SCENE", optString);
                        if ("POPUP".equals(optString) && AbTest.isTrue("uno_enable_disable_loading", false)) {
                            this.z.w().g(jSONObject.optInt("uno_disable_loading", 0) == 1);
                        }
                    }
                    this.C = new com.xunmeng.pinduoduo.web.n.a(this.z.o());
                    this.z.w().a("IMMERSIVE_MODE", Boolean.valueOf(this.C.b()));
                    com.xunmeng.pinduoduo.meepo.core.base.j w2 = this.z.w();
                    if (!this.C.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w2.a("NAVIGATION_BAR_STATE", Boolean.valueOf(z));
                }
            }
        } finally {
            com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_END.key);
            this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_END);
        }
    }

    private void T(ForwardProps forwardProps) {
        if (com.android.efix.d.c(new Object[]{forwardProps}, this, d, false, 18572).f1422a) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(forwardProps.getProps());
            int optInt = jSONObject.optInt("PARALLEL_REQUEST_TASK_ID");
            Logger.logI(this.t, "\u0005\u00075SR\u0005\u0007%d", "0", Integer.valueOf(optInt));
            this.z.w().a("PARALLEL_REQUEST_TASK_ID", Integer.valueOf(optInt));
            jSONObject.put("PARALLEL_REQUEST_TASK_ID", 0);
            forwardProps.setProps(jSONObject.toString());
        } catch (Throwable th) {
            PLog.e(this.t, "setParallelRequestTaskId : error is", th);
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, d, false, 18547);
        if (c.f1422a) {
            return (View) c.b;
        }
        com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_START.key);
        this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_START);
        try {
            if (this.B.b()) {
                PLog.logI(this.t, "\u0005\u00075PH", "0");
                ViewGroup viewGroup2 = (ViewGroup) this.rootView.getParent();
                if (viewGroup2 instanceof FrameLayout) {
                    viewGroup2.removeView(this.rootView);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.rootView.getLayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.topMargin = 0;
                    this.rootView.setLayoutParams(layoutParams);
                }
                if ((this.rootView.getContext() instanceof MutableContextWrapper) && getContext() != null) {
                    PLog.logI(this.t, "\u0005\u00075PI", "0");
                    ((MutableContextWrapper) this.rootView.getContext()).setBaseContext(getContext());
                    CustomWebView customWebView = this.g;
                    if (customWebView != null) {
                        customWebView.U(getContext());
                    }
                }
                this.z.p().setContext(getContext());
                this.A.p().b(Context.class, getContext());
                this.A.p().b(Activity.class, getActivity());
                return this.rootView;
            }
            if (com.xunmeng.pinduoduo.web.prerender.a.d(this, "pre_render_start")) {
                PLog.logI(this.t, "\u0005\u00075PJ", "0");
                layoutInflater = layoutInflater.cloneInContext(new MutableContextWrapper(getContext()));
            }
            com.xunmeng.pinduoduo.q.b.a().l("web_fragment_on_create");
            String str = this.t;
            PLog.logI(str, "WebFragment onCreateView url:" + this.z.o(), "0");
            O(layoutInflater, viewGroup, this.z.w().l("PAGE_STYLE", 0));
            ((OnCreateViewEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnCreateViewEvent.class).c(this.z).e()).onCreateView(layoutInflater, viewGroup, bundle);
            if (com.xunmeng.pinduoduo.web.prerender.a.d(this, "pre_render_start")) {
                PLog.logD(this.t, "\u0005\u00075Q6", "0");
                ViewGroup viewGroup3 = (ViewGroup) getActivity().getWindow().getDecorView();
                if (viewGroup3 instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup3.getWidth(), viewGroup3.getHeight());
                    layoutParams2.topMargin = -viewGroup3.getHeight();
                    this.rootView.setLayoutParams(layoutParams2);
                    viewGroup3.addView(this.rootView);
                    PLog.logD(this.t, "\u0005\u00075Q7", "0");
                    return new View(getContext());
                }
            }
            return this.z.W(this.rootView);
        } finally {
            com.xunmeng.pinduoduo.web.recordreport.b.h(this.z, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_END.key);
            this.z.G().z(PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_END);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(int i2, int i3, int i4, int i5) {
        com.xunmeng.pinduoduo.interfaces.m mVar = this.G;
        if (mVar != null) {
            try {
                mVar.b(this.g, i2, i3, i2 - i4, i3 - i5);
            } catch (Exception e2) {
                PLog.e(this.t, "initNormalView, onPageScrolled", e2);
            }
        }
    }

    public WebFragment() {
        com.xunmeng.pinduoduo.web.meepo.ui.n nVar = new com.xunmeng.pinduoduo.web.meepo.ui.n();
        this.y = nVar;
        com.xunmeng.pinduoduo.web.meepo.ui.i iVar = new com.xunmeng.pinduoduo.web.meepo.ui.i(nVar);
        this.z = iVar;
        this.A = iVar.t();
        this.B = new com.xunmeng.pinduoduo.web.prerender.s(iVar);
        this.M = true;
    }

    @Override // com.xunmeng.pinduoduo.base.a.a
    public Page c() {
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public ErrorStateView initErrorStateView() {
        return null;
    }

    public com.aimi.android.hybrid.b.a p() {
        return this.A;
    }

    public Page q() {
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void F(com.xunmeng.pinduoduo.interfaces.m mVar) {
        this.G = mVar;
    }
}
