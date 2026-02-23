package com.xunmeng.pinduoduo.web.prerender;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ae;
import com.xunmeng.pinduoduo.web.WebFragment;
import com.xunmeng.pinduoduo.web.meepo.event.OnPreRenderShowEvent;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderConfigCenter;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderPageConfig;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderTemplateControl;
import com.xunmeng.pinduoduo.web.prerender.j;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l implements MessageReceiver, com.xunmeng.pinduoduo.prerender.a {
    private static final boolean A = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_enable_clear_pre_render_cron_5950", "false"));
    private static final boolean B = com.xunmeng.pinduoduo.apollo.a.l().s("ab_forbid_pre_render_pic_in_pic_5740", false);
    private static volatile l C;
    private static Queue<PreRenderBean> D;
    private static volatile PreRenderConfigCenter E;
    public static com.android.efix.a f;
    private volatile List<String> F;
    private volatile Runnable G;
    private final f H = new f();

    private Integer J(PreRenderPageConfig preRenderPageConfig, String str) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{preRenderPageConfig, str}, this, f, false, 18884);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        String str2 = preRenderPageConfig.monica;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(com.xunmeng.pinduoduo.arch.config.m.j().D(str2))) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y(str2, "false"));
            PLog.logI(com.pushsdk.a.d, "\u0005\u000768R\u0005\u0007%b", "0", Boolean.valueOf(g));
            if (!g) {
                PLog.logI("Web.PreRenderFragmentManager", "getDisableGenerateTempReason, monica is closed, return false, key : " + str2, "0");
                return 61010;
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str3 = preRenderPageConfig.ab;
            if (TextUtils.isEmpty(str3) || !com.xunmeng.pinduoduo.apollo.a.l().s(str3, false)) {
                PLog.logI("Web.PreRenderFragmentManager", "getDisableGenerateTempReason, ab is closed, return false, abKey : " + str3, "0");
                return 61004;
            }
        }
        PreRenderBean peek = D.peek();
        if (peek == null) {
            return null;
        }
        if (TextUtils.equals(peek.getHostPageSn(), str)) {
            if (!E.j(peek.getRenderTime()) && !E.k(peek)) {
                if (peek.getPageConfig() != null && !TextUtils.equals(preRenderPageConfig.preRenderUrl, peek.getPageConfig().preRenderUrl)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000768V\u0005\u0007%s\u0005\u0007%s", "0", preRenderPageConfig.preRenderUrl, peek.getPageConfig().preRenderUrl);
                    n();
                    return null;
                }
                PLog.logI("Web.PreRenderFragmentManager", "getDisableGenerateTempReason, currentPage already has preRender, pageSn : " + str, "0");
                return 61006;
            }
            PLog.logI("Web.PreRenderFragmentManager", "getDisableGenerateTempReason expired, render : " + peek.toString() + " ,current : " + System.currentTimeMillis(), "0");
            n();
            return null;
        }
        PLog.logI("Web.PreRenderFragmentManager", "getDisableGenerateTempReason enable pageSn : " + str + ", clean : " + peek.getHostPageSn(), "0");
        n();
        return null;
    }

    private boolean K(Activity activity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity}, this, f, false, 18890);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 24 || !B) {
            return false;
        }
        return activity.isInPictureInPictureMode() || activity.isInMultiWindowMode();
    }

    private void L() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 18894).f1422a) {
            return;
        }
        M();
        if (A && this.G == null) {
            this.G = N();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000769v", "0");
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("Uno#tryCreateClearPreRenderTask", this.G, E.l());
        }
    }

    private void M() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 18895).f1422a && A && this.G != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000769w", "0");
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks(this.G);
            this.G = null;
        }
    }

    private Runnable N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 18896);
        if (c.f1422a) {
            return (Runnable) c.b;
        }
        return new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.prerender.q

            /* renamed from: a  reason: collision with root package name */
            private final l f26104a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26104a.u();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26104a = this;
            }
        };
    }

    private j O(String str, ForwardProps forwardProps) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, forwardProps}, this, f, false, 18903);
        if (c.f1422a) {
            return (j) c.b;
        }
        if (!PreRenderUtil.d()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ac", "0");
            return null;
        } else if (forwardProps == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ad", "0");
            return null;
        } else if (!TextUtils.equals(forwardProps.getType(), "web")) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ae", "0");
            return null;
        } else if (PreRenderUtil.r(forwardProps, "__pre_render_disable", false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076af", "0");
            return null;
        } else {
            PreRenderBean peek = D.peek();
            if (peek == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076ag", "0");
                return null;
            } else if (peek.isFreeze()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076ah", "0");
                return j.a.a().b(false).c(1).e(peek).f();
            } else if (!TextUtils.equals(peek.getHostPageSn(), str)) {
                PLog.logI("Web.PreRenderFragmentManager", "hasAvailablePreRenderTemplate fail, preRenderPageSn : " + str + ", hostPageSn : " + peek.getHostPageSn(), "0");
                return j.a.a().b(false).c(2).e(peek).f();
            } else {
                PreRenderPageConfig pageConfig = peek.getPageConfig();
                if (pageConfig != null && pageConfig.supportUrls.length != 0) {
                    if (!Q(forwardProps, pageConfig, peek)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00076aS", "0");
                        return j.a.a().b(false).c(4).e(peek).f();
                    } else if (!TextUtils.equals(peek.getRenderStatus(), "pre_render_finish")) {
                        PLog.logI("Web.PreRenderFragmentManager", "hasAvailablePreRenderTemplate fail, renderBean : " + peek, "0");
                        return j.a.a().b(false).c(5).d(4).e(peek).f();
                    } else if (E.j(peek.getRenderTime())) {
                        PLog.logI("Web.PreRenderFragmentManager", "hasAvailablePreRenderTemplate expired, renderTime : " + peek.getRenderTime() + " ,currentTime : " + System.currentTimeMillis(), "0");
                        n();
                        return j.a.a().b(false).c(6).d(5).e(peek).f();
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00076aW", "0");
                        return j.a.a().b(true).e(peek).f();
                    }
                }
                PLog.logI("Web.PreRenderFragmentManager", "hasAvailablePreRenderTemplate, pageConfig == null, return false, pageConfig : " + pageConfig, "0");
                return j.a.a().b(false).c(3).e(peek).f();
            }
        }
    }

    private boolean Q(ForwardProps forwardProps, PreRenderPageConfig preRenderPageConfig, PreRenderBean preRenderBean) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{forwardProps, preRenderPageConfig, preRenderBean}, this, f, false, 18927);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (forwardProps == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076cV", "0");
            return false;
        } else if (preRenderPageConfig != null && preRenderPageConfig.supportUrls != null && preRenderPageConfig.supportUrls.length != 0) {
            for (int i = 0; i < preRenderPageConfig.supportUrls.length; i++) {
                String e = com.xunmeng.pinduoduo.web_url_handler.a.a().e(com.xunmeng.pinduoduo.web_url_handler.b.a.l(forwardProps.getUrl()));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076du\u0005\u0007%s", "0", e);
                Uri c2 = com.xunmeng.pinduoduo.web_url_handler.b.a.c(e);
                String str = preRenderPageConfig.supportUrls[i];
                if (c2 != null && !TextUtils.isEmpty(c2.getPath()) && R(preRenderBean, c2)) {
                    boolean startsWith = c2.getPath().startsWith("/");
                    String path = c2.getPath();
                    if (startsWith) {
                        path = com.xunmeng.pinduoduo.aop_defensor.i.a(path, 1);
                    }
                    if (TextUtils.equals(path, str)) {
                        preRenderBean.setHitUrl(str);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dv\u0005\u0007%s", "0", str);
                        return true;
                    } else if (str.startsWith(path) && PreRenderUtil.y(forwardProps.getUrl(), str)) {
                        preRenderBean.setHitUrl(str);
                        return true;
                    }
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dz", "0");
            return false;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076cW\u0005\u0007%s", "0", preRenderPageConfig);
            return false;
        }
    }

    private boolean R(PreRenderBean preRenderBean, Uri uri) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{preRenderBean, uri}, this, f, false, 18933);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (uri != null && !TextUtils.isEmpty(uri.getHost())) {
            WebFragment renderFragment = preRenderBean.getRenderFragment();
            if (renderFragment != null && renderFragment.q() != null && !TextUtils.isEmpty(renderFragment.q().o())) {
                Uri c2 = com.xunmeng.pinduoduo.web_url_handler.b.a.c(renderFragment.q().o());
                if (c2 != null && !TextUtils.isEmpty(c2.getHost())) {
                    String host = c2.getHost();
                    String host2 = uri.getHost();
                    boolean equals = TextUtils.equals(host, host2);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076ec\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(equals), host, host2);
                    return equals;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076e8\u0005\u0007%s", "0", c2);
                return true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076e7\u0005\u0007%s", "0", renderFragment);
            return true;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dA\u0005\u0007%s", "0", uri);
        return true;
    }

    private void S(ForwardProps forwardProps, PreRenderBean preRenderBean) {
        if (com.android.efix.d.c(new Object[]{forwardProps, preRenderBean}, this, f, false, 18936).f1422a) {
            return;
        }
        if (forwardProps == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076eO", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
            if (!TextUtils.isEmpty(forwardProps.getProps())) {
                jSONObject.put("__pre_render_params", new JSONObject(forwardProps.getProps()));
            }
        } catch (Throwable th) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00076eP\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
        preRenderBean.setParams(jSONObject);
    }

    private synchronized String T(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 18950);
        if (c.f1422a) {
            return (String) c.b;
        }
        M();
        if (D.size() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076gr", "0");
            return null;
        }
        this.F.clear();
        PreRenderBean poll = D.poll();
        if (poll != null && poll.getRenderFragment() != null) {
            if (poll.getThawRunnable() != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076gv\u0005\u0007%s", "0", poll.getThawRunnable());
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks(poll.getThawRunnable());
            }
            WebFragment renderFragment = poll.getRenderFragment();
            if (str != null && TextUtils.equals(str, a.c(renderFragment))) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076gw\u0005\u0007%s", "0", str);
                return null;
            }
            Page q = renderFragment.q();
            View i = q.u().i();
            if (i != null && (i.getParent() instanceof ViewGroup)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076gx", "0");
                ((ViewGroup) i.getParent()).removeView(i);
            }
            PreRenderUtil.s(renderFragment);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076h0", "0");
            return q.o();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076gs", "0");
        return null;
    }

    private static void V(PreRenderBean preRenderBean, Page page, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{preRenderBean, page, jSONObject}, null, f, true, 18960).f1422a) {
            return;
        }
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String e = com.xunmeng.pinduoduo.web_url_handler.b.a.e(com.xunmeng.pinduoduo.web_url_handler.b.a.g(page.o(), optString), optString);
        W(preRenderBean, e);
        String f2 = com.xunmeng.pinduoduo.web_url_handler.b.a.f(e);
        PLog.logI("Web.PreRenderFragmentManager", "preRenderShowEvent updateUrl : " + f2, "0");
        com.aimi.android.hybrid.b.n y = page.y();
        if (y != null) {
            y.b(com.xunmeng.pinduoduo.aop_defensor.h.h("(function(){if (window && typeof window._PDDPreRender == 'undefined'){console.error('PRE_RENDER_ERROR: onPreRenderShow fail, window._PDDPreRender is undefined');return;}window._PDDPreRender.onPreRenderShow('%s', %s);}());", f2, jSONObject), null);
        }
    }

    private static void W(PreRenderBean preRenderBean, String str) {
        if (com.android.efix.d.c(new Object[]{preRenderBean, str}, null, f, true, 18962).f1422a) {
            return;
        }
        WebFragment renderFragment = preRenderBean.getRenderFragment();
        Page q = renderFragment.q();
        if (q != null) {
            q.e(str);
        }
        Bundle arguments = renderFragment.getArguments();
        Serializable serializable = arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        if (serializable instanceof ForwardProps) {
            ForwardProps forwardProps = (ForwardProps) serializable;
            forwardProps.setUrl(str);
            arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        }
    }

    public static PreRenderBean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f, true, 18854);
        if (c.f1422a) {
            return (PreRenderBean) c.b;
        }
        Queue<PreRenderBean> queue = D;
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return D.peek();
    }

    @Override // com.xunmeng.pinduoduo.prerender.a
    public synchronized void a(BaseFragment baseFragment) {
        if (com.android.efix.d.c(new Object[]{baseFragment}, this, f, false, 18857).f1422a) {
            return;
        }
        if (baseFragment != null && baseFragment.getActivity() != null) {
            if (!baseFragment.isHidden() && baseFragment.isVisible()) {
                if (baseFragment.getForwardProps() == null) {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u000761W\u0005\u0007%s", "0", baseFragment);
                    return;
                } else if (ae.a(baseFragment)) {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u0007622\u0005\u0007%s", "0", baseFragment);
                    return;
                } else if (baseFragment instanceof com.xunmeng.pinduoduo.base.a.a) {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u0007623\u0005\u0007%s", "0", baseFragment);
                    return;
                } else {
                    Map<String, String> pageContext = baseFragment.getPageContext();
                    if (pageContext == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007624\u0005\u0007%s", "0", baseFragment);
                        return;
                    }
                    final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(pageContext, "page_sn");
                    ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "PreRenderFragmentManager#startPreRender", new Runnable(str) { // from class: com.xunmeng.pinduoduo.web.prerender.m

                        /* renamed from: a  reason: collision with root package name */
                        private final String f26100a;

                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.web.resourceprefetch.g.b().c(this.f26100a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f26100a = str;
                        }
                    });
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_user_idle_prerender_5470", true)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000762w\u0005\u0007%s", "0", str);
                        final WeakReference weakReference = new WeakReference(baseFragment);
                        i.b(new Runnable(this, str, weakReference) { // from class: com.xunmeng.pinduoduo.web.prerender.n

                            /* renamed from: a  reason: collision with root package name */
                            private final l f26101a;
                            private final String b;
                            private final WeakReference c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f26101a.y(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f26101a = this;
                                this.b = str;
                                this.c = weakReference;
                            }
                        });
                    } else {
                        i(baseFragment.getActivity(), str, null, null);
                    }
                    return;
                }
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u000761V\u0005\u0007%s", "0", baseFragment);
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u000761m", "0");
    }

    @Override // com.xunmeng.pinduoduo.prerender.a
    public synchronized boolean b(String str, ForwardProps forwardProps, boolean z) {
        String url;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, forwardProps, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 18919);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        j O = O(str, forwardProps);
        if (O == null) {
            return false;
        }
        PreRenderBean g = O.g();
        if (g != null) {
            if (!z && O.c() != null) {
                PreRenderUtil.g(g, com.xunmeng.pinduoduo.aop_defensor.p.b(O.c()));
            }
            if (O.b() != null) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b(O.b());
                if (forwardProps == null) {
                    url = com.pushsdk.a.d;
                } else {
                    url = forwardProps.getUrl();
                }
                PreRenderUtil.h(g, b, url);
            }
        }
        if (!O.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076cc", "0");
            return false;
        }
        boolean P = P(forwardProps, g);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076cd\u0005\u0007%b", "0", Boolean.valueOf(P));
        return P;
    }

    @Override // com.xunmeng.pinduoduo.prerender.a
    public synchronized Fragment c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 18938);
        if (c.f1422a) {
            return (Fragment) c.b;
        }
        PreRenderBean poll = D.poll();
        if (poll != null && poll.getRenderFragment() != null) {
            WebFragment renderFragment = poll.getRenderFragment();
            FragmentActivity activity = renderFragment.getActivity();
            Bundle arguments = renderFragment.getArguments();
            if (activity == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076eW\u0005\u0007%s", "0", activity);
                if (arguments != null) {
                    arguments.putString("PRE_RENDER_STATUS", "pre_render_invalid");
                }
                PreRenderUtil.g(poll, 6);
                n();
                M();
                return null;
            }
            activity.getSupportFragmentManager().beginTransaction().remove(renderFragment).commitNowAllowingStateLoss();
            if (!poll.isSendShowEvent()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076fr", "0");
                U(poll);
            }
            if (arguments != null) {
                arguments.putString("PRE_RENDER_STATUS", "pre_render_show");
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076fv\u0005\u0007%s", "0", renderFragment);
            PreRenderUtil.g(poll, 3);
            M();
            return renderFragment;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076eQ", "0");
        PreRenderUtil.g(poll, 6);
        return null;
    }

    @Override // com.xunmeng.pinduoduo.prerender.a
    public synchronized void d(BaseActivity baseActivity, String str) {
        if (com.android.efix.d.c(new Object[]{baseActivity, str}, this, f, false, 18867).f1422a) {
            return;
        }
        if (baseActivity != null && !TextUtils.isEmpty(str)) {
            String w = PreRenderUtil.w(baseActivity);
            if (TextUtils.isEmpty(w)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763k", "0");
                return;
            }
            String f2 = PreRenderTemplateControl.a().f(str, w);
            if (TextUtils.isEmpty(f2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763q\u0005\u0007%s\u0005\u0007%s", "0", str, w);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000763Z\u0005\u0007%s\u0005\u0007%s", "0", w, f2);
            i(baseActivity, w, f2, null);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762D", "0");
    }

    @Override // com.xunmeng.pinduoduo.prerender.a
    public synchronized Fragment e(BaseActivity baseActivity, ForwardProps forwardProps) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseActivity, forwardProps}, this, f, false, 18942);
        if (c.f1422a) {
            return (Fragment) c.b;
        } else if (baseActivity != null && forwardProps != null) {
            String w = PreRenderUtil.w(baseActivity);
            PreRenderBean peek = D.peek();
            if (peek != null && peek.getPageConfig() != null) {
                String str = peek.getPageConfig().preRenderUrl;
                if (!PreRenderTemplateControl.a().e(str, w)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076fZ\u0005\u0007%s\u0005\u0007%s", "0", str, w);
                    return null;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076g0", "0");
                if (b(peek.getHostPageSn(), forwardProps, false)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076g1", "0");
                    return c();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076g2", "0");
                return null;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076fY", "0");
            return null;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076fV\u0005\u0007%s\u0005\u0007%s", "0", baseActivity, forwardProps);
            return null;
        }
    }

    public synchronized void i(final FragmentActivity fragmentActivity, final String str, final String str2, final u uVar) {
        if (com.android.efix.d.c(new Object[]{fragmentActivity, str, str2, uVar}, this, f, false, 18870).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "PreRenderFragmentManager#startPreRender", new Runnable(this, str2, str, fragmentActivity, uVar) { // from class: com.xunmeng.pinduoduo.web.prerender.o

            /* renamed from: a  reason: collision with root package name */
            private final l f26102a;
            private final String b;
            private final String c;
            private final FragmentActivity d;
            private final u e;

            @Override // java.lang.Runnable
            public void run() {
                this.f26102a.w(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26102a = this;
                this.b = str2;
                this.c = str;
                this.d = fragmentActivity;
                this.e = uVar;
            }
        });
    }

    public synchronized void j(final FragmentActivity fragmentActivity, final String str, final String str2) {
        if (com.android.efix.d.c(new Object[]{fragmentActivity, str, str2}, this, f, false, 18873).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "PreRenderFragmentManager#startPreRenderByAlmighty", new Runnable(this, str2, fragmentActivity, str) { // from class: com.xunmeng.pinduoduo.web.prerender.p

            /* renamed from: a  reason: collision with root package name */
            private final l f26103a;
            private final String b;
            private final FragmentActivity c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f26103a.v(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26103a = this;
                this.b = str2;
                this.c = fragmentActivity;
                this.d = str;
            }
        });
    }

    public synchronized void k(Fragment fragment, FastJsWebView fastJsWebView) {
        if (com.android.efix.d.c(new Object[]{fragment, fastJsWebView}, this, f, false, 18900).f1422a) {
            return;
        }
        if (fragment != null && fragment.getActivity() != null) {
            PreRenderBean peek = D.peek();
            if (peek != null && fragment.equals(peek.getRenderFragment())) {
                if (com.xunmeng.pinduoduo.util.a.d(peek.getRenderFragment().getActivity())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000769C", "0");
                    n();
                    return;
                }
                peek.setRenderStatus("pre_render_finish");
                peek.setTempStatus("pre_render_finish");
                PreRenderUtil.g(peek, 2);
                PreRenderUtil.n(peek.getRenderFragment().q(), "nativeReceiveTemplateReady");
                PLog.logI(com.pushsdk.a.d, "\u0005\u000769D\u0005\u0007%s", "0", fragment.toString());
                if (peek.getPageConfig() == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000769E", "0");
                    return;
                }
                this.F.add(peek.getPageConfig().preRenderUrl);
                if (peek.getPageConfig().refreshTemplate) {
                    E.n(peek.getPageConfig());
                }
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u000769B\u0005\u0007%s\u0005\u0007%s", "0", fragment.toString(), peek);
            PreRenderUtil.s(fragment);
        }
    }

    public boolean l(String str, ForwardProps forwardProps) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, forwardProps}, this, f, false, 18911);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        j O = O(str, forwardProps);
        if (O != null && O.a()) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076aX\u0005\u0007%b", "0", Boolean.valueOf(z));
        return z;
    }

    public boolean m(String str, ForwardProps forwardProps) {
        boolean z;
        boolean z2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, forwardProps}, this, f, false, 18915);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return false;
        }
        j O = O(str, forwardProps);
        if (O == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076bz", "0");
            return false;
        } else if (O.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076bA", "0");
            return true;
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_forbid_check_unfinished_temp_5940", false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076bB", "0");
            return false;
        } else {
            PreRenderBean g = O.g();
            if (g != null) {
                Integer c2 = O.c();
                if (c2 != null && com.xunmeng.pinduoduo.aop_defensor.p.b(c2) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z3 = !TextUtils.equals(g.getRenderStatus(), "no_pre_render");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076bG\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(z2), Boolean.valueOf(z3));
                if (z3 && z2) {
                    z = true;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076bH\u0005\u0007%b", "0", Boolean.valueOf(z));
                    return z;
                }
            }
            z = false;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076bH\u0005\u0007%b", "0", Boolean.valueOf(z));
            return z;
        }
    }

    public synchronized void n() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 18947).f1422a) {
            return;
        }
        T(null);
    }

    public synchronized String o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 18949);
        if (c.f1422a) {
            return (String) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076g3", "0");
        return T("pre_render_show");
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        PreRenderBean h;
        if (com.android.efix.d.c(new Object[]{message0}, this, f, false, 18963).f1422a) {
            return;
        }
        String str = message0.name;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076hr\u0005\u0007%s", "0", str);
        char c = 65535;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 997811965) {
            if (i == 1863234584 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_pre_render_temp_redirect")) {
                c = 1;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
            c = 0;
        }
        if (c != 0) {
            if (c == 1) {
                String optString = message0.payload.optString("key_pre_render_redirect_temp_hash");
                if (!TextUtils.isEmpty(optString) && (h = h()) != null && h.getRenderFragment() != null && TextUtils.equals(optString, Integer.toHexString(System.identityHashCode(h.getRenderFragment())))) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076hG\u0005\u0007%s", "0", h.getHostPageSn());
                    n();
                    return;
                }
                return;
            }
            return;
        }
        n();
        E.f();
    }

    public synchronized boolean p(Fragment fragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment}, this, f, false, 18954);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (D.size() != 0 && fragment != null) {
            PreRenderBean peek = D.peek();
            if (peek != null && peek.getRenderFragment() != null) {
                return fragment.equals(peek.getRenderFragment());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076h3", "0");
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076h2", "0");
        return false;
    }

    public synchronized void q() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 18956).f1422a) {
            return;
        }
        PreRenderBean peek = D.peek();
        if (peek != null && peek.getRenderFragment() != null) {
            if (!peek.isSendShowEvent()) {
                U(peek);
            }
            return;
        }
        PLog.logI("Web.PreRenderFragmentManager", "sendPreRenderShowEvent fail, preRenderBean : " + peek, "0");
    }

    public boolean r(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 18964);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.F.contains(str);
    }

    public void s(String str) {
        WebFragment renderFragment;
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 18965).f1422a) {
            return;
        }
        PreRenderBean peek = D.peek();
        if (peek != null && (renderFragment = peek.getRenderFragment()) != null) {
            renderFragment.q().w().a("WEBVIEW_PAGE_ID", str);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076hL\u0005\u0007%s", "0", str);
        }
    }

    public void t(Activity activity) {
        PreRenderBean peek;
        if (com.android.efix.d.c(new Object[]{activity}, this, f, false, 18966).f1422a || !PreRenderUtil.c || !(activity instanceof BaseActivity)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076hN", "0");
        try {
            if (com.xunmeng.pinduoduo.fastjs.utils.b.a(D) || (peek = D.peek()) == null) {
                return;
            }
            if (TextUtils.equals(peek.getHostActivityStamp(), Integer.toHexString(System.identityHashCode(activity))) && a.e(peek.getRenderFragment(), "pre_render_show")) {
                String str = peek.getPageConfig().preRenderUrl;
                String hostPageSn = peek.getHostPageSn();
                PreRenderUtil.j(str, hostPageSn, 10);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076hO\u0005\u0007%s\u0005\u0007%s", "0", hostPageSn, str);
                n();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076hP\u0005\u0007%s", "0", peek);
        } catch (Throwable th) {
            Logger.e("Web.PreRenderFragmentManager", "tryClearUselessPreRenderTemp", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(String str, WeakReference weakReference) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076hS\u0005\u0007%s", "0", str);
        BaseFragment baseFragment = (BaseFragment) weakReference.get();
        if (baseFragment != null && !baseFragment.isDetached() && baseFragment.getActivity() != null) {
            String a2 = this.H.a(str);
            if (TextUtils.isEmpty(a2)) {
                i(baseFragment.getActivity(), str, null, null);
                return;
            } else {
                j(baseFragment.getActivity(), str, a2);
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00076hT\u0005\u0007%s", "0", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0256  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(android.support.v4.app.FragmentActivity r17, java.lang.String r18, com.xunmeng.pinduoduo.web.prerender.config.PreRenderPageConfig r19, com.xunmeng.pinduoduo.web.prerender.u r20) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.prerender.l.x(android.support.v4.app.FragmentActivity, java.lang.String, com.xunmeng.pinduoduo.web.prerender.config.PreRenderPageConfig, com.xunmeng.pinduoduo.web.prerender.u):void");
    }

    private boolean P(ForwardProps forwardProps, PreRenderBean preRenderBean) {
        String str = com.pushsdk.a.d;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{forwardProps, preRenderBean}, this, f, false, 18924);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            S(forwardProps, preRenderBean);
            Bundle arguments = preRenderBean.getRenderFragment().getArguments();
            arguments.putString("PRE_RENDER_STATUS", "pre_render_ready_show");
            preRenderBean.setTempStatus("pre_render_ready_show");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ci", "0");
            arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
            return true;
        } catch (Throwable th) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00076cQ\u0005\u0007%s", "0", Log.getStackTraceString(th));
            PreRenderUtil.g(preRenderBean, 6);
            PreRenderUtil.e(th, 6);
            n();
            if (forwardProps != null) {
                str = forwardProps.getUrl();
            }
            PreRenderUtil.h(preRenderBean, 7, str);
            return false;
        }
    }

    private void U(PreRenderBean preRenderBean) {
        JSONObject params;
        if (com.android.efix.d.c(new Object[]{preRenderBean}, this, f, false, 18958).f1422a) {
            return;
        }
        try {
            WebFragment renderFragment = preRenderBean.getRenderFragment();
            if (preRenderBean.getParams() == null) {
                params = new JSONObject();
            } else {
                params = preRenderBean.getParams();
            }
            V(preRenderBean, renderFragment.q(), params);
            ((OnPreRenderShowEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPreRenderShowEvent.class).c(renderFragment.q()).e()).onPreRenderShow();
            preRenderBean.setHasSendShowEvent(true);
            this.F.remove(preRenderBean.getPageConfig().preRenderUrl);
            PreRenderUtil.n(renderFragment.q(), "nativeSendShowEvent");
            PLog.logI("Web.PreRenderFragmentManager", "sendPreRenderShowEvent : " + renderFragment.toString() + " ,currentTime : " + System.currentTimeMillis(), "0");
        } catch (Throwable th) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00076h9\u0005\u0007%s", "0", Log.getStackTraceString(th));
            PreRenderUtil.e(th, 5);
            n();
        }
    }

    public static synchronized l g() {
        synchronized (l.class) {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f, true, 18849);
            if (c.f1422a) {
                return (l) c.b;
            }
            if (C == null) {
                synchronized (l.class) {
                    if (C == null) {
                        C = new l();
                    }
                }
            }
            return C;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076hQ", "0");
        o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str, FragmentActivity fragmentActivity, String str2) {
        if (this.H.b(str)) {
            return;
        }
        i(fragmentActivity, str2, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(String str, final String str2, final FragmentActivity fragmentActivity, final u uVar) {
        PreRenderPageConfig g;
        E.b();
        if (!TextUtils.isEmpty(str)) {
            g = E.h(str);
        } else {
            g = E.g(str2);
        }
        final PreRenderPageConfig preRenderPageConfig = g;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076hR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, preRenderPageConfig);
        ThreadPool.getInstance().newMainHandler(ThreadBiz.Uno).post("PreRenderFragmentManager#startPreRenderNew", new Runnable(this, fragmentActivity, str2, preRenderPageConfig, uVar) { // from class: com.xunmeng.pinduoduo.web.prerender.r

            /* renamed from: a  reason: collision with root package name */
            private final l f26105a;
            private final FragmentActivity b;
            private final String c;
            private final PreRenderPageConfig d;
            private final u e;

            @Override // java.lang.Runnable
            public void run() {
                this.f26105a.x(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26105a = this;
                this.b = fragmentActivity;
                this.c = str2;
                this.d = preRenderPageConfig;
                this.e = uVar;
            }
        });
    }

    private l() {
        D = new ConcurrentLinkedQueue();
        this.F = new LinkedList();
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.LOGIN_STATUS_CHANGED, "msg_pre_render_temp_redirect"));
        E = PreRenderConfigCenter.d();
    }
}
