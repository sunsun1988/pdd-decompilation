package com.xunmeng.pinduoduo.embedded;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.ManualPV;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.embedded.WebEmbeddedFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.highlayer.a.b;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.WebFragment;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes4.dex */
public class WebEmbeddedFragment extends BaseFragment {
    private static boolean q;
    private EmbeddedContainer r;
    private com.xunmeng.pinduoduo.popup.highlayer.a s;
    private String t;
    private String u;
    private boolean v;
    private boolean x;
    private boolean z;
    private final String p = h.h("Pdd.WebEmbeddedFragment, H:%s", Integer.toHexString(System.identityHashCode(this)));
    private int w = 0;
    private HighLayerLoadStatus y = HighLayerLoadStatus.INIT;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.embedded.WebEmbeddedFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.popup.highlayer.e {

        /* renamed from: a  reason: collision with root package name */
        final int f14623a;
        final String d;
        final /* synthetic */ String g;

        AnonymousClass1(String str) {
            this.g = str;
            this.f14623a = WebEmbeddedFragment.this.w;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i() {
            WebEmbeddedFragment.this.I();
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
        public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
            String str2;
            super.b(aVar, i, str);
            if (this.f14623a > 0) {
                e.c(this.d, WebEmbeddedFragment.this.t);
            }
            Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073ji", "0");
            WebEmbeddedFragment.this.y = HighLayerLoadStatus.LOAD_ERROR;
            m j = m.j();
            if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            if (h.g(j.y("mc_high_layer_refresh_fix_6490", str2))) {
                ThreadPool.getInstance().uiTask(ThreadBiz.Uno, "WebEmbeddedFragment#onLoadError", new Runnable(this) { // from class: com.xunmeng.pinduoduo.embedded.d

                    /* renamed from: a  reason: collision with root package name */
                    private final WebEmbeddedFragment.AnonymousClass1 f14625a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14625a.i();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14625a = this;
                    }
                });
            } else {
                WebEmbeddedFragment.this.I();
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
        public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
            super.e(aVar, popupState, popupState2);
            if (popupState2 == PopupState.IMPRN) {
                Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073jH", "0");
                WebEmbeddedFragment.this.y = HighLayerLoadStatus.LOAD_SUCCESS;
                if (this.f14623a > 0) {
                    e.d(this.d, WebEmbeddedFragment.this.t);
                }
            }
        }
    }

    private void B() {
        C(com.pushsdk.a.d, 0);
    }

    private void C(String str, int i) {
        String str2;
        if (TextUtils.isEmpty(this.t)) {
            PLog.logI(this.p, "\u0005\u00073kl", "0");
            return;
        }
        String str3 = this.t;
        String str4 = "1";
        if (!this.v) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        String d = com.xunmeng.pinduoduo.web_url_handler.b.a.d(str3, "lego_restore", str2);
        this.t = d;
        if (i <= 0) {
            str4 = "0";
        }
        String d2 = com.xunmeng.pinduoduo.web_url_handler.b.a.d(d, "is_high_layer_refresh", str4);
        this.t = d2;
        PLog.logI(this.p, "\u0005\u00073ks\u0005\u0007%s", "0", d2);
        this.y = HighLayerLoadStatus.LOAD_START;
        com.xunmeng.pinduoduo.popup.highlayer.a.b w = j.w();
        if (w == null) {
            Logger.logI(this.p, "\u0005\u00073kU", "0");
        } else {
            this.s = w.c(D(this.t)).b(this.t).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.embedded.a
                private final WebEmbeddedFragment b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    this.b.e(jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).w(new b.a(this) { // from class: com.xunmeng.pinduoduo.embedded.b
                private final WebEmbeddedFragment b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b.a
                public void a(Map map) {
                    this.b.d(map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).s(new AnonymousClass1(str)).j().y().B(getActivity(), (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f0905ff), getChildFragmentManager());
        }
    }

    private void E() {
        EmbeddedContainer embeddedContainer = (EmbeddedContainer) this.rootView.findViewById(R.id.pdd_res_0x7f0905fe);
        this.r = embeddedContainer;
        if (embeddedContainer != null) {
            embeddedContainer.a(getChildFragmentManager());
            if (!q && this.v) {
                PLog.logI(this.p, "\u0005\u00073l4", "0");
                return;
            }
            WebFragment L = L();
            if (L == null) {
                PLog.logI(this.p, "\u0005\u00073l5", "0");
                return;
            }
            PLog.logI(this.p, "\u0005\u00073l6", "0");
            this.r.b(L);
            L.p().i().e("UnoEmbeddedContext", H());
            F(L);
        }
    }

    private void F(WebFragment webFragment) {
        if (webFragment != null && webFragment.q() != null && webFragment.q().z() != null) {
            webFragment.q().z().c(com.xunmeng.pinduoduo.meepo.core.c.a.a.class, new com.xunmeng.pinduoduo.meepo.core.c.a.c() { // from class: com.xunmeng.pinduoduo.embedded.WebEmbeddedFragment.2
                @Override // com.xunmeng.pinduoduo.meepo.core.c.a.c, com.xunmeng.pinduoduo.meepo.core.c.a.a
                public void f(Page page, String str, int i, String str2) {
                    super.f(page, str, i, str2);
                    WebEmbeddedFragment.this.z = true;
                    Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073jO", "0");
                    WebEmbeddedFragment.this.K();
                }

                @Override // com.xunmeng.pinduoduo.meepo.core.c.a.c, com.xunmeng.pinduoduo.meepo.core.c.a.a
                public void h(Page page, String str) {
                    super.h(page, str);
                    if (WebEmbeddedFragment.this.G(page, str)) {
                        Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073kg\u0005\u0007%b", "0", Boolean.valueOf(true ^ WebEmbeddedFragment.this.z));
                        if (!WebEmbeddedFragment.this.z) {
                            WebEmbeddedFragment.this.J();
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.meepo.core.c.a.c, com.xunmeng.pinduoduo.meepo.core.c.a.a
                public void i(Page page, String str) {
                    super.i(page, str);
                    if (WebEmbeddedFragment.this.G(page, str)) {
                        Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073jE", "0");
                        if (page.w().k("IS_ERROR_VIEW_RELOAD", false)) {
                            Logger.logI(WebEmbeddedFragment.this.p, "\u0005\u00073jF", "0");
                            WebEmbeddedFragment.this.z = false;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(Page page, String str) {
        if (page != null && TextUtils.equals(page.o(), str)) {
            return true;
        }
        return false;
    }

    private EmbeddedWebScene H() {
        EmbeddedWebScene embeddedWebScene = new EmbeddedWebScene();
        embeddedWebScene.a(new g(this) { // from class: com.xunmeng.pinduoduo.embedded.c
            private final WebEmbeddedFragment b;

            @Override // com.xunmeng.pinduoduo.embedded.g
            public String a() {
                return this.b.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        return embeddedWebScene;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (!this.x) {
            Logger.logI(this.p, "\u0005\u00073lw", "0");
            this.x = true;
            e.e(this.u, "highLayer");
            a("highLayer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        String str;
        if (this.y == HighLayerLoadStatus.LOAD_ERROR) {
            m j = m.j();
            if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                str = "true";
            } else {
                str = "false";
            }
            if (h.g(j.y("mc_enhance_embed_refresh_by_h5_6500", str))) {
                Logger.logI(this.p, "\u0005\u00073lC", "0");
                a("h5");
                e.e(this.u, "H5");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        Logger.logI(this.p, "\u0005\u00073lD", "0");
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.s;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    private WebFragment L() {
        ForwardProps M = M();
        if (M == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(M.getProps())) {
                jSONObject = k.a(M.getProps());
            }
            com.xunmeng.pinduoduo.bc.b.a().b().checkInsetPageArgs(jSONObject);
            jSONObject.put("activity_style_", 0);
            jSONObject.put("never_pull_refresh", false);
            jSONObject.put("IS_FAKE_ISOLATE", true);
            PLog.logI(this.p, "\u0005\u00073m2", "0");
        } catch (JSONException e) {
            PLog.e(this.p, "createWebFragment", e);
        }
        Fragment fragment = RouterService.getInstance().getFragment(getActivity(), this.u, jSONObject);
        if (!(fragment instanceof WebFragment)) {
            PLog.logI(this.p, "\u0005\u00073m3", "0");
            return null;
        }
        return (WebFragment) fragment;
    }

    private WebFragment N() {
        EmbeddedContainer embeddedContainer = this.r;
        if (embeddedContainer != null) {
            return embeddedContainer.getWebFragment();
        }
        return null;
    }

    public void a(String str) {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.s;
        if (aVar != null) {
            aVar.dismiss();
            this.w++;
            e.b(str, this.t);
            C(str, this.w);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(JSONObject jSONObject) {
        PLog.logI(this.p, "\u0005\u00073mf\u0005\u0007%s", "0", jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.s;
        if (aVar != null && aVar.onBackPressed()) {
            return true;
        }
        WebFragment N = N();
        if (N != null && N.onBackPressed()) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        PLog.logI(this.p, "\u0005\u00071l5", "0");
        if (bundle != null) {
            boolean z = bundle.getBoolean("is_container_resume", false);
            this.v = z;
            if (q && z) {
                Logger.logI(this.p, "\u0005\u00073jj", "0");
                try {
                    bundle.remove("android:support:fragments");
                } catch (Throwable th) {
                    Logger.e(this.p, "onCreate: ", th);
                }
            }
        }
        super.onCreate(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        PLog.logI(this.p, "\u0005\u00073m6", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        PLog.logI(this.p, "\u0005\u00073jG", "0");
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putBoolean("is_container_resume", true);
        }
    }

    static {
        String str;
        m j = m.j();
        if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            str = "true";
        } else {
            str = "false";
        }
        q = h.g(j.y("mc_remove_child_fragments_6470", str));
    }

    private void A() {
        ForwardProps M = M();
        if (M != null) {
            String url = M.getUrl();
            this.u = url;
            PLog.logI(this.p, "\u0005\u00073jN\u0005\u0007%s", "0", url);
            if (TextUtils.isEmpty(this.u)) {
                return;
            }
            boolean d = f.d(this.u);
            PLog.logI(this.p, "\u0005\u00073kh\u0005\u0007%b", "0", Boolean.valueOf(d));
            if (d) {
                this.t = f.a(this.u);
                PLog.logI(this.p, "\u0005\u00073ki\u0005\u0007%s", "0", this.u);
                PLog.logI(this.p, "\u0005\u00073kj\u0005\u0007%s", "0", this.t);
                return;
            }
            return;
        }
        PLog.logI(this.p, "\u0005\u00073kk", "0");
    }

    private String D(String str) {
        Uri a2 = r.a(str);
        String path = a2.getPath();
        if (TextUtils.isEmpty(path)) {
            return "uno_null";
        }
        if (path.startsWith("/")) {
            path = i.a(path, 1);
        }
        String str2 = "uno_" + path + "_" + q.a(a2, "highlayer_name");
        PLog.logI(this.p, "\u0005\u00073l3\u0005\u0007%s", "0", str2);
        return str2;
    }

    private ForwardProps M() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            Logger.logI(this.p, "\u0005\u00073m4", "0");
            return null;
        } else if (!arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            Logger.logI(this.p, "\u0005\u00073m5", "0");
            return null;
        } else {
            return (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Map map) {
        l.I(map, "UnoEmbeddedContext", H());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean defaultSupportSlideBack() {
        WebFragment N = N();
        if (N != null) {
            return N.defaultSupportSlideBack();
        }
        return super.defaultSupportSlideBack();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06fb, viewGroup, false);
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e.a(this.u, this.z, this.y);
        EmbeddedContainer embeddedContainer = this.r;
        if (embeddedContainer != null) {
            embeddedContainer.c();
            this.r = null;
        }
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.s;
        if (aVar != null) {
            aVar.dismiss();
            this.s = null;
        }
        PLog.logI(this.p, "\u0005\u00071lZ", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        WebFragment N = N();
        if (N != null) {
            N.setUserVisibleHint(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        WebFragment N = N();
        if (N != null) {
            N.setUserVisibleHint(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        PLog.logI(this.p, "\u0005\u00071Lr", "0");
        A();
        B();
        E();
    }

    public String b() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String c() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
    }
}
