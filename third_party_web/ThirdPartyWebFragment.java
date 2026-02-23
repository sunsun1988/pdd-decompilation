package com.xunmeng.pinduoduo.third_party_web;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.android.uno_api.IThirdPartyWebPlugin;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.business_ui.components.action_sheet.ActionSheetBtn;
import com.xunmeng.pinduoduo.business_ui.components.action_sheet.ParentOfActionSheet;
import com.xunmeng.pinduoduo.hybrid.host.FragmentHybridHost;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.third_party_web.view.TPBottomNavigatorView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.web.thirdparty.ThirdPartyWebBiz;
import com.xunmeng.pinduoduo.web_util.s;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import mecox.webkit.WebView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ThirdPartyWebFragment extends BaseFragment implements g {
    private com.xunmeng.pinduoduo.third_party_web.c.j F;
    private String H;
    private PddTitleBar I;
    private CustomWebView J;
    private TPBottomNavigatorView K;
    private ObjectAnimator L;
    private ErrorStateView M;
    private ThirdPartyPageLoadTracker N;
    private TextView O;
    private FragmentHybridHost W;
    private IThirdPartyWebPlugin X;
    private final String E = com.xunmeng.pinduoduo.aop_defensor.h.h("TPW.ThirdPartyWebFragment H:%s", Integer.toHexString(System.identityHashCode(this)));
    private com.xunmeng.pinduoduo.third_party_web.c.g G = new com.xunmeng.pinduoduo.third_party_web.c.g(this);
    private boolean P = false;
    private boolean Q = false;
    private boolean R = false;
    private boolean S = false;
    private String T = null;
    private com.xunmeng.pinduoduo.third_party_web.c.a U = new com.xunmeng.pinduoduo.third_party_web.c.a() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.1
        @Override // com.xunmeng.pinduoduo.third_party_web.c.a
        public boolean b(WebView webView, String str) {
            if (ThirdPartyWebFragment.this.X != null) {
                return ThirdPartyWebFragment.this.X.shouldOverrideUrlLoading(str, ThirdPartyWebFragment.this.V);
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.third_party_web.c.a
        public void c() {
            if (ThirdPartyWebFragment.this.V != null) {
                Logger.logI(ThirdPartyWebFragment.this.E, "\u0005\u000756x", "0");
                ThirdPartyWebFragment.this.V.u().m();
            }
        }
    };
    private Page V = new i();

    private void Y(Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        if (bundle == null) {
            Logger.logI(this.E, "\u0005\u000756y", "0");
        } else if (!bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            Logger.logI(this.E, "\u0005\u000756T", "0");
        } else {
            ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps == null) {
                Logger.logI(this.E, "\u0005\u000756U", "0");
                return;
            }
            JSONObject jSONObject = null;
            try {
                String props = forwardProps.getProps();
                if (!TextUtils.isEmpty(props)) {
                    jSONObject = new JSONObject(props);
                }
            } catch (Exception e) {
                Logger.i(this.E, "initArgs: ", e);
            }
            String d = com.xunmeng.pinduoduo.web.thirdparty.c.d(forwardProps);
            Uri a2 = r.a(d);
            if (jSONObject != null && jSONObject.has("ignore_middle_verify")) {
                if (jSONObject.optInt("ignore_middle_verify") == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.P = z3;
            } else if (com.xunmeng.pinduoduo.web.thirdparty.c.g(a2.toString()) && TextUtils.equals(q.a(a2, "ignore_middle_verify"), "1")) {
                this.P = true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("hide_bottom_navibar")) {
                    if (jSONObject.optInt("hide_bottom_navibar") == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.Q = z2;
                }
                if (jSONObject.has("hide_more_button")) {
                    if (jSONObject.optInt("hide_more_button") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.R = z;
                }
                String optString = jSONObject.optString("third_party_web_plugin", com.pushsdk.a.d);
                if (!TextUtils.isEmpty(optString)) {
                    this.X = (IThirdPartyWebPlugin) Router.build(optString).getModuleService(IThirdPartyWebPlugin.class);
                }
            }
            if (!this.P && !com.xunmeng.pinduoduo.web.thirdparty.c.g(a2.toString())) {
                this.H = com.xunmeng.pinduoduo.web.thirdparty.c.c(d, true);
            } else {
                this.H = d;
            }
            if (jSONObject != null && jSONObject.has("third_party_biz")) {
                this.T = jSONObject.optString("third_party_biz");
            } else {
                if (NewAppConfig.c() || NewAppConfig.debuggable()) {
                    aq(getActivity(), d);
                }
                this.T = ThirdPartyWebBiz.UNKNOWN.getName();
            }
            f.a(this.V, d, this.T);
            Logger.logI(this.E, "\u0005\u0007576\u0005\u0007%s", "0", this.H);
        }
    }

    private void Z(Map<Object, String[]> map) {
        if (map != null) {
            for (Map.Entry<Object, String[]> entry : map.entrySet()) {
                try {
                    com.aimi.android.hybrid.b.a.l(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    Logger.w(this.E, "initJsApiGlobalModuleObject error", e);
                }
            }
        }
    }

    private void aa(com.aimi.android.hybrid.b.a aVar, Map<Object, String[]> map) {
        if (map != null) {
            for (Map.Entry<Object, String[]> entry : map.entrySet()) {
                try {
                    aVar.m(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    Logger.w(this.E, "initJsApiModuleObject error", e);
                }
            }
        }
    }

    private void ab(com.aimi.android.hybrid.b.a aVar, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    aVar.m(com.xunmeng.pinduoduo.uno.a.a.a(entry.getValue(), this.V), entry.getKey());
                } catch (Exception e) {
                    Logger.w(this.E, "initJsApi: initJsApi error", e);
                }
            }
        }
    }

    private void ac(Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Logger.logI(this.E, "\u0005\u000757H\u0005\u0007%s", "0", entry.getKey());
                this.J.a(entry.getValue(), entry.getKey());
            }
        }
    }

    private void ad() {
        ErrorStateView errorStateView = (ErrorStateView) this.rootView.findViewById(R.id.pdd_res_0x7f09168d);
        this.M = errorStateView;
        errorStateView.setVisibility(8);
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.third_party_web.b

            /* renamed from: a  reason: collision with root package name */
            private final ThirdPartyWebFragment f22771a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22771a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22771a = this;
            }
        };
        if (com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_error_state_view_lazy", "false"))) {
            this.M.setNetworkOffInfoIconOnClickListenerLazy(onClickListener);
        } else {
            this.M.setNetworkOffInfoIconOnClickListener(onClickListener);
        }
        this.M.setOnRetryListener(new OnRetryListener() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.2
            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
            public void onRetry() {
                ThirdPartyWebFragment.this.k();
                ThirdPartyWebFragment.this.J.setVisibility(0);
                ThirdPartyWebFragment thirdPartyWebFragment = ThirdPartyWebFragment.this;
                thirdPartyWebFragment.h(thirdPartyWebFragment.H);
                if (com.xunmeng.pinduoduo.third_party_web.b.a.a()) {
                    Logger.logI(ThirdPartyWebFragment.this.E, "\u0005\u000756w", "0");
                    ThirdPartyWebFragment.this.V.u().k(com.pushsdk.a.d);
                }
            }
        });
    }

    private void ae() {
        PddTitleBar pddTitleBar = (PddTitleBar) this.rootView.findViewById(R.id.pdd_res_0x7f091694);
        this.I = pddTitleBar;
        pddTitleBar.setDividerVisibility(false);
        this.I.setLeftIconText(ImString.getString((int) R.string.app_third_party_close));
        if (!this.R) {
            this.I.setRightIconText(ImString.getString((int) R.string.app_third_party_more));
            this.I.setShareVisibility(true);
        } else {
            this.I.setShareVisibility(false);
        }
        this.I.setOnTitleBarListener(new PddTitleBar.OnTitleBarListener() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.3
            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view) {
                Logger.logI(ThirdPartyWebFragment.this.E, "\u0005\u000756v", "0");
                ThirdPartyWebFragment.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onShare(View view) {
                ThirdPartyWebFragment.this.ap();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onClickRightIcon(View view) {
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onClickTitle(View view) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void af() {
        com.xunmeng.pinduoduo.third_party_web.c.j jVar;
        if (!this.Q && (jVar = this.F) != null && (jVar.b() || this.F.c())) {
            this.K.setVisibility(0);
            this.K.setBackViewEnable(this.F.b());
            this.K.setForwardViewEnable(this.F.c());
            return;
        }
        this.K.setVisibility(8);
    }

    private void ag() {
        TPBottomNavigatorView tPBottomNavigatorView = (TPBottomNavigatorView) this.rootView.findViewById(R.id.pdd_res_0x7f091690);
        this.K = tPBottomNavigatorView;
        tPBottomNavigatorView.setVisibility(8);
        this.K.setOnBackForwardListener(new TPBottomNavigatorView.a() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.4
            @Override // com.xunmeng.pinduoduo.third_party_web.view.TPBottomNavigatorView.a
            public void b(View view) {
                Logger.logI(ThirdPartyWebFragment.this.E, "\u0005\u000756Y", "0");
                ThirdPartyWebFragment.this.a();
            }

            @Override // com.xunmeng.pinduoduo.third_party_web.view.TPBottomNavigatorView.a
            public void c(View view) {
                Logger.logI(ThirdPartyWebFragment.this.E, "\u0005\u0007572", "0");
                if (ThirdPartyWebFragment.this.F != null && ThirdPartyWebFragment.this.F.c()) {
                    ThirdPartyWebFragment.this.k();
                    ThirdPartyWebFragment.this.F.e();
                    ThirdPartyWebFragment.this.af();
                }
            }
        });
    }

    private ObjectAnimator ah() {
        if (this.L == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.K, View.TRANSLATION_Y, getResources().getDimension(R.dimen.pdd_res_0x7f08013b));
            this.L = ofFloat;
            ofFloat.setDuration(300L);
            this.L.setInterpolator(new DecelerateInterpolator());
        }
        return this.L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai() {
        TPBottomNavigatorView tPBottomNavigatorView;
        if (!this.Q && (tPBottomNavigatorView = this.K) != null && tPBottomNavigatorView.getVisibility() == 0 && this.K.getTranslationY() < getResources().getDimension(R.dimen.pdd_res_0x7f08013b)) {
            ah().end();
            ah().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aj() {
        TPBottomNavigatorView tPBottomNavigatorView;
        if (!this.Q && (tPBottomNavigatorView = this.K) != null && tPBottomNavigatorView.getVisibility() == 0 && this.K.getTranslationY() > 0.0f) {
            ah().end();
            ah().reverse();
        }
    }

    private void ak() {
        CustomWebView customWebView = (CustomWebView) this.rootView.findViewById(R.id.pdd_res_0x7f091695);
        this.J = customWebView;
        com.xunmeng.pinduoduo.third_party_web.c.m.a(customWebView, this, this.U);
        this.J.W(new com.xunmeng.pinduoduo.widget.nested.a.c() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.5
            @Override // com.xunmeng.pinduoduo.widget.nested.a.c
            public void onScrollChanged(int i, int i2, int i3, int i4) {
                if (Math.abs(i2 - i4) > 50) {
                    if (i2 > i4) {
                        ThirdPartyWebFragment.this.ai();
                    } else if (i2 < i4) {
                        ThirdPartyWebFragment.this.aj();
                    }
                }
            }
        });
        com.xunmeng.pinduoduo.web.d.f.h(this.J, this.H, "thirdPartyWebLoadUrl");
        h(this.H);
    }

    private void al() {
        try {
            if (this.X != null) {
                Logger.logI(this.E, "\u0005\u0007583", "0");
                com.aimi.android.hybrid.b.a t = this.V.t();
                t.p().b(Context.class, getContext());
                t.p().b(Activity.class, getActivity());
                t.p().b(Fragment.class, this);
                if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_third_party_fragment_use_meepo_jsapi_factory_6110", false) || com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                    t.p().b(Page.class, this.V);
                    t.i().c(new com.xunmeng.pinduoduo.meepo.core.b.b(t.i().b(), this.V));
                }
                FragmentHybridHost fragmentHybridHost = new FragmentHybridHost(this);
                this.W = fragmentHybridHost;
                fragmentHybridHost.setUserVisibleHint(getUserVisibleHint());
                t.j(this.W);
                t.o(new com.xunmeng.pinduoduo.hybrid.a.a(new com.xunmeng.pinduoduo.meepo.core.b.c(this.V)));
                if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_disable_third_party_url_call_jsapi_6110", true) || com.aimi.android.common.build.a.f883a) {
                    t.n(new com.xunmeng.pinduoduo.third_party_web.a.a(this.V));
                }
                if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_enable_third_party_web_jsapi_permission_6050", false) || com.aimi.android.common.build.a.f883a) {
                    t.n(new com.xunmeng.pinduoduo.hybrid.permission.e("uno.third_party_web_white_list_jsapi"));
                }
                t.b(this.V.y(), this.V.m());
                ab(t, this.X.getJsApiMap());
                Z(this.X.getGlobalJsApiModuleObject());
                aa(t, this.X.getJsApiModuleObject());
                ac(this.X.getJavaScriptInterfaces(this.V));
                this.O = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091693);
            }
        } catch (Exception e) {
            Logger.w(this.E, "onViewCreated: init jsapi and interfaces  failure", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: an */
    public void q() {
        if (this.M != null) {
            Logger.logI(this.E, "\u0005\u000759n", "0");
            this.M.updateState(ErrorState.NETWORK_OFF);
            this.M.setVisibility(0);
            if (com.xunmeng.pinduoduo.third_party_web.b.a.a() && this.J != null) {
                Logger.logI(this.E, "\u0005\u000759o", "0");
                this.J.setVisibility(4);
                this.J.s("about:blank");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ao */
    public void p() {
        ErrorStateView errorStateView = this.M;
        if (errorStateView != null) {
            errorStateView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ap() {
        final ParentOfActionSheet q = new ActionSheetBtn().p(getFragmentManager()).q(R.layout.pdd_res_0x7f0c05cc);
        q.r(new ParentOfActionSheet.a() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.6
            @Override // com.xunmeng.pinduoduo.business_ui.components.action_sheet.ParentOfActionSheet.a
            public void e(View view, DialogFragment dialogFragment) {
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0907d5), ImString.getStringForAop(ThirdPartyWebFragment.this, R.string.app_third_party_supply_message, r.a(ThirdPartyWebFragment.this.H).getHost()));
                ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090558)).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.6.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        try {
                            com.xunmeng.pinduoduo.clipboard.f.g(ThirdPartyWebFragment.this.H, "com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment");
                            ToastUtil.showToast(ThirdPartyWebFragment.this.getContext(), (int) R.string.app_third_party_copy_ok);
                        } catch (Exception e) {
                            Logger.e(ThirdPartyWebFragment.this.E, "onClick: set clipboard failed", e);
                        }
                        q.dismiss();
                    }
                });
                ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f09134c)).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.third_party_web.ThirdPartyWebFragment.6.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ThirdPartyWebFragment.this.J.C();
                        q.dismiss();
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.business_ui.components.action_sheet.ParentOfActionSheet.a
            public void f() {
            }

            @Override // com.xunmeng.pinduoduo.business_ui.components.action_sheet.ParentOfActionSheet.a
            public void g() {
            }
        }).y();
    }

    public boolean a() {
        com.xunmeng.pinduoduo.third_party_web.c.j jVar = this.F;
        if (jVar != null && jVar.b()) {
            k();
            this.F.d();
            af();
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void b() {
        if (this.J == null) {
            return;
        }
        Logger.logI(this.E, "\u0005\u000758j\u0005\u0007%s", "0", this.H);
        this.J.k();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url", this.H);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "app_foreground", String.valueOf(com.xunmeng.pinduoduo.apm.common.utils.b.h(com.xunmeng.pinduoduo.apm.common.c.h().n())));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.H));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "recycle");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "webview_type", s.c(this.J));
        Logger.logI(this.E, "\u0005\u000758B\u0005\u0007%s\u0005\u0007%s", "0", hashMap2, hashMap);
        com.aimi.android.common.cmt.a.a().I(10941L, hashMap2, hashMap);
        Logger.logI(this.E, "\u0005\u000758C\u0005\u0007%s", "0", this.H);
        this.J.l(new Runnable(this) { // from class: com.xunmeng.pinduoduo.third_party_web.c

            /* renamed from: a  reason: collision with root package name */
            private final ThirdPartyWebFragment f22772a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22772a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22772a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "type", "recover");
        Logger.logI(this.E, "\u0005\u000758B\u0005\u0007%s\u0005\u0007%s", "0", hashMap2, hashMap);
        com.aimi.android.common.cmt.a.a().I(10941L, hashMap2, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void c(String str) {
        PddTitleBar pddTitleBar = this.I;
        if (pddTitleBar != null) {
            pddTitleBar.setTitle(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void d(String str) {
        IThirdPartyWebPlugin iThirdPartyWebPlugin = this.X;
        if (iThirdPartyWebPlugin != null && this.O != null) {
            String subTitleForUrl = iThirdPartyWebPlugin.getSubTitleForUrl(str);
            if (!TextUtils.isEmpty(subTitleForUrl)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.O, subTitleForUrl);
                this.O.setVisibility(0);
                return;
            }
            this.O.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void f(String str) {
        this.H = str;
        this.V.e(str);
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void h(String str) {
        Logger.logI(this.E, "\u0005\u000758M\u0005\u0007%s", "0", str);
        f(str);
        l().b(this.J, str, this.T);
        CustomWebView customWebView = this.J;
        if (customWebView != null) {
            customWebView.s(str);
        }
        af();
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void j() {
        Logger.logI(this.E, "\u0005\u0007596", "0");
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("ThirdPartyWebFragment#showErrorView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.third_party_web.d

                /* renamed from: a  reason: collision with root package name */
                private final ThirdPartyWebFragment f22782a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22782a.q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22782a = this;
                }
            });
        } else {
            q();
        }
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void k() {
        Logger.logI(this.E, "\u0005\u000759H", "0");
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("ThirdPartyWebFragment#hideErrorView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.third_party_web.e

                /* renamed from: a  reason: collision with root package name */
                private final ThirdPartyWebFragment f22783a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22783a.p();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22783a = this;
                }
            });
        } else {
            p();
        }
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public ThirdPartyPageLoadTracker l() {
        if (this.N == null) {
            this.N = new ThirdPartyPageLoadTracker();
        }
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        Logger.logI(this.E, "\u0005\u000759T", "0");
        ak();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        Router.build("error_info").go(this.M.getContext());
    }

    private boolean am(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_third_party_web_enable_loading_6300", true) && com.xunmeng.pinduoduo.web.thirdparty.c.g(str)) {
            return true;
        }
        return false;
    }

    private void aq(Activity activity, String str) {
        String str2;
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_third_party_no_scene_show_dialog_6210", false)) {
            Logger.logI(this.E, "\u0005\u000759S", "0");
            return;
        }
        String str3 = ImString.getString((int) R.string.app_third_party_debug_dialog_content) + com.xunmeng.pinduoduo.web_url_handler.b.a.l(str) + "\n";
        if (activity instanceof BaseActivity) {
            str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((BaseActivity) activity).getReferPageContext(), "refer_page_name");
        } else {
            str2 = com.pushsdk.a.d;
        }
        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_third_party_debug_dialog_title), str3 + ("refer: " + str2));
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public Context g() {
        return getContext();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        FragmentHybridHost fragmentHybridHost = this.W;
        if (fragmentHybridHost != null) {
            fragmentHybridHost.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.V.b(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (a()) {
            Logger.logI(this.E, "\u0005\u0007595", "0");
            return true;
        }
        FragmentHybridHost fragmentHybridHost = this.W;
        if (fragmentHybridHost != null) {
            fragmentHybridHost.onBackPressed();
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Y(getArguments());
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c05ce, viewGroup, false);
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.logI(this.E, "\u0005\u000757u", "0");
        l().g();
        com.aimi.android.hybrid.b.i p = this.V.p();
        if (p != null) {
            AMNotification.get().remove(p);
        }
        if (this.J != null && com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_destroy_third_party_webview_6370", "false"))) {
            this.J.N();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ae();
        ad();
        ag();
        ak();
        this.V.c(view);
        this.F = new com.xunmeng.pinduoduo.third_party_web.c.j(this.J);
        al();
        if (am(this.H)) {
            Logger.logI(this.E, "\u0005\u00071o1", "0");
            this.V.u().k(com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public String e() {
        return this.H;
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public com.xunmeng.pinduoduo.third_party_web.c.g i() {
        return this.G;
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public void m() {
        af();
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public boolean n() {
        return this.P;
    }

    @Override // com.xunmeng.pinduoduo.third_party_web.g
    public Page o() {
        return this.V;
    }
}
