package com.xunmeng.pinduoduo.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_default_home.c.a;
import com.xunmeng.pinduoduo.app_default_home.fps.FpsCanary;
import com.xunmeng.pinduoduo.appstartup.app.AppInitialization;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.n;
import com.xunmeng.pinduoduo.basekit.util.r;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeCallback;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinUtil;
import com.xunmeng.pinduoduo.home.base.util.HomeDataUtil;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui_home_activity.widget.MainFrameContainerView;
import com.xunmeng.pinduoduo.ui_home_activity.widget.SpecialMainFrameContainerView;
import com.xunmeng.pinduoduo.ui_home_activity.widget.StatusBarHolderView;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.HomeDataManager;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.b_1;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.af;
import com.xunmeng.pinduoduo.util.t;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.util_home_activity.HomeActivityUtil;
import com.xunmeng.pinduoduo.web.activity.BaseWebActivity;
import com.xunmeng.pinduoduo.widget.p;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HomeActivity extends BaseWebActivity implements com.xunmeng.pinduoduo.home.base.skin.d, com.xunmeng.pinduoduo.interfaces.i, PddTabView.a_1 {
    private static int aI;
    public static com.android.efix.a m;
    public static Fragment n;
    private View I;
    private PddTabView J;
    private FrameLayout K;
    private b_1 aB;
    private IHomeCallback aG;
    private com.xunmeng.pinduoduo.ui_home_activity.b.a aH;
    private boolean aL;
    private com.xunmeng.pinduoduo.ui_home_activity.a.a aO;
    private HomeTabList ar;
    private final String F = "cold_start_count";
    private final SparseArray<Map<String, String>> G = new SparseArray<>(5);
    private final SparseArray<Map<String, String>> H = new SparseArray<>(5);
    private int as = -1;
    private int ax = -2;
    private String ay = com.pushsdk.a.d;
    private long az = 0;
    private boolean aA = false;
    private com.xunmeng.pinduoduo.home.base.e.a aC = new com.xunmeng.pinduoduo.home.base.e.a();
    private com.xunmeng.pinduoduo.home.base.skin.b aD = com.xunmeng.pinduoduo.home.base.skin.b.a();
    private int aE = 1;
    private boolean aF = false;
    private int aJ = 0;
    private boolean aK = false;
    private int aM = -1;
    private com.xunmeng.pinduoduo.util_home_activity.d aN = null;
    private Runnable aP = new Runnable(this) { // from class: com.xunmeng.pinduoduo.ui.activity.a

        /* renamed from: a  reason: collision with root package name */
        private final HomeActivity f25102a;

        @Override // java.lang.Runnable
        public void run() {
            this.f25102a.v();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25102a = this;
        }
    };

    private static void aQ(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, null, m, true, 17958).f1422a) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = activity.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            window.addFlags(Integer.MIN_VALUE);
            t.a(window, 0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            Window window2 = activity.getWindow();
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.flags = 67108864 | attributes.flags;
            window2.setAttributes(attributes);
        }
    }

    private void aS() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 17965).f1422a) {
            return;
        }
        this.aC.a(new com.xunmeng.pinduoduo.home.base.e.c(this) { // from class: com.xunmeng.pinduoduo.ui.activity.b

            /* renamed from: a  reason: collision with root package name */
            private final HomeActivity f25103a;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f25103a.y();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25103a = this;
            }
        });
    }

    private void aT() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 17966).f1422a) {
            return;
        }
        this.aG = (IHomeCallback) Router.build("home_callback").getModuleService(IHomeCallback.class);
        IHomeBiz iHomeBiz = (IHomeBiz) Router.build("home_base").getGlobalService(IHomeBiz.class);
        a aVar = new a(this);
        iHomeBiz.setHomeRedDotUiListener(aVar);
        iHomeBiz.setHomeTabListener(aVar);
        IHome.d.f16338a.reset();
        IHome.d.f16338a.setIBottomTabManager(aVar);
    }

    private void aU(Intent intent) {
        Bundle n2;
        if (com.android.efix.d.c(new Object[]{intent}, this, m, false, 17967).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_initSetupEntity_start");
        this.aB = new b_1(this);
        if (this.ar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075tv", "0");
            this.ar = this.aB.getLocalTabs();
        }
        if (intent != null && (n2 = com.xunmeng.pinduoduo.aop_defensor.j.n(intent)) != null) {
            int i = n2.getInt("elder_mode_change", -1);
            this.aM = i;
            if (i == 1 || i == 0) {
                this.ar = HomeDataManager.rewriteHomeTabList();
                bb(this.aM);
            }
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_initSetupEntity_end");
    }

    private void aV(HomeTabList homeTabList) {
        if (com.android.efix.d.c(new Object[]{homeTabList}, this, m, false, 17969).f1422a) {
            return;
        }
        if (com.aimi.android.common.auth.b.S()) {
            if (homeTabList.bottom_tabs != null && l.u(homeTabList.bottom_tabs) != 3) {
                com.xunmeng.pinduoduo.home.base.g.a.a(231, "elder size error", "size :" + l.u(homeTabList.bottom_tabs));
                return;
            }
            return;
        }
        if (homeTabList.bottom_tabs != null && l.u(homeTabList.bottom_tabs) != 5) {
            com.xunmeng.pinduoduo.home.base.g.a.a(231, "size error", "size :" + l.u(homeTabList.bottom_tabs));
        }
        if (homeTabList.getAllTopOpts() != null && l.u(homeTabList.getAllTopOpts()) <= 10) {
            com.xunmeng.pinduoduo.home.base.g.a.a(212, "size error ", "size :" + l.u(homeTabList.getAllTopOpts()));
        }
    }

    private void aW(Intent intent) {
        if (!com.android.efix.d.c(new Object[]{intent}, this, m, false, 17975).f1422a && intent != null) {
            this.aL = ba(intent);
        }
    }

    private void aX(Intent intent, JSONObject jSONObject) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{intent, jSONObject}, this, m, false, 17977).f1422a || jSONObject == null) {
            return;
        }
        if (intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS) || intent.hasExtra("track_boot_url")) {
            setPageSourceMap(getPageSourceIndex(), new HashMap());
            b.a.b(this, null, jSONObject, com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "track_boot_url"));
            Map<String, String> pageSource = getPageSource(false, getPageSourceIndex());
            if (pageSource != null && pageSource.containsKey("source_application")) {
                z = true;
            }
            if (!z) {
                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "source_application");
                if (!TextUtils.isEmpty(f)) {
                    if (pageSource == null) {
                        HashMap hashMap = new HashMap(1);
                        l.I(hashMap, "source_application", f);
                        setPageSourceMap(getPageSourceIndex(), hashMap);
                        return;
                    }
                    l.I(pageSource, "source_application", f);
                }
            }
        }
    }

    private void aY(Intent intent, JSONObject jSONObject) {
        String str;
        int i;
        if (com.android.efix.d.c(new Object[]{intent, jSONObject}, this, m, false, 17980).f1422a) {
            return;
        }
        if (jSONObject != null) {
            i = jSONObject.optInt("index", -1);
            str = jSONObject.optString("link");
            if (i == -1) {
                i = bR(str);
            }
        } else {
            str = com.pushsdk.a.d;
            i = -1;
        }
        if (i >= 0) {
            bt(i, false, RouterService.getInstance().url2ForwardProps(str));
        } else if (intent.hasExtra("back_index")) {
            bs(com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "back_index", 0), false);
        } else if (jSONObject != null && jSONObject.optInt("newpage_on_demand", -1) == 1 && !TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(this, str, null);
        }
    }

    private void aZ(Intent intent, JSONObject jSONObject) {
        if (!com.android.efix.d.c(new Object[]{intent, jSONObject}, this, m, false, 17981).f1422a && jSONObject != null && l.R("category", jSONObject.optString("jump_sub_page"))) {
            bs(0, false);
            String optString = jSONObject.optString("opt_id");
            Message0 message0 = new Message0("key_home_jump_category_page");
            message0.put("key_home_jump_category_page_opt_id", optString);
            MessageCenter.getInstance().send(message0);
        }
    }

    private void bA(Fragment fragment, ForwardProps forwardProps) {
        if (!com.android.efix.d.c(new Object[]{fragment, forwardProps}, this, m, false, 18044).f1422a && com.xunmeng.pinduoduo.home.base.util.a.g() && (fragment instanceof com.xunmeng.pinduoduo.home.base.interfaces.a)) {
            ((com.xunmeng.pinduoduo.home.base.interfaces.a) fragment).aa(forwardProps);
        }
    }

    private void bB(Fragment fragment, ForwardProps forwardProps, boolean z) {
        ForwardProps forwardProps2;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (com.android.efix.d.c(new Object[]{fragment, forwardProps, new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18045).f1422a || fragment == null) {
            return;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            bA(fragment, forwardProps);
            return;
        }
        if (arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps2 = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String url = forwardProps2.getUrl();
            if (forwardProps != null && !forwardProps.equals(forwardProps2)) {
                forwardProps2 = HomeActivityUtil.mergeForwardProps(forwardProps2, forwardProps);
                if (forwardProps2 != null) {
                    url = forwardProps2.getUrl();
                }
                z2 = true;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps2);
                bA(fragment, forwardProps2);
                z4 = true;
            }
            if ((fragment instanceof com.xunmeng.pinduoduo.base.a.a) && !z && z3) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075wX", "0");
                Page c = ((com.xunmeng.pinduoduo.base.a.a) fragment).c();
                com.android.uno_api.c b = com.android.uno_api.e.a().b();
                if (b != null && !TextUtils.isEmpty(url)) {
                    b.loadUrl(c, url);
                }
            }
        }
        if (!z4) {
            bA(fragment, forwardProps);
        }
    }

    private void bC(int i) {
        boolean z;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18046).f1422a) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075xq", "0");
            return;
        }
        Window window = getWindow();
        if (window == null || window.getDecorView() == null) {
            return;
        }
        View rootView = getRootView();
        if (rootView == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075xv", "0");
            if (!NewAppConfig.debuggable()) {
                return;
            }
            throw new RuntimeException("rootView is null");
        }
        u.O(rootView, false);
        if (bE(i)) {
            rootView.setPadding(0, 0, 0, 0);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075xW", "0");
        } else {
            rootView.setPadding(0, bk(), 0, 0);
            PLog.logI("PddHome.HomeActivity", "fitStatusBarAndPadding setPadding " + bk(), "0");
        }
        boolean bF = bF(i);
        PLog.logI("PddHome.HomeActivity", "fitStatusBarAndPadding needLightMode = " + bF, "0");
        if (this.aA) {
            z = !bF;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075xZ", "0");
            z = false;
            i2 = -16777216;
        }
        changeStatusBarColor(i2, z);
    }

    private boolean bD(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18047);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Fragment bI = bI(i);
        return (bI instanceof com.xunmeng.pinduoduo.home.api.a) && ((com.xunmeng.pinduoduo.home.api.a) bI).R();
    }

    private boolean bE(int i) {
        HomeTabList homeTabList;
        HomeBottomTab homeBottomTab;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18048);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean z = this.aA;
        PLog.logI("PddHome.HomeActivity", "support immersive ui =" + z, "0");
        if (!z || (homeTabList = this.ar) == null || homeTabList.bottom_tabs == null || i < 0 || i >= l.u(this.ar.bottom_tabs) || (homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i)) == null) {
            return false;
        }
        ForwardProps forwardProps = homeBottomTab.getForwardProps();
        if (!TextUtils.equals(forwardProps.getType(), "web") && !TextUtils.equals(forwardProps.getType(), "pdd_lego_v8_container")) {
            if (bD(i)) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 24 && (bm() || bn());
        }
        Map<String, String> urlParams = homeBottomTab.getUrlParams();
        if (urlParams != null && urlParams.containsKey("_pdd_fs")) {
            boolean equals = TextUtils.equals((String) l.h(urlParams, "_pdd_fs"), "1");
            PLog.logI("PddHome.HomeActivity", "immersive ui=" + equals, "0");
            return equals;
        }
        return false;
    }

    private boolean bF(int i) {
        HomeBottomTab homeBottomTab;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18049);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList == null || homeTabList.bottom_tabs == null || i < 0 || i >= l.u(this.ar.bottom_tabs) || (homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i)) == null) {
            return false;
        }
        Map<String, String> urlParams = homeBottomTab.getUrlParams();
        if (urlParams != null) {
            str = (String) l.h(urlParams, "_pdd_sbs");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "1")) {
            return true;
        }
        Fragment bI = bI(i);
        if ((bI instanceof com.xunmeng.pinduoduo.home.api.a) && ((com.xunmeng.pinduoduo.home.api.a) bI).S() == 0) {
            return true;
        }
        return d(cc(i)) && this.aE == 0;
    }

    private boolean bG(int i) {
        HomeTabList homeTabList;
        HomeBottomTab homeBottomTab;
        Map<String, String> urlParams;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18050);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (bT(i) || (homeTabList = this.ar) == null || homeTabList.bottom_tabs == null || i < 0 || i >= l.u(this.ar.bottom_tabs) || (homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i)) == null || (urlParams = homeBottomTab.getUrlParams()) == null) {
            return false;
        }
        return TextUtils.equals((String) l.h(urlParams, "tab_show_type"), "1");
    }

    private void bH(int i) {
        HomeTabList homeTabList;
        HomeBottomTab homeBottomTab;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18051).f1422a || (homeTabList = this.ar) == null || homeTabList.bottom_tabs == null || (homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i)) == null) {
            return;
        }
        RouterService.getInstance().go(this, homeBottomTab.link, homeBottomTab.getExtMap());
    }

    private Fragment bI(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18052);
        if (c.f1422a) {
            return (Fragment) c.b;
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null && i >= 0 && i < l.u(this.ar.bottom_tabs)) {
            HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i);
            if (homeBottomTab == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075yP", "0");
                return null;
            }
            try {
                return getSupportFragmentManager().findFragmentByTag(bJ(homeBottomTab));
            } catch (IndexOutOfBoundsException e) {
                PLog.e("PddHome.HomeActivity", e);
            }
        }
        return null;
    }

    private void bK() {
        String props;
        if (com.android.efix.d.c(new Object[0], this, m, false, 18054).f1422a) {
            return;
        }
        String bV = bV(bO());
        ForwardProps forwardProps = null;
        if (bV != null) {
            forwardProps = new ForwardProps(bV);
            if (TextUtils.isEmpty(forwardProps.getProps())) {
                props = "{}";
            } else {
                props = forwardProps.getProps();
            }
            try {
                JSONObject a2 = k.a(props);
                a2.put("only_client_use_android_back_home_refresh", true);
                forwardProps.setProps(a2.toString());
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075zm", "0");
            } catch (JSONException e) {
                Logger.e("PddHome.HomeActivity", e);
            }
        }
        bt(bO(), false, forwardProps);
    }

    private void bL(Fragment fragment) {
        if (com.android.efix.d.c(new Object[]{fragment}, this, m, false, 18056).f1422a) {
            return;
        }
        PLog.logI("PddHome.HomeActivity", "onBottomTap(), tab_tap,  curIndex = " + this.as, "0");
        if (fragment != null && fragment.isResumed() && (fragment instanceof p)) {
            ((p) fragment).T();
        }
    }

    private void bM() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18058).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_onPageInit_start");
        bq();
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_onPageInit_end");
    }

    private void bN(int i, IHomeBiz.a.C0678a c0678a) {
        com.xunmeng.pinduoduo.ui_home_activity.b.a aVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), c0678a}, this, m, false, 18067).f1422a && (aVar = this.aH) != null && c0678a != null) {
            aVar.b(i, c0678a);
        }
    }

    private int bO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18069);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return bQ(0);
    }

    private List<String> bP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18071);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(BotMessageConstants.HOME_PAGE_SWITCH_TAG);
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        arrayList.add(BotMessageConstants.NETWORK_STATUS_CHANGE);
        arrayList.add(BotMessageConstants.APP_RETURN_FROM_BACKGROUND);
        arrayList.add("key_homepage_refresh");
        return arrayList;
    }

    private int bQ(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18091);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null) {
            int u = l.u(this.ar.bottom_tabs);
            for (int i2 = 0; i2 < u; i2++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i2);
                if (homeBottomTab != null && i == homeBottomTab.group) {
                    return i2;
                }
            }
        }
        return -1;
    }

    private int bR(String str) {
        HomeTabList homeTabList;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, m, false, 18093);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!TextUtils.isEmpty(str) && (homeTabList = this.ar) != null && homeTabList.bottom_tabs != null) {
            int u = l.u(this.ar.bottom_tabs);
            for (int i = 0; i < u; i++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i);
                if (homeBottomTab != null && com.xunmeng.pinduoduo.home.base.util.e.r(str, homeBottomTab.link)) {
                    return i;
                }
            }
        }
        return -1;
    }

    private boolean bS(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18098);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return bU(i, 0);
    }

    private boolean bT(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18100);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null && i >= 0 && i < l.u(this.ar.bottom_tabs)) {
            int i2 = ((HomeBottomTab) l.y(this.ar.bottom_tabs, i)).group;
            List<HomeBottomTab> defaultTabs = HomeDataUtil.getDefaultTabs();
            for (int i3 = 0; i3 < l.u(defaultTabs); i3++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(defaultTabs, i3);
                if (homeBottomTab != null && homeBottomTab.group == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean bU(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, m, false, 18111);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList == null || homeTabList.bottom_tabs == null || i < 0 || i >= l.u(this.ar.bottom_tabs) || ((HomeBottomTab) l.y(this.ar.bottom_tabs, i)).group != i2) {
            return false;
        }
        return true;
    }

    private String bV(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18112);
        if (c.f1422a) {
            return (String) c.b;
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null && i >= 0 && i < l.u(this.ar.bottom_tabs)) {
            return ((HomeBottomTab) l.y(this.ar.bottom_tabs, i)).link;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bW() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18158);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PddTabView pddTabView = this.J;
        return pddTabView != null && pddTabView.c();
    }

    private void bX(boolean z) {
        HomeTabList homeTabList;
        int i;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18162).f1422a && (homeTabList = this.ar) != null && homeTabList.bottom_tabs != null && (i = this.as) >= 0 && i < l.u(this.ar.bottom_tabs)) {
            Fragment bI = bI(this.as);
            if (bI instanceof BaseFragment) {
                ((BaseFragment) bI).setPopupBlock(z);
            }
        }
    }

    private void bY(HomeTabList homeTabList, HomeTabList homeTabList2) {
        if (com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, this, m, false, 18172).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.home.base.util.e.q(homeTabList, homeTabList2)) {
            this.aD.f();
        } else {
            this.aD.g("scene_home");
        }
    }

    private boolean bZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18193);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList == null || homeTabList.top_skin == null) {
            return false;
        }
        SkinConfig skinConfig = this.ar.top_skin;
        return (TextUtils.isEmpty(skinConfig.getBackgroundColorStr()) && TextUtils.isEmpty(skinConfig.getBackgroundImageUrl())) ? false : true;
    }

    private boolean ba(Intent intent) {
        boolean z;
        ForwardProps forwardProps;
        boolean z2 = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{intent}, this, m, false, 17983);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "p_direct_return", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z && intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String url = forwardProps.getUrl();
            z = (TextUtils.isEmpty(url) || !url.contains("p_direct_return=1")) ? false : false;
        }
        PLog.logI("PddHome.HomeActivity", "shouldDirectReturn=" + z, "0");
        return z;
    }

    private void bb(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 17984).f1422a) {
            return;
        }
        if (i == 1) {
            ActivityToastUtil.showActivityToast(this, ImString.getString((int) R.string.app_home_activity_enter_elder_mode));
        } else if (i == 0) {
            ActivityToastUtil.showActivityToast(this, ImString.getString((int) R.string.app_home_activity_quit_elder_mode));
        }
    }

    private JSONObject bc(Intent intent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{intent}, this, m, false, 17986);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        if (intent == null) {
            return null;
        }
        Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
        if (!(i instanceof ForwardProps)) {
            return null;
        }
        String props = ((ForwardProps) i).getProps();
        if (TextUtils.isEmpty(props)) {
            return null;
        }
        try {
            return k.a(props);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private int bd(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, m, false, 17988);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (jSONObject == null) {
            return -1;
        }
        int optInt = jSONObject.optInt("index", -1);
        if (optInt == -1) {
            return bR(jSONObject.optString("link"));
        }
        return optInt;
    }

    private void be() {
        b_1 b_1Var;
        if (!com.android.efix.d.c(new Object[0], this, m, false, 17993).f1422a && (b_1Var = this.aB) != null) {
            b_1Var.a();
        }
    }

    private void bf() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, m, false, 17994).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_setupViews_start");
        View d = com.xunmeng.pinduoduo.home.base.d.e.d(this, R.id.pdd_res_0x7f090230, -1, -1);
        StringBuilder sb = new StringBuilder();
        sb.append("setupViews preload view is null: ");
        if (d == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        PLog.logI("PddHome.HomeActivity", sb.toString(), "0");
        if (d != null && aR() && this.aM == -1) {
            com.xunmeng.pinduoduo.q.b.a().o("commonKey17", "1");
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075uz", "0");
            if (com.xunmeng.pinduoduo.app_home.a.a.a()) {
                d = new SpecialMainFrameContainerView(this);
            } else {
                d = new MainFrameContainerView(this);
            }
            com.xunmeng.pinduoduo.q.b.a().o("commonKey17", "2");
        }
        setContentView(d, new ViewGroup.LayoutParams(-1, -1));
        StatusBarHolderView statusBarHolderView = new StatusBarHolderView(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 48;
        statusBarHolderView.setId(R.id.pdd_res_0x7f090231);
        addContentView(statusBarHolderView, layoutParams);
        this.L = findViewById(R.id.pdd_res_0x7f090230);
        this.K = (FrameLayout) findViewById(R.id.pdd_res_0x7f09022c);
        this.J = (PddTabView) findViewById(R.id.pdd_res_0x7f09022f);
        this.I = findViewById(R.id.pdd_res_0x7f090231);
        if (Build.VERSION.SDK_INT >= 19) {
            this.L.setPadding(0, bk(), 0, 0);
            PLog.logI("PddHome.HomeActivity", "setupViews setPadding " + bk(), "0");
            BarUtils.s(this, false);
            aQ(this);
            bi();
        }
        PddTabView pddTabView = this.J;
        if (pddTabView != null) {
            pddTabView.a(findViewById(R.id.pdd_res_0x7f09022b));
        }
        if (Build.VERSION.SDK_INT >= 24) {
            bg();
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_setupViews_end");
    }

    private void bg() {
        View view;
        if (com.android.efix.d.c(new Object[0], this, m, false, 17998).f1422a || this.I == null) {
            return;
        }
        if (t.b(this)) {
            if (n.f8803a) {
                changeStatusBarColor(-1, true);
            } else if (bo()) {
            } else {
                if (isMatex(Build.MODEL) && (view = this.I) != null) {
                    l.T(view, 0);
                    return;
                }
                View view2 = this.I;
                if (view2 != null) {
                    l.T(view2, 8);
                }
            }
        } else if (bl()) {
            View view3 = this.I;
            if (view3 != null) {
                l.T(view3, 8);
            }
        } else {
            View view4 = this.I;
            if (view4 != null) {
                l.T(view4, 0);
            }
        }
    }

    private void bh() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18004).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().j("home_activity_visible_new");
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_visible");
        if (aR()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).postDelayed("HomeActivity#coldStartupEndReport", d.f25105a, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        }
        com.xunmeng.pinduoduo.q.b.a().s(this, "home_cold_start");
    }

    private void bi() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18008).f1422a) {
            return;
        }
        bj();
        BarUtils.e(this, 0);
        changeStatusBarColor(-1, true);
    }

    private void bj() {
        if (!com.android.efix.d.c(new Object[0], this, m, false, 18009).f1422a && Build.VERSION.SDK_INT >= 19) {
            View view = new View(this);
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, bk()));
            view.setBackgroundColor(0);
            ((ViewGroup) getWindow().getDecorView()).addView(view);
        }
    }

    private int bk() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18011);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int g = af.g(this);
        if (com.xunmeng.pinduoduo.basekit.c.e.c(this)) {
            return 0;
        }
        return g;
    }

    private boolean bl() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18012);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return bm() || bn();
        }
        return false;
    }

    private boolean bm() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18013);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Rect rect = new Rect();
        View findViewById = getWindow().findViewById(R.id.pdd_res_0x7f090230);
        if (findViewById == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075v1", "0");
            return false;
        }
        findViewById.getDrawingRect(rect);
        return l.R("huawei", Build.MANUFACTURER) && rect.height() != ScreenUtil.getDisplayHeight(this) && t.b(this);
    }

    private boolean bn() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18015);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Rect rect = new Rect();
        if (getWindow().findViewById(R.id.pdd_res_0x7f090230) != null) {
            return l.R("samsung", Build.MANUFACTURER) && rect.width() != ScreenUtil.getFullScreenWidth(this) && t.b(this);
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075v2", "0");
        return false;
    }

    private boolean bo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18016);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (RomOsUtil.d() || RomOsUtil.c()) && t.b(this) && com.xunmeng.pinduoduo.apollo.a.l().s("ab_ov_multi_window_4790", false);
    }

    private void bp() {
        Intent intent;
        Serializable i;
        Serializable i2;
        Serializable i3;
        Map<String, String> b;
        if (!com.android.efix.d.c(new Object[0], this, m, false, 18017).f1422a && (intent = getIntent()) != null) {
            PLog.logI("PddHome.HomeActivity", "action " + intent.getAction(), "0");
            PLog.logI("PddHome.HomeActivity", "getData() " + intent.getData(), "0");
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
            if (!TextUtils.isEmpty(f) && (b = r.b(f)) != null) {
                injectChannelContext(b);
            }
            if (intent.hasExtra("_x_") && (i3 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "_x_")) != null) {
                setPassThroughContext((Map) i3);
            }
            if (intent.hasExtra("_ex_") && (i2 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "_ex_")) != null) {
                setExPassThroughContext((Map) i2);
            }
            if (intent.hasExtra("_p_") && (i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "_p_")) != null) {
                setPageSourceMap(com.xunmeng.pinduoduo.aop_defensor.j.b(getIntent(), "back_index", 0), (Map) i);
            }
        }
    }

    private void bq() {
        HomeTabList homeTabList;
        boolean z;
        String str;
        HomeTabList homeTabList2;
        if (!com.android.efix.d.c(new Object[0], this, m, false, 18018).f1422a && (homeTabList = this.ar) != null && homeTabList.bottom_tabs != null && l.u(this.ar.bottom_tabs) != 0 && this.J != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075va", "0");
            int u = l.u(this.ar.bottom_tabs);
            int i = this.as;
            i = (i < 0 || i >= u) ? 0 : 0;
            com.xunmeng.pinduoduo.q.b.a().l("home_setup_tabs_start");
            PddTabView pddTabView = this.J;
            if (pddTabView != null && (homeTabList2 = this.ar) != null) {
                br(pddTabView, homeTabList2, i);
            }
            com.xunmeng.pinduoduo.q.b.a().l("home_setup_tabs_end");
            JSONObject bc = bc(getIntent());
            int bd = bd(bc);
            if (bd >= 0) {
                RouterService routerService = RouterService.getInstance();
                if (bc != null) {
                    str = bc.optString("link");
                } else {
                    str = com.pushsdk.a.d;
                }
                z = bt(bd, false, routerService.url2ForwardProps(str));
            } else {
                z = false;
            }
            if (!z && getIntent() != null && getIntent().hasExtra("back_index")) {
                z = bs(com.xunmeng.pinduoduo.aop_defensor.j.b(getIntent(), "back_index", 0), false);
            } else if (!z && bc != null && bc.optInt("newpage_on_demand", -1) == 1) {
                String optString = bc.optString("link");
                if (!TextUtils.isEmpty(optString)) {
                    RouterService.getInstance().go(this, optString, null);
                }
            }
            if (!z) {
                bw(i);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vB", "0");
        }
    }

    private void br(PddTabView pddTabView, HomeTabList homeTabList, int i) {
        if (com.android.efix.d.c(new Object[]{pddTabView, homeTabList, new Integer(i)}, this, m, false, 18022).f1422a) {
            return;
        }
        if (HomeActivityUtil.isDifferentBottomTabs(homeTabList.bottom_tabs, pddTabView.getTabs())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vC", "0");
            pddTabView.a(homeTabList, i);
            if (aR()) {
                com.xunmeng.pinduoduo.home.base.util.b.b("not_default_bottom_tabs", null);
            }
        } else {
            pddTabView.b();
        }
        pddTabView.setOnTabChangeListener(this);
    }

    private boolean bs(int i, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18024);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return bt(i, z, null);
    }

    private boolean bt(int i, boolean z, ForwardProps forwardProps) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), forwardProps}, this, m, false, 18026);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        showKeyboard(false);
        HomeTabList homeTabList = this.ar;
        if (homeTabList == null || homeTabList.bottom_tabs == null || i < 0 || i >= l.u(this.ar.bottom_tabs)) {
            return false;
        }
        if (z && bG(i)) {
            bH(i);
            PddTabView pddTabView = this.J;
            if (pddTabView != null) {
                pddTabView.a(i);
            }
        } else {
            by(i, forwardProps, z);
            bu();
        }
        return true;
    }

    private void bu() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18028).f1422a) {
            return;
        }
        Fragment bI = bI(this.as);
        if (bI instanceof com.xunmeng.pinduoduo.base.a.a) {
            bI.setUserVisibleHint(true);
        }
        int i = this.as;
        int i2 = this.ax;
        if (i != i2) {
            Fragment bI2 = bI(i2);
            if (bI2 instanceof com.xunmeng.pinduoduo.base.a.a) {
                bI2.setUserVisibleHint(false);
            }
        }
        bv(bI);
    }

    private void bv(Fragment fragment) {
        if (com.android.efix.d.c(new Object[]{fragment}, this, m, false, 18030).f1422a) {
            return;
        }
        PLog.logI("PddHome.HomeActivity", "onBottomTabSelected(), tab_tap,  curIndex = " + this.as, "0");
        if (fragment != null && fragment.isResumed() && (fragment instanceof p)) {
            ((p) fragment).cE();
        }
    }

    private void bw(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18032).f1422a) {
            return;
        }
        bx(i, null);
    }

    private void bx(int i, ForwardProps forwardProps) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), forwardProps}, this, m, false, 18033).f1422a) {
            return;
        }
        by(i, forwardProps, false);
    }

    private void bz(Fragment fragment, ForwardProps forwardProps, boolean z) {
        ForwardProps forwardProps2;
        boolean z2;
        boolean z3;
        String str;
        boolean z4 = false;
        if (com.android.efix.d.c(new Object[]{fragment, forwardProps, new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18043).f1422a || fragment == null) {
            return;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            bA(fragment, forwardProps);
            return;
        }
        if (arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps2 = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String url = forwardProps2.getUrl();
            if (forwardProps != null && !forwardProps.equals(forwardProps2)) {
                forwardProps2 = HomeActivityUtil.mergeForwardProps(forwardProps2, forwardProps);
                if (forwardProps2 != null) {
                    url = forwardProps2.getUrl();
                }
                z2 = true;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
            }
            boolean z5 = fragment instanceof com.xunmeng.pinduoduo.base.a.a;
            if (z5 && !TextUtils.isEmpty(url)) {
                if (!url.contains("pr_page_scene")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(url);
                    if (url.contains("?")) {
                        str = "&pr_page_scene=tab";
                    } else {
                        str = "?pr_page_scene=tab";
                    }
                    sb.append(str);
                    url = sb.toString();
                    if (forwardProps2 != null) {
                        forwardProps2.setUrl(url);
                    }
                } else if (url.contains("pr_page_scene") && !url.contains("pr_page_scene=tab")) {
                    url = String.valueOf(HomeActivityUtil.replaceUriParameter(com.xunmeng.pinduoduo.aop_defensor.r.a(url), "pr_page_scene", "tab"));
                    if (forwardProps2 != null) {
                        forwardProps2.setUrl(url);
                    }
                }
                z2 = true;
            }
            if (z2) {
                arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps2);
                bA(fragment, forwardProps2);
                z4 = true;
            }
            if (z5 && !z && z3) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075wX", "0");
                Page c = ((com.xunmeng.pinduoduo.base.a.a) fragment).c();
                com.android.uno_api.c b = com.android.uno_api.e.a().b();
                if (b != null && !TextUtils.isEmpty(url)) {
                    b.loadUrl(c, url);
                }
            }
        }
        if (!z4) {
            bA(fragment, forwardProps);
        }
    }

    private void cb(int i) {
        SkinConfig skinConfig;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18195).f1422a && d(cc(i))) {
            this.aE = 1;
            HomeTabList homeTabList = this.ar;
            if (homeTabList != null) {
                skinConfig = homeTabList.top_skin;
            } else {
                skinConfig = null;
            }
            if (skinConfig != null) {
                this.aE = skinConfig.getStatusBarIconMode();
            }
        }
    }

    private String cc(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18197);
        if (c.f1422a) {
            return (String) c.b;
        }
        Fragment bI = bI(i);
        if (bI instanceof com.xunmeng.pinduoduo.home.base.skin.c) {
            return ((com.xunmeng.pinduoduo.home.base.skin.c) bI).getSceneName();
        }
        return "scene_unspecified";
    }

    private void cd(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18201).f1422a) {
            return;
        }
        if (this.L == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075zT", "0");
            return;
        }
        String cc2 = cc(i);
        if (!TextUtils.isEmpty(cc2)) {
            if (d(cc2)) {
                if (l.R(cc2, "scene_home")) {
                    ce();
                    return;
                } else if (this.ar != null) {
                    SkinUtil.applyOtherTabTopBackground(this.L, this.ar.top_skin, -1);
                    return;
                } else {
                    return;
                }
            }
            SkinUtil.applyBackground(this.L, null, -1);
            return;
        }
        SkinUtil.applyBackground(this.L, null, -1);
    }

    private void ce() {
        if (!com.android.efix.d.c(new Object[0], this, m, false, 18204).f1422a && this.ar != null) {
            SkinUtil.applyHomeTopBackground(this.L, this.ar.top_skin, -1, cf());
        }
    }

    private int cf() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18207);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        float f = 0.0f;
        if (Build.VERSION.SDK_INT >= 19) {
            f = 0.0f + bk();
        }
        return (int) Math.ceil(f + getResources().getDimension(R.dimen.pdd_res_0x7f0800db) + getResources().getDimension(R.dimen.pdd_res_0x7f0800fe) + 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cg(String str, boolean z) {
        PddTabView pddTabView;
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18211).f1422a && cn(str, this.as) && (pddTabView = this.J) != null) {
            pddTabView.a(this.ar, !z ? 1 : 0);
        }
    }

    private void ch(int i) {
        FrameLayout frameLayout;
        RelativeLayout.LayoutParams layoutParams;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18213).f1422a && (frameLayout = this.K) != null && (layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams()) != null && layoutParams.bottomMargin != i) {
            PLog.logI("PddHome.HomeActivity", "setContainerMarginBottomPx, bottomMargin = " + i, "0");
            layoutParams.bottomMargin = i;
            this.K.setLayoutParams(layoutParams);
        }
    }

    private void ci() {
        PddTabView pddTabView;
        if (!com.android.efix.d.c(new Object[0], this, m, false, 18215).f1422a && (pddTabView = this.J) != null) {
            pddTabView.a(0L, (ICommonCallBack) null, (com.xunmeng.pinduoduo.home.api.c) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cj(String str, long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), iCommonCallBack, cVar}, this, m, false, 18217).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.home.base.util.e.r(str, bV(this.as))) {
            if (iCommonCallBack != null) {
                try {
                    iCommonCallBack.invoke(62001, new JSONObject().put("reason", "tabLink does not match the current tab"));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        } else if (!cm(str, bI(this.as))) {
            if (iCommonCallBack != null) {
                try {
                    iCommonCallBack.invoke(60000, new JSONObject().put("reason", "tab can not control TabBar"));
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        } else {
            PddTabView pddTabView = this.J;
            if (pddTabView != null) {
                pddTabView.a(j, iCommonCallBack, cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ck(String str, long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), iCommonCallBack, cVar}, this, m, false, 18221).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.home.base.util.e.r(str, bV(this.as))) {
            if (iCommonCallBack != null) {
                try {
                    iCommonCallBack.invoke(62001, new JSONObject().put("reason", "tabLink does not match the current tab"));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        } else if (!cm(str, bI(this.as))) {
            if (iCommonCallBack != null) {
                try {
                    iCommonCallBack.invoke(60000, new JSONObject().put("reason", "tab can not control TabBar"));
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        } else {
            PddTabView pddTabView = this.J;
            if (pddTabView != null) {
                pddTabView.b(j, iCommonCallBack, cVar);
            }
        }
    }

    private Map<String, String> cl(PageStack pageStack, ForwardProps forwardProps) {
        Map<String, String> b;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{pageStack, forwardProps}, this, m, false, 18226);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (pageStack != null) {
            String pageSn = pageStack.getPageSn();
            String pageId = pageStack.getPageId();
            if (!TextUtils.isEmpty(pageSn)) {
                l.I(hashMap, "page_sn", pageSn);
            }
            if (!TextUtils.isEmpty(pageId)) {
                l.I(hashMap, "page_id", pageId);
            }
        }
        if (forwardProps != null) {
            String url = forwardProps.getUrl();
            if (!TextUtils.isEmpty(url) && (b = r.b(url)) != null) {
                hashMap.putAll(b);
            }
        }
        return hashMap;
    }

    private boolean cm(String str, Fragment fragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, fragment}, this, m, false, 18231);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PLog.logI("PddHome.HomeActivity", "canControlTab tabLink = " + str, "0");
        if (!(fragment instanceof com.xunmeng.pinduoduo.home.api.a) || !((com.xunmeng.pinduoduo.home.api.a) fragment).ab() || !com.xunmeng.pinduoduo.home.base.util.e.r("pdd_live_tab_list.html", str)) {
            return false;
        }
        return true;
    }

    private boolean cn(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, m, false, 18234);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PLog.logI("PddHome.HomeActivity", "canChangeBottomSkin tabLink = " + str, "0");
        if (!(bI(i) instanceof com.xunmeng.pinduoduo.home.api.a) || !com.xunmeng.pinduoduo.home.base.util.e.r(bV(i), str) || !com.xunmeng.pinduoduo.home.base.util.e.r("pdd_live_tab_list.html", str)) {
            return false;
        }
        return true;
    }

    private boolean co(Fragment fragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment}, this, m, false, 18238);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !(fragment instanceof com.xunmeng.pinduoduo.home.api.a) || ((com.xunmeng.pinduoduo.home.api.a) fragment).ak();
    }

    @Override // com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.a_1
    public void a(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18055).f1422a) {
            return;
        }
        if (i != this.as) {
            bs(i, true);
            if (bS(i) && com.xunmeng.pinduoduo.home.base.util.a.e()) {
                be();
                return;
            }
            return;
        }
        bL(bI(i));
    }

    @Override // com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.a_1
    public void b(int i) {
        HomeTabList homeTabList;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18057).f1422a || i != this.as) {
            return;
        }
        Fragment bI = bI(i);
        boolean z = bI instanceof com.xunmeng.pinduoduo.widget.l;
        if ((z || (bI instanceof p)) && bI.isResumed() && (homeTabList = this.ar) != null && homeTabList.bottom_tabs != null && i >= 0 && i <= l.u(this.ar.bottom_tabs) && l.y(this.ar.bottom_tabs, i) != null) {
            if (z) {
                ((com.xunmeng.pinduoduo.widget.l) bI).C();
            }
            if (bI instanceof p) {
                ((p) bI).U();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.aimi.android.hybrid.action.IAMNavigator
    public void backToHome(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18061).f1422a) {
            return;
        }
        bs(i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r8, "scene_unspecified") != false) goto L18;
     */
    @Override // com.xunmeng.pinduoduo.home.base.skin.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.home.base.entity.HomeTabList c(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r8
            com.android.efix.a r3 = com.xunmeng.pinduoduo.ui.activity.HomeActivity.m
            r4 = 18177(0x4701, float:2.5471E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r3, r2, r4)
            boolean r3 = r1.f1422a
            if (r3 == 0) goto L17
            java.lang.Object r8 = r1.b
            com.xunmeng.pinduoduo.home.base.entity.HomeTabList r8 = (com.xunmeng.pinduoduo.home.base.entity.HomeTabList) r8
            return r8
        L17:
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            r3 = 0
            if (r1 == 0) goto L1f
            return r3
        L1f:
            r1 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r8)
            r5 = -1941598204(0xffffffff8c459004, float:-1.5219666E-31)
            r6 = 2
            if (r4 == r5) goto L49
            r2 = -1830934252(0xffffffff92de2914, float:-1.4020296E-27)
            if (r4 == r2) goto L3f
            r2 = 2080246962(0x7bfe0cb2, float:2.6382018E36)
            if (r4 == r2) goto L35
            goto L52
        L35:
            java.lang.String r2 = "scene_home"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r2)
            if (r8 == 0) goto L52
            r2 = 1
            goto L53
        L3f:
            java.lang.String r2 = "scene_bottom_tab"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r2)
            if (r8 == 0) goto L52
            r2 = 2
            goto L53
        L49:
            java.lang.String r4 = "scene_unspecified"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r4)
            if (r8 == 0) goto L52
            goto L53
        L52:
            r2 = -1
        L53:
            if (r2 == 0) goto L65
            if (r2 == r0) goto L62
            if (r2 == r6) goto L62
            boolean r8 = r7.ca()
            if (r8 == 0) goto L61
            com.xunmeng.pinduoduo.home.base.entity.HomeTabList r3 = r7.ar
        L61:
            return r3
        L62:
            com.xunmeng.pinduoduo.home.base.entity.HomeTabList r8 = r7.ar
            return r8
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ui.activity.HomeActivity.c(java.lang.String):com.xunmeng.pinduoduo.home.base.entity.HomeTabList");
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void changeStatusBarColor(int i, boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18006).f1422a && Build.VERSION.SDK_INT >= 19) {
            BarUtils.t(this, z);
            View view = this.I;
            if (view != null) {
                view.setBackgroundColor(i);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity
    public Fragment currentFragment() {
        Fragment bI;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18062);
        if (c.f1422a) {
            return (Fragment) c.b;
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null) {
            int i = this.as;
            if (i >= 0 && i < l.u(this.ar.bottom_tabs) && (bI = bI(this.as)) != null) {
                return bI;
            }
            return super.currentFragment();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.d
    public boolean d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, m, false, 18190);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char c2 = 65535;
        int i = l.i(str);
        if (i != -1941598204) {
            if (i == 2080246962 && l.R(str, "scene_home")) {
                c2 = 1;
            }
        } else if (l.R(str, "scene_unspecified")) {
            c2 = 0;
        }
        if (c2 == 0) {
            return false;
        }
        if (c2 != 1) {
            return bZ() && ca();
        }
        return bZ();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, m, false, 18240);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.app_home.a.a.a() && motionEvent.getAction() == 0) {
            PLog.logI("PddHome.HomeActivity", "detect dispatchTouchEvent, ev =" + motionEvent.toString(), "0");
        }
        if (this.aN != null && motionEvent.getAction() == 0 && this.as == 0) {
            this.aN.b(motionEvent, this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.d
    public void e(String str, com.xunmeng.pinduoduo.home.base.skin.c cVar) {
        if (com.android.efix.d.c(new Object[]{str, cVar}, this, m, false, 18182).f1422a) {
            return;
        }
        this.aD.c(str, cVar);
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.d
    public void f(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, m, false, 18185).f1422a) {
            return;
        }
        this.aD.d(str);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18225).f1422a) {
            return;
        }
        super.finish();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075At", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public int getBottomBarActualHeightInPx() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18141);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        PddTabView pddTabView = this.J;
        if (pddTabView == null || pddTabView.getVisibility() == 8) {
            return 0;
        }
        return this.J.getPddTabViewBgHeight();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public int getBottomBarHeight() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18114);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        PddTabView pddTabView = this.J;
        if (pddTabView == null || pddTabView.getVisibility() == 8) {
            return 0;
        }
        return ScreenUtil.px2dip(this.J.getHeight());
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18088);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return getExPassThroughContext(this.as);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18077);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.H.get(i);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18082);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return getPassThroughContext(this.as);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18073);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.G.get(i);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public boolean isBottomBarHidden() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18145);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !bW();
    }

    public void o() {
        int i;
        int i2;
        Fragment findFragmentByTag;
        IHomeCallback iHomeCallback;
        if (com.android.efix.d.c(new Object[0], this, m, false, 17970).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ug", "0");
        if (!x.a(this)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075uh", "0");
            return;
        }
        HomeTabList homeTabList = HomeDataManager.getHomeTabList();
        if (homeTabList == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075ui", "0");
            return;
        }
        aV(homeTabList);
        HomeTabList homeTabList2 = this.ar;
        this.ar = homeTabList;
        boolean l = com.xunmeng.pinduoduo.home.base.util.e.l(homeTabList2, homeTabList);
        if (com.xunmeng.pinduoduo.home.base.util.e.m(homeTabList2, homeTabList) && (iHomeCallback = this.aG) != null) {
            iHomeCallback.onBottomTabGroupChanged();
        }
        PLog.logI("PddHome.HomeActivity", "updateData tab_changed=" + l, "0");
        if (l) {
            MessageCenter.getInstance().send(new Message0("msg_home_bottom_tabs_changed"));
            if (this.as >= 0 && homeTabList2 != null && homeTabList2.bottom_tabs != null && homeTabList.bottom_tabs != null) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(homeTabList2.bottom_tabs, this.as);
                int u = l.u(homeTabList.bottom_tabs);
                i2 = 0;
                while (i2 < u) {
                    if (com.xunmeng.pinduoduo.home.base.util.e.c(homeBottomTab, (HomeBottomTab) l.y(homeTabList.bottom_tabs, i2))) {
                        break;
                    }
                    i2++;
                }
            }
            i2 = -1;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
            if (homeTabList2 != null && homeTabList2.bottom_tabs != null && homeTabList.bottom_tabs != null) {
                Iterator V = l.V(homeTabList2.bottom_tabs);
                while (V.hasNext()) {
                    HomeBottomTab homeBottomTab2 = (HomeBottomTab) V.next();
                    if (!com.xunmeng.pinduoduo.home.base.util.e.b(homeTabList.bottom_tabs, homeBottomTab2) && (findFragmentByTag = supportFragmentManager.findFragmentByTag(bJ(homeBottomTab2))) != null) {
                        beginTransaction.remove(findFragmentByTag);
                    }
                }
            }
            beginTransaction.commitAllowingStateLoss();
            if (i2 == -1) {
                this.ax = -2;
                this.as = -1;
                bw(0);
                i = 0;
            } else {
                if (i2 != this.as) {
                    bw(i2);
                }
                i = i2;
            }
        } else {
            i = -1;
        }
        PddTabView pddTabView = this.J;
        if (pddTabView != null) {
            pddTabView.a(homeTabList2, homeTabList, l, i, co(bI(this.as)));
        }
        cb(this.as);
        cd(this.as);
        bC(this.as);
        bY(homeTabList2, homeTabList);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18053).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075yZ", "0");
        if (this.aL) {
            com.xunmeng.pinduoduo.home.base.util.b.b("home_return_directly", null);
            super.onBackPressed();
            if (!com.xunmeng.pinduoduo.util.a.f().k(this)) {
                moveTaskToBack(true);
                return;
            }
            return;
        }
        if (this.aO == null) {
            this.aO = new com.xunmeng.pinduoduo.ui_home_activity.a.a();
        }
        Fragment bI = bI(this.as);
        String bV = bV(this.as);
        if (bI instanceof BaseFragment) {
            BaseFragment baseFragment = (BaseFragment) bI;
            if (baseFragment.checkLeavePopup()) {
                this.aO.a(bV);
                return;
            } else if (baseFragment.onBackPressed()) {
                this.aO.a(bV);
                return;
            }
        }
        this.aO.b();
        if (this.as != bO()) {
            if (com.xunmeng.pinduoduo.home.base.util.a.i()) {
                bK();
            } else {
                bs(bO(), false);
            }
        } else if (System.currentTimeMillis() - this.az > 2000) {
            ActivityToastUtil.showActivityToast(this, ImString.getString((int) R.string.app_home_activity_back_again_exit));
            this.az = System.currentTimeMillis();
            bX(true);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).removeCallbacks(this.aP);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).postDelayed("HomeActivity#onBackPressed", this.aP, 2000L);
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_not_finish_home_4300", false) && !isMatexMulti()) {
            if (bI instanceof com.xunmeng.pinduoduo.home.base.interfaces.b) {
                ((com.xunmeng.pinduoduo.home.base.interfaces.b) bI).c();
            }
            closeOpenJumpWindow();
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_EXIT));
            AppInitialization.c();
            super.onBackPressed();
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            com.xunmeng.pinduoduo.sa.aop.b.a(this, intent, "com.xunmeng.pinduoduo.ui.activity.HomeActivity#onBackPressed");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, m, false, 18000).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        if (Build.VERSION.SDK_INT >= 24 && this.I != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).postDelayed("HomeActivity#onConfigurationChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.ui.activity.c

                /* renamed from: a  reason: collision with root package name */
                private final HomeActivity f25104a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25104a.x();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25104a = this;
                }
            }, 500L);
        }
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        if (com.android.efix.d.c(new Object[]{bundle}, this, m, false, 17962).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sI", "0");
        aI++;
        com.xunmeng.pinduoduo.q.b.a().h("home_activity_create_start", SystemClock.elapsedRealtime());
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_parent_create_end");
        try {
            Intent intent = getIntent();
            if (bundle != null) {
                setIntent(new Intent());
                this.as = bundle.getInt("key_saved_current_index");
                this.ax = bundle.getInt("key_saved_pre_index");
                this.ay = bundle.getString("key_saved_last_fragment_tag");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075sR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.ax), Integer.valueOf(this.as), this.ay);
            }
            this.aD.b(this);
            aU(intent);
            registerEvent(bP());
            aT();
            this.aA = isSuitForDarkMode();
            bf();
            bp();
            bM();
            IHomeCallback iHomeCallback = this.aG;
            if (iHomeCallback != null) {
                iHomeCallback.onCreate();
            }
            this.aH = new com.xunmeng.pinduoduo.ui_home_activity.b.a(this);
            aW(intent);
            aS();
            if (aR()) {
                if (com.xunmeng.pinduoduo.util_home_activity.c.b()) {
                    FpsCanary.getInstance().start("cold_start", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, true, getLifecycle());
                }
                com.xunmeng.pinduoduo.app_default_home.d.a a2 = com.xunmeng.pinduoduo.app_default_home.d.a.a();
                if (!HomeActivityUtil.isInMagicWindow(this)) {
                    str = "0";
                } else {
                    str = "1";
                }
                a2.d("in_magin_window", str);
            }
            com.xunmeng.pinduoduo.home.base.d.e.h();
            com.xunmeng.pinduoduo.q.b.a().l("home_activity_create_end");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075tm", "0");
            com.xunmeng.pdd_av_foundation.a.a.c();
        } catch (Throwable th) {
            PLog.logW("PddHome.HomeActivity", Log.getStackTraceString(th), "0");
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18059).f1422a) {
            return;
        }
        this.aC.c();
        IHomeCallback iHomeCallback = this.aG;
        if (iHomeCallback != null) {
            iHomeCallback.onDestory();
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            com.xunmeng.pinduoduo.app_default_home.e.k.a().c();
        }
        this.aD.e();
        b_1 b_1Var = this.aB;
        if (b_1Var != null) {
            b_1Var.d();
        }
        IHome.d.f16338a.reset();
        com.xunmeng.pinduoduo.app_default_home.c.a.a().f();
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (com.android.efix.d.c(new Object[]{intent}, this, m, false, 17973).f1422a) {
            return;
        }
        super.onNewIntent(intent);
        setIntent(intent);
        JSONObject bc = bc(intent);
        aY(intent, bc);
        if (!com.xunmeng.pinduoduo.home.base.util.a.g()) {
            aZ(intent, bc);
        }
        aX(intent, bc);
        this.aL = ba(intent);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 17991).f1422a) {
            return;
        }
        super.onPause();
        bX(false);
        if (this.Q != null && com.xunmeng.pinduoduo.util_home_activity.b.b()) {
            com.xunmeng.pinduoduo.api_router.a.a.a().g(this.Q);
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).removeCallbacks(this.aP);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        char c;
        PddTabView pddTabView;
        if (!com.android.efix.d.c(new Object[]{message0}, this, m, false, 17959).f1422a && !TextUtils.isEmpty(message0.name) && !com.xunmeng.pinduoduo.util.a.d(this)) {
            String str = message0.name;
            switch (l.i(str)) {
                case -1443605460:
                    if (l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1423241622:
                    if (l.R(str, BotMessageConstants.HOME_PAGE_SWITCH_TAG)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 160344426:
                    if (l.R(str, "key_homepage_refresh")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 299485106:
                    if (l.R(str, BotMessageConstants.APP_RETURN_FROM_BACKGROUND)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 997811965:
                    if (l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4) {
                                long currentTimeMillis = System.currentTimeMillis() - com.xunmeng.pinduoduo.app_default_home.request.h.a().getLastRequestTime();
                                if (currentTimeMillis > 5000) {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075sa", "0");
                                    b_1 b_1Var = this.aB;
                                    if (b_1Var != null) {
                                        b_1Var.a(requestTag(), 12);
                                        return;
                                    }
                                    return;
                                }
                                com.xunmeng.pinduoduo.app_default_home.util.d.g("receive_homepage_refresh_too_frequent", String.valueOf(currentTimeMillis));
                                return;
                            }
                            return;
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        long d = com.xunmeng.pinduoduo.aop_defensor.h.d(com.xunmeng.pinduoduo.apollo.a.l().y("home.min_refresh_interval", "1800000"));
                        if (d > 0 && currentTimeMillis2 - com.xunmeng.pinduoduo.app_default_home.request.h.a().getLastRequestTime() > d) {
                            PLog.logI("PddHome.HomeActivity", "refresh after return from bg, refresh HomeHeader interval = " + d, "0");
                            b_1 b_1Var2 = this.aB;
                            if (b_1Var2 != null) {
                                b_1Var2.a(requestTag(), 12);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (message0.payload.optBoolean("available") && (pddTabView = this.J) != null) {
                        pddTabView.b();
                        return;
                    } else {
                        return;
                    }
                }
                if (message0.payload.optInt("what") == 1007 && com.aimi.android.common.auth.b.K()) {
                    bs(bQ(3), false);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075s3", "0");
                bC(this.as);
                b_1 b_1Var3 = this.aB;
                if (b_1Var3 != null) {
                    b_1Var3.a(requestTag(), 11);
                    return;
                }
                return;
            }
            String optString = message0.payload.optString("page");
            if (TextUtils.isEmpty(optString) || l.R("home", optString)) {
                int optInt = message0.payload.optInt("group", -1);
                String optString2 = message0.payload.optString("link");
                int bQ = bQ(optInt);
                if (bQ == -1) {
                    bQ = message0.payload.optInt("index", -1);
                }
                if (bQ >= 0) {
                    bs(bQ, false);
                } else if (!TextUtils.isEmpty(optString2)) {
                    RouterService.getInstance().go(this, optString2, null);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 17990).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_resume_start");
        super.onResume();
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_parent_resume_end");
        be();
        if (this.aJ > 1 && com.xunmeng.pinduoduo.util_home_activity.b.b()) {
            com.xunmeng.pinduoduo.api_router.a.a.a().f(this.Q);
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_resume_end");
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        int i;
        if (com.android.efix.d.c(new Object[]{bundle}, this, m, false, 18060).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        bundle.putInt("key_saved_current_index", this.as);
        bundle.putInt("key_saved_pre_index", this.ax);
        if (this.ar != null && com.xunmeng.pinduoduo.util_home_activity.c.g() && this.ar.bottom_tabs != null && (i = this.as) >= 0 && i < l.u(this.ar.bottom_tabs) && this.as != bO()) {
            String bJ = bJ((HomeBottomTab) l.y(this.ar.bottom_tabs, this.as));
            bundle.putString("key_saved_last_fragment_tag", bJ);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075zs\u0005\u0007%s", "0", bJ);
        }
        if (com.xunmeng.pinduoduo.util_home_activity.c.e()) {
            com.xunmeng.pinduoduo.util_home_activity.a.a(bundle);
            com.xunmeng.pinduoduo.util_home_activity.a.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, m, false, 18064).f1422a) {
            return;
        }
        this.aJ++;
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_onStart_start");
        super.onStart();
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_parent_onStart_end");
        if (this.aJ == 1) {
            i = 2;
        } else if (this.aF) {
            i = 4;
        } else {
            i = 3;
        }
        IHome.d.f16338a.onStart(i);
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_onStart_callback_end");
        com.xunmeng.pinduoduo.ui_home_activity.b.a aVar = this.aH;
        if (aVar != null) {
            aVar.a(true);
        }
        if (!cm(bV(this.as), bI(this.as))) {
            PddTabView pddTabView = this.J;
            if (pddTabView == null || !pddTabView.c()) {
                com.xunmeng.pinduoduo.home.base.util.b.b("bottom_tab_hidden", "curIndex = " + this.as);
            }
            ci();
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_activity_onStart_end");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075zN", "0");
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18209).f1422a) {
            return;
        }
        super.onStop();
        this.aF = !com.xunmeng.pinduoduo.util.a.f().l(this);
        com.xunmeng.pinduoduo.ui_home_activity.b.a aVar = this.aH;
        if (aVar != null) {
            aVar.a(false);
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            com.xunmeng.pinduoduo.app_default_home.e.a.b().f();
        }
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, m, false, 18160);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18228).f1422a) {
            return;
        }
        super.onUserInteraction();
        if (com.xunmeng.pinduoduo.app_default_home.e.a.b().g()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Az", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("detect_touch_on_snapshot");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, m, false, 18002).f1422a) {
            return;
        }
        if (z) {
            PLog.logI("PddHome.HomeActivity", "ActivityManager HomeActivity onWindowFocusChanged activity create times: " + aI, "0");
            bh();
            if (this.aN == null && com.xunmeng.pinduoduo.util_home_activity.b.d()) {
                this.aN = new com.xunmeng.pinduoduo.util_home_activity.d();
            }
        }
        super.onWindowFocusChanged(z);
        if (!this.aK && z) {
            this.aK = true;
            u();
        }
        if (z) {
            com.xunmeng.pinduoduo.au.b.c(aR());
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            com.xunmeng.pinduoduo.app_default_home.e.k.a().e(cf());
            com.xunmeng.pinduoduo.app_default_home.e.k.a().b("pddTabView", this.J);
        }
    }

    public void r(int i, IHomeBiz.a.C0678a c0678a) {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), c0678a}, this, m, false, 18066).f1422a && this.J != null && c0678a != null) {
            int bQ = bQ(i);
            if ((c0678a.f16352a && c0678a.c && bQ == this.as) ? true : true) {
                this.J.a(bQ, c0678a);
                bN(i, c0678a.d());
            }
        }
    }

    public int[] s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, m, false, 18068);
        if (c.f1422a) {
            return (int[]) c.b;
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null) {
            int[] iArr = new int[l.u(this.ar.bottom_tabs)];
            for (int i = 0; i < l.u(this.ar.bottom_tabs); i++) {
                if (l.y(this.ar.bottom_tabs, i) == null) {
                    PLog.logE("PddHome.HomeActivity", "getBottomTabs() homeTabList.bottom_tabs.get(i) == null, i = " + i, "0");
                } else {
                    iArr[i] = ((HomeBottomTab) l.y(this.ar.bottom_tabs, i)).group;
                }
            }
            return iArr;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public void setExPassThroughContext(Map<String, String> map) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{map}, this, m, false, 18090).f1422a) {
            return;
        }
        int i2 = this.as;
        if (i2 >= 0) {
            i = i2;
        }
        Map<String, String> map2 = this.H.get(i);
        if (map2 == null) {
            map2 = new HashMap<>(4);
            this.H.put(i, map2);
        } else {
            map2.clear();
        }
        if (map != null) {
            map2.putAll(map);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public void setPassThroughContext(Map<String, String> map) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{map}, this, m, false, 18086).f1422a) {
            return;
        }
        int i2 = this.as;
        if (i2 >= 0) {
            i = i2;
        }
        Map<String, String> map2 = this.G.get(i);
        if (map2 == null) {
            map2 = new HashMap<>(4);
            this.G.put(i, map2);
        } else {
            map2.clear();
        }
        if (map != null) {
            map2.putAll(map);
        }
    }

    public HomeBottomTab t(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, m, false, 18096);
        if (c.f1422a) {
            return (HomeBottomTab) c.b;
        }
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.bottom_tabs != null) {
            int u = l.u(this.ar.bottom_tabs);
            for (int i2 = 0; i2 < u; i2++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.ar.bottom_tabs, i2);
                if (homeBottomTab != null && i == homeBottomTab.group) {
                    return homeBottomTab;
                }
            }
            return null;
        }
        return null;
    }

    public void u() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18165).f1422a) {
            return;
        }
        if (aR()) {
            com.xunmeng.pinduoduo.home.base.f.a.b().d();
        }
        PddTabView pddTabView = this.J;
        if (pddTabView != null) {
            pddTabView.d();
        }
        MessageCenter.getInstance().send(new Message0("msg_home_page_ready"));
        b_1 b_1Var = this.aB;
        if (b_1Var != null) {
            b_1Var.a(requestTag(), 10);
        }
        if (com.xunmeng.pinduoduo.util_home_activity.c.a()) {
            com.xunmeng.pinduoduo.home_activity.a.a.g().h();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void unRegisterReceiver() {
        if (com.android.efix.d.c(new Object[0], this, m, false, 18063).f1422a) {
            return;
        }
        super.unRegisterReceiver();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v() {
        bX(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements IHome.c, IHomeBiz.a, IHomeBiz.b {
        public static com.android.efix.a g;
        WeakReference<HomeActivity> h;

        @Override // com.xunmeng.pinduoduo.home.api.IHome.c
        public void a(String str, boolean z) {
            HomeActivity homeActivity;
            if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 17936).f1422a && (homeActivity = this.h.get()) != null) {
                homeActivity.cg(str, z);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz.a
        public void b(int i, IHomeBiz.a.C0678a c0678a) {
            HomeActivity homeActivity;
            if (!com.android.efix.d.c(new Object[]{new Integer(i), c0678a}, this, g, false, 17929).f1422a && (homeActivity = this.h.get()) != null) {
                homeActivity.r(i, c0678a);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz.b
        public int[] c() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 17930);
            if (c.f1422a) {
                return (int[]) c.b;
            }
            HomeActivity homeActivity = this.h.get();
            if (homeActivity != null) {
                return homeActivity.s();
            }
            return null;
        }

        @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz.b
        public void d(String str, long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
            HomeActivity homeActivity;
            if (!com.android.efix.d.c(new Object[]{str, new Long(j), iCommonCallBack, cVar}, this, g, false, 17933).f1422a && (homeActivity = this.h.get()) != null) {
                homeActivity.cj(str, j, iCommonCallBack, cVar);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz.b
        public void e(String str, long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
            HomeActivity homeActivity;
            if (!com.android.efix.d.c(new Object[]{str, new Long(j), iCommonCallBack, cVar}, this, g, false, 17934).f1422a && (homeActivity = this.h.get()) != null) {
                homeActivity.ck(str, j, iCommonCallBack, cVar);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz.b
        public boolean f() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 17935);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            HomeActivity homeActivity = this.h.get();
            if (homeActivity != null) {
                return homeActivity.bW();
            }
            return false;
        }

        a(HomeActivity homeActivity) {
            this.h = new WeakReference<>(homeActivity);
        }
    }

    private boolean aR() {
        if (aI == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void by(int r21, com.aimi.android.common.entity.ForwardProps r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ui.activity.HomeActivity.by(int, com.aimi.android.common.entity.ForwardProps, boolean):void");
    }

    private boolean ca() {
        HomeTabList homeTabList = this.ar;
        if (homeTabList != null && homeTabList.skin_apply_mode == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z() {
        b_1 b_1Var = this.aB;
        if (b_1Var != null) {
            b_1Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w() {
        if (!com.xunmeng.pinduoduo.app_default_home.d.a.a().f()) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_render_timeout", "1");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x() {
        bg();
        cb(this.as);
        cd(this.as);
        bC(this.as);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y() {
        if (isFinishing()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075B3", "0");
        com.xunmeng.pinduoduo.app_default_home.c.a.a().c(new a.InterfaceC0396a(this) { // from class: com.xunmeng.pinduoduo.ui.activity.e
            private final HomeActivity b;

            @Override // com.xunmeng.pinduoduo.app_default_home.c.a.InterfaceC0396a
            public void a() {
                this.b.z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.fastjs.utils.k.c(this);
    }

    private String bJ(HomeBottomTab homeBottomTab) {
        return homeBottomTab.link;
    }

    public int q() {
        return this.as;
    }
}
