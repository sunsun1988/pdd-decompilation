package com.xunmeng.pinduoduo.app_home;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_default_home.c.a;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.app_home.backToFront.BackToFrontPresenter;
import com.xunmeng.pinduoduo.app_home.widget.HomeLayoutFactory;
import com.xunmeng.pinduoduo.app_home.widget.HomeTabLayout;
import com.xunmeng.pinduoduo.app_home.widget.TabPlaceHolderLayout;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryResponse;
import com.xunmeng.pinduoduo.app_search_common.hot.ShadeQueryEntity;
import com.xunmeng.pinduoduo.app_search_common.hot.a;
import com.xunmeng.pinduoduo.app_search_common.widgets.MainSearchEntranceLayout;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.home.api.IHomePageBasic;
import com.xunmeng.pinduoduo.home.base.c.b;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.home.base.f.a;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinSearchBarConfig;
import com.xunmeng.pinduoduo.home.base.widget.BanSlidePager;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.af;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.TabBarViewTrackableManager;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.p;
import com.xunmeng.pinduoduo.widget.q;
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
/* loaded from: classes3.dex */
public class HomeFragment extends PDDTabFragment implements View.OnClickListener, TabLayout.b, IHomePageRequest.a, com.xunmeng.pinduoduo.home.api.a, a.InterfaceC0677a, com.xunmeng.pinduoduo.home.base.interfaces.a, com.xunmeng.pinduoduo.home.base.interfaces.b, com.xunmeng.pinduoduo.home.base.skin.c, com.xunmeng.pinduoduo.popup.page.a, p {
    private static final int H = ScreenUtil.dip2px(8.0f);
    private TabLayout I;
    private View J;
    private MainSearchEntranceLayout K;
    private View L;
    private k N;
    private HomeTabList O;
    private a V;
    private com.xunmeng.pinduoduo.app_search_common.hot.a W;
    private HotQueryResponse X;
    private int Y;
    private ImpressionTracker ac;
    private com.xunmeng.pinduoduo.app_home.widget.b ah;
    private l ai;
    private com.xunmeng.pinduoduo.app_home.pupup.a aj;
    private a.InterfaceC0396a an;
    @EventTrackInfo(key = "page_name", value = "index")
    String pageName;
    @EventTrackInfo(key = "page_sn", value = "10002")
    String pageSn;
    private int M = -1;
    private List<String> P = new ArrayList();
    private boolean Z = true;
    private com.xunmeng.pinduoduo.home.base.e.a af = new com.xunmeng.pinduoduo.home.base.e.a();
    private a.InterfaceC0424a ag = new a.InterfaceC0424a(this) { // from class: com.xunmeng.pinduoduo.app_home.a

        /* renamed from: a  reason: collision with root package name */
        private final HomeFragment f7489a;

        @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
        public void onLoadingComplete(HotQueryResponse hotQueryResponse) {
            this.f7489a.v(hotQueryResponse);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7489a = this;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
        public void onLoadingFailed() {
            com.xunmeng.pinduoduo.app_search_common.hot.b.a(this);
        }
    };
    private BackToFrontPresenter al = null;
    private boolean am = false;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements IHomePageBasic.a, com.xunmeng.pinduoduo.home.base.c.b {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<HomeFragment> f7488a;
        private List<WeakReference<b.a>> m = new ArrayList();

        @Override // com.xunmeng.pinduoduo.home.api.IHomePageBasic.a
        public int b() {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null) {
                return homeFragment.aR();
            }
            return -1;
        }

        @Override // com.xunmeng.pinduoduo.home.api.IHomePageBasic.a
        public void c(String str) {
            HomeFragment homeFragment = this.f7488a.get();
            if (com.aimi.android.common.auth.b.S()) {
                PLog.logI("PddHome.HomeFragment", "is elder mode, url = " + str, "0");
            } else if (homeFragment != null) {
                homeFragment.aP(str);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.api.IHomePageBasic.a
        public void d(String str) {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null) {
                homeFragment.aQ(str);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.api.IHomePageBasic.a
        public boolean e(int i) {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null && homeFragment.I != null) {
                return homeFragment.I.hasRedDot(i);
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.home.base.c.b
        public int f(String str) {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null && homeFragment.N != null) {
                return homeFragment.N.j(str);
            }
            return -1;
        }

        @Override // com.xunmeng.pinduoduo.home.base.c.b
        public boolean g(String str) {
            HomeFragment homeFragment = this.f7488a.get();
            if (!TextUtils.isEmpty(str) && homeFragment != null) {
                return homeFragment.P.contains(str);
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.home.base.c.b
        public void h(b.a aVar) {
            if (aVar != null) {
                this.m.add(new WeakReference<>(aVar));
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.c.b
        public void i(ViewPager.OnPageChangeListener onPageChangeListener) {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null && homeFragment.ad != null) {
                homeFragment.ad.addOnPageChangeListener(onPageChangeListener);
            }
        }

        @Override // com.xunmeng.pinduoduo.home.base.c.b
        public void j(ViewPager.OnPageChangeListener onPageChangeListener) {
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null && homeFragment.ad != null) {
                homeFragment.ad.removeOnPageChangeListener(onPageChangeListener);
            }
        }

        public void k() {
            b.a aVar;
            HomeFragment homeFragment = this.f7488a.get();
            if (homeFragment != null) {
                List<String> list = homeFragment.P;
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.m);
                while (V.hasNext()) {
                    WeakReference weakReference = (WeakReference) V.next();
                    if (weakReference != null && (aVar = (b.a) weakReference.get()) != null) {
                        aVar.a(list);
                    }
                }
            }
        }

        public void l() {
            this.m.clear();
        }

        a(HomeFragment homeFragment) {
            this.f7488a = new WeakReference<>(homeFragment);
            this.m.clear();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void q(HomePageData homePageData, String str, boolean z, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072aY\u0005\u0007%s", "0", Boolean.valueOf(z));
        HotQueryResponse hotQueryResponse = homePageData.search_bar_hot_query;
        if (hotQueryResponse != null) {
            ap(hotQueryResponse, z);
        }
        aT(homePageData.isGrayMode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(HotQueryResponse hotQueryResponse) {
        ap(hotQueryResponse, false);
    }

    private HomeTopTab aA() {
        ViewPager viewPager = this.ad;
        if (viewPager != null) {
            List<HomeTopTab> ar = ar();
            if (viewPager.getCurrentItem() >= 0 && viewPager.getCurrentItem() < com.xunmeng.pinduoduo.aop_defensor.l.u(ar)) {
                return (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.y(ar, viewPager.getCurrentItem());
            }
            return null;
        }
        return null;
    }

    private void aB() {
        int i;
        ArrayList arrayList = new ArrayList(ar());
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) <= 0) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000727T", "0");
            return;
        }
        try {
            k kVar = this.N;
            if (kVar != null) {
                i = kVar.e();
            } else {
                i = -1;
            }
            if (i != -1) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000727U", "0");
                av(i);
            }
            aC(arrayList);
        } catch (Exception e) {
            PLog.e("PddHome.HomeFragment", e);
        }
    }

    private void aC(List<HomeTopTab> list) {
        if (this.N != null) {
            TabLayout tabLayout = this.I;
            if (tabLayout != null) {
                tabLayout.resetPageChangeListener();
            }
            this.N.d(list);
        }
    }

    private void aD(SkinConfig skinConfig) {
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091604);
        if (findViewById == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000728q", "0");
            return;
        }
        if (findViewById.getVisibility() == 8) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        }
        int i = -2039584;
        if (skinConfig != null && !TextUtils.isEmpty(skinConfig.getBackgroundBorderColor())) {
            i = skinConfig.getDividerColor(-2039584);
        }
        findViewById.setBackgroundColor(i);
    }

    private void aE() {
        if (this.K == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000728r", "0");
        if (this.K.getVisibility() == 8) {
            this.K.setVisibility(0);
        }
        HomeTabList homeTabList = this.O;
        if (homeTabList != null) {
            e(homeTabList.home_screen_skin);
        }
    }

    private void aG(int i, Drawable drawable, String str, int i2, int i3, int i4) {
        if (this.K == null) {
            return;
        }
        if (aI()) {
            this.K.setBackgroundColor(0);
        } else {
            this.K.setBackgroundColor(i);
        }
        if (drawable != null) {
            this.K.getSearchBoxContainer().setBackgroundDrawable(drawable);
        } else {
            this.K.getSearchBoxContainer().setBackgroundResource(R.drawable.pdd_res_0x7f070239);
        }
        this.K.m(str, i2);
        this.K.getSearchImageEntranceView().setTextColor(i3, i4);
    }

    private void aH(int i, boolean z, String str, boolean z2) {
        boolean z3;
        Object obj;
        HashMap hashMap = new HashMap();
        int e = ((k) this.ae).e();
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "click_type", str);
        }
        String i2 = ((k) this.ae).i(i);
        if (this.ae != null && !TextUtils.isEmpty(i2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tab_id", i2);
        }
        hashMap.putAll(getEpvBackExtra());
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "page_type");
        String str3 = "1";
        if ((TextUtils.isEmpty(i2) && !TextUtils.equals(str2, "recommend") && !TextUtils.equals(str2, "opt1")) || (!TextUtils.isEmpty(i2) && !TextUtils.equals(i2, "1") && !TextUtils.equals(i2, "2"))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            obj = "1";
        } else {
            obj = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "has_reddot", obj);
        if (z3) {
            String g = ((k) this.ae).g(i);
            NewEventTrackerUtils.with(this).click().pageElSn(99132).append(hashMap).append("p_rec", g).track();
            if (!TextUtils.isEmpty(g)) {
                try {
                    HashMap<String, String> json2Map = JSONFormatUtils.json2Map(com.xunmeng.pinduoduo.aop_defensor.k.a(g));
                    if (json2Map != null) {
                        hashMap.putAll(json2Map);
                    }
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
            NewEventTrackerUtils.with(this).click().append(hashMap).track();
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(i - e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "element_id", ((k) this.ae).f(i));
        if (!z) {
            str3 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "manually", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "opt_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", "opt");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99132");
        String g2 = ((k) this.ae).g(i);
        if (!TextUtils.isEmpty(g2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "p_rec", g2);
        }
        EventTrackSafetyUtils.trackEvent(this, EventStat.Event.OPT_ENTRY, hashMap);
    }

    private a.InterfaceC0396a aL() {
        if (this.an == null) {
            this.an = new a.InterfaceC0396a(this) { // from class: com.xunmeng.pinduoduo.app_home.f
                private final HomeFragment b;

                @Override // com.xunmeng.pinduoduo.app_default_home.c.a.InterfaceC0396a
                public void a() {
                    this.b.n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        return this.an;
    }

    private void aM() {
        View view = this.rootView;
        if (view == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000729y", "0");
        } else if (getContext() == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000729N", "0");
        } else {
            MainSearchEntranceLayout mainSearchEntranceLayout = new MainSearchEntranceLayout(getContext());
            this.K = mainSearchEntranceLayout;
            mainSearchEntranceLayout.setBackgroundColor(-1);
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090e88);
            if (viewGroup == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000729O", "0");
                return;
            }
            viewGroup.addView(this.K, au(viewGroup, R.id.pdd_res_0x7f090ff5), new ViewGroup.LayoutParams(-1, (int) (getResources().getDimension(R.dimen.pdd_res_0x7f0800db) + 0.5f)));
            this.K.setSearchBoxContainerClickListener(this);
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_home.g

                /* renamed from: a  reason: collision with root package name */
                private final HomeFragment f7500a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f7500a.l(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7500a = this;
                }
            });
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "HomeFragment#initMainSearchEntrance", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_home.h

                /* renamed from: a  reason: collision with root package name */
                private final HomeFragment f7501a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7501a.k();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7501a = this;
                }
            }, 5000L);
            this.K.getSearchImageEntranceView().setOnClickListener(this);
            this.K.setVisibility(0);
            this.K.setSource("index");
            aO(this.L);
            EventTrackSafetyUtils.with(this).pageElSn(294115).impr().track();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000729P", "0");
            aE();
            HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
            if (homePageData != null && homePageData.search_bar_hot_query != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072ad", "0");
                ap(homePageData.search_bar_hot_query, true);
            }
        }
    }

    private void aN() {
        int i;
        boolean z;
        View view = this.rootView;
        if (view == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072ae", "0");
            return;
        }
        Context context = getContext();
        if (context == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072au", "0");
            return;
        }
        this.I = new HomeTabLayout(context);
        HomeTabList homeTabList = this.O;
        if (homeTabList != null) {
            d(homeTabList.top_skin);
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            i = R.id.pdd_res_0x7f090e8a;
        } else {
            i = R.id.pdd_res_0x7f090e88;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(i);
        if (viewGroup == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072av", "0");
            return;
        }
        viewGroup.addView(this.I, au(viewGroup, R.id.pdd_res_0x7f091610));
        TabLayout tabLayout = this.I;
        if (tabLayout instanceof HomeTabLayout) {
            HomeTabLayout homeTabLayout = (HomeTabLayout) tabLayout;
            ViewPager viewPager = this.ad;
            HomeTabList homeTabList2 = this.O;
            if (homeTabList2 != null && homeTabList2.isGrayMode()) {
                z = true;
            } else {
                z = false;
            }
            homeTabLayout.initTabLayout(this, viewPager, z);
        }
        aO(this.J);
        TabLayout tabLayout2 = this.I;
        if (tabLayout2 != null) {
            this.ac = new ImpressionTracker(new TabBarViewTrackableManager(getContext(), tabLayout2, this.N));
        }
    }

    private static void aO(View view) {
        if (view != null) {
            View view2 = (View) view.getParent();
            if (view2 instanceof ViewGroup) {
                ((ViewGroup) view2).removeView(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aP(String str) {
        boolean z;
        k kVar = this.N;
        if (kVar != null && this.I != null) {
            int l = kVar.l(str);
            if (this.ad != null) {
                if (l == this.ad.getCurrentItem()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    PDDTabChildFragment A = this.N.A();
                    if (A instanceof com.xunmeng.pinduoduo.home.base.interfaces.c) {
                        ((com.xunmeng.pinduoduo.home.base.interfaces.c) A).b();
                        return;
                    }
                    return;
                }
                PLog.logI("PddHome.HomeFragment", "showRedDot, url = " + str + ", pos = " + l, "0");
                this.I.showRedDot(l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aQ(String str) {
        if (this.N != null && this.I != null) {
            PLog.logI("PddHome.HomeFragment", "clearHomeTopTabDot, url = " + str, "0");
            this.I.hideRedDot(this.N.l(str));
        }
    }

    private boolean aS(final ForwardProps forwardProps) {
        JSONObject jSONObject;
        final int at;
        if (forwardProps == null || this.ad == null || this.N == null) {
            return false;
        }
        String props = forwardProps.getProps();
        String url = forwardProps.getUrl();
        if (TextUtils.isEmpty(props)) {
            return false;
        }
        String str = null;
        try {
            jSONObject = new JSONObject(props);
        } catch (Exception e) {
            PLog.e("PddHome.HomeFragment", "handleSelectedPageOnForwardProps 1", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        if (!TextUtils.isEmpty(url) && url.contains("jump_sub_page")) {
            String optString = jSONObject.optString("jump_sub_page");
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("recommend", optString)) {
                str = "0";
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("category", optString)) {
                str = jSONObject.optString("opt_id");
            }
            if (TextUtils.isEmpty(str) || (at = at(str)) == -1) {
                return false;
            }
            PLog.logI("PddHome.HomeFragment", "jump category page, opt_id = " + str + ", index = " + at, "0");
            this.ad.setCurrentItem(at);
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "HomeFragment#handleSelectedPage", new Runnable(this, at, forwardProps) { // from class: com.xunmeng.pinduoduo.app_home.i

                /* renamed from: a  reason: collision with root package name */
                private final HomeFragment f7502a;
                private final int b;
                private final ForwardProps c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7502a.g(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7502a = this;
                    this.b = at;
                    this.c = forwardProps;
                }
            }, 300L);
            return true;
        } else if (!jSONObject.optBoolean("only_client_use_android_back_home_refresh")) {
            return false;
        } else {
            return ax(true);
        }
    }

    private void aT(boolean z) {
        com.xunmeng.pinduoduo.app_home.widget.b bVar = this.ah;
        if (bVar != null) {
            bVar.f(z);
        }
    }

    private void ao(Bundle bundle) {
        this.O = ((IHomeBiz) Router.build("home_base").getGlobalService(IHomeBiz.class)).getHomeTabList();
        FragmentActivity activity = getActivity();
        if (activity instanceof com.xunmeng.pinduoduo.home.base.skin.d) {
            com.xunmeng.pinduoduo.home.base.skin.d dVar = (com.xunmeng.pinduoduo.home.base.skin.d) activity;
            if (this.O == null) {
                HomeTabList c = dVar.c(getSceneName());
                this.O = c;
                if (c != null && c.fromRemote) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u0007259", "0");
                    this.P = this.O.getPreloadTopTabList();
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000725t", "0");
            dVar.e(getSceneName(), this);
        }
        HomeTabList homeTabList = this.O;
        if (homeTabList != null) {
            com.xunmeng.pinduoduo.app_home.a.c.a(homeTabList.getAllTopOpts());
        }
    }

    private void ap(HotQueryResponse hotQueryResponse, boolean z) {
        if (z && com.xunmeng.pinduoduo.app_home.a.a.e()) {
            return;
        }
        this.X = hotQueryResponse;
        if (this.K == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.app_default_home.c.c.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000725F", "0");
            this.K.i();
            return;
        }
        this.K.j(hotQueryResponse, z);
    }

    private List<HomeTopTab> ar() {
        ArrayList arrayList = new ArrayList();
        HomeTabList homeTabList = this.O;
        if (homeTabList != null && homeTabList.getAllTopOpts() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.O.getAllTopOpts()) > 0) {
            arrayList.addAll(this.O.getAllTopOpts());
        } else {
            List<HomeTopTab> f = com.xunmeng.pinduoduo.home.base.util.e.f();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(f) > 0) {
                arrayList.addAll(f);
            }
        }
        return arrayList;
    }

    private HomeTopTab as(List<HomeTopTab> list) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                HomeTopTab homeTopTab = (HomeTopTab) V.next();
                if (homeTopTab != null && TextUtils.equals(homeTopTab.id, "0")) {
                    return homeTopTab;
                }
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000725Z", "0");
        return com.xunmeng.pinduoduo.home.base.util.e.e();
    }

    private void av(int i) {
        this.M = i;
        TabLayout tabLayout = this.I;
        if (tabLayout != null && tabLayout.getVisibility() == 0 && this.ad != null) {
            PLog.logI("PddHome.HomeFragment", "setCurrentItem(), tabPos = " + this.M, "0");
            this.ad.setCurrentItem(this.M);
        }
    }

    private void aw(View view) {
        Map<String, String> map;
        MainSearchEntranceLayout mainSearchEntranceLayout = this.K;
        if (mainSearchEntranceLayout != null) {
            map = mainSearchEntranceLayout.n();
        } else {
            map = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.X != null) {
                Object tag = view.getTag(R.id.pdd_res_0x7f09150c);
                if (tag instanceof ShadeQueryEntity) {
                    this.X.setSelectedShade((ShadeQueryEntity) tag);
                }
                jSONObject.put("hot_query_response", JSONFormatUtils.toJson(this.X));
            }
            HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
            if (homePageData != null) {
                jSONObject.put("opt_user_tags", homePageData.getOptUserTags());
            }
            jSONObject.put(Consts.PAGE_SOURCE, "index");
        } catch (JSONException e) {
            PLog.i("PddHome.HomeFragment", e);
        }
        com.xunmeng.pinduoduo.app_search_common.g.d.c(getContext(), jSONObject, map, com.xunmeng.pinduoduo.app_search_common.g.j.b());
    }

    private boolean ay() {
        MainSearchEntranceLayout mainSearchEntranceLayout = this.K;
        if (mainSearchEntranceLayout == null || mainSearchEntranceLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void T() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726x", "0");
        if (this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if (A instanceof p) {
                ((p) A).T();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void U() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726y", "0");
        if (this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if (A instanceof p) {
                ((p) A).U();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        if (this.aj != null && com.xunmeng.pinduoduo.app_home.a.a.c()) {
            return this.aj.a(popupInfoModel, (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.y(ar(), this.M));
        }
        return PopupLoadResult.LOAD_NOW;
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cE() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726z", "0");
        if (this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if (A instanceof p) {
                ((p) A).cE();
            }
        }
    }

    public void e(SkinHomeBaseListConfig skinHomeBaseListConfig) {
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        PLog.logI("PddHome.HomeFragment", "onHomeListSkinChanged homeListConfig=" + skinHomeBaseListConfig, "0");
        if (skinHomeBaseListConfig == null) {
            aG(-1, null, "#9C9C9C", -6513508, -6513508, -10987173);
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_HomeListSkinChanged_start");
        SkinSearchBarConfig skinSearchBarConfig = skinHomeBaseListConfig.search_bar;
        if (skinSearchBarConfig != null) {
            try {
                String str2 = skinSearchBarConfig.outside_bg_color;
                if (!TextUtils.isEmpty(str2)) {
                    i = Color.parseColor(str2);
                } else {
                    i = -1;
                }
                try {
                    Drawable aF = aF(skinSearchBarConfig.inside_bg_color, skinSearchBarConfig.border_color, skinSearchBarConfig.border_width);
                    String str3 = skinSearchBarConfig.search_icon_color;
                    if (TextUtils.isEmpty(str3)) {
                        str = "#9C9C9C";
                    } else {
                        str = str3;
                    }
                    String str4 = skinSearchBarConfig.font_color;
                    if (!TextUtils.isEmpty(str4)) {
                        i2 = Color.parseColor(str4);
                    } else {
                        i2 = -6513508;
                    }
                    String str5 = skinSearchBarConfig.camera_icon_color;
                    if (!TextUtils.isEmpty(str5)) {
                        i3 = Color.parseColor(str5);
                    } else {
                        i3 = -6513508;
                    }
                    String str6 = skinSearchBarConfig.camera_icon_color_selected;
                    if (!TextUtils.isEmpty(str6)) {
                        i4 = Color.parseColor(str6);
                    } else {
                        i4 = -10987173;
                    }
                    aG(i, aF, str, i2, i3, i4);
                } catch (Exception e) {
                    e = e;
                    PLog.e("PddHome.HomeFragment", e);
                    aG(-1, null, "#9C9C9C", -6513508, -6513508, -10987173);
                    com.xunmeng.pinduoduo.q.b.a().l("home_fragment_HomeListSkinChanged_end");
                }
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            aG(-1, null, "#9C9C9C", -6513508, -6513508, -10987173);
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_HomeListSkinChanged_end");
    }

    @Override // com.xunmeng.pinduoduo.home.base.f.a.InterfaceC0677a
    public void f(boolean z) {
        if (this.am) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007295", "0");
        } else if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007296", "0");
        } else {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_on_cold_start_task_start");
            aJ();
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_on_cold_start_task_finish");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i, ForwardProps forwardProps) {
        PDDTabChildFragment k = this.N.k(i);
        if (k instanceof com.xunmeng.pinduoduo.home.base.interfaces.a) {
            ((com.xunmeng.pinduoduo.home.base.interfaces.a) k).aa(forwardProps);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072be", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        Map<String, String> map;
        k kVar = this.N;
        if (kVar != null && kVar.A() != null) {
            map = this.N.A().getEpvBackExtra();
        } else {
            map = null;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (this.ad != null && this.N != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "tab_idx", String.valueOf(this.ad.getCurrentItem() - this.N.e()));
        }
        PLog.logI("PddHome.HomeFragment", "getEpvBackExtra(), epvMap = " + map, "0");
        return map;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvLeaveExtra() {
        Map<String, String> map;
        k kVar = this.N;
        if (kVar != null && kVar.A() != null) {
            map = this.N.A().getEpvLeaveExtra();
        } else {
            map = null;
        }
        PLog.logI("PddHome.HomeFragment", "getEpvLeaveExtra(), epvMap = " + map, "0");
        return map;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public String getPageTitle() {
        k kVar = this.N;
        if (kVar != null && kVar.A() != null) {
            return this.N.A().getPageTitle();
        }
        return super.getPageTitle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ca", "0");
        com.xunmeng.pinduoduo.home.base.a.a.a(this.K.getSearchBoxContainer(), j.f7503a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n() {
        HomeTabList homeTabList = this.O;
        if (homeTabList != null) {
            aT(homeTabList.isGrayMode());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726O", "0");
        if (aa.a()) {
            return;
        }
        MainSearchEntranceLayout mainSearchEntranceLayout = this.K;
        if (mainSearchEntranceLayout == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007277", "0");
        } else if (view == mainSearchEntranceLayout.getSearchBoxContainer()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007278", "0");
            aw(view);
        } else if (view == this.K.getSearchImageEntranceView()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000727j", "0");
            com.xunmeng.pinduoduo.app_search_common.g.d.a(getActivity(), "index");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        int at;
        TabLayout tabLayout;
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -1140756385) {
            if (i == 997811965 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "key_home_jump_category_page")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 && message0.payload.optInt("type") == 1 && isAdded() && (tabLayout = this.I) != null) {
                tabLayout.clearAllRedDot();
                return;
            }
            return;
        }
        String optString = message0.payload.optString("key_home_jump_category_page_opt_id");
        if (!TextUtils.isEmpty(optString) && (at = at(optString)) != -1) {
            PLog.logI("PddHome.HomeFragment", "onReceive: jump category page, opt_id = " + optString + ", index = " + at, "0");
            av(at);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.c
    public void onSkinChanged(String str, HomeTabList homeTabList) {
        if (homeTabList == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000728O", "0");
        } else if (this.rootView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000728P", "0");
        } else {
            HomeTabList homeTabList2 = this.O;
            this.O = homeTabList;
            com.xunmeng.pinduoduo.app_home.a.c.a(homeTabList.getAllTopOpts());
            this.P = homeTabList.getPreloadTopTabList();
            a aVar = this.V;
            if (aVar != null) {
                aVar.k();
            }
            boolean h = com.xunmeng.pinduoduo.home.base.util.e.h(homeTabList2, homeTabList);
            PLog.logI("PddHome.HomeFragment", "onSkinChanged tabs_changed=" + h, "0");
            if (h) {
                Message0 message0 = new Message0("msg_home_top_tabs_changed");
                message0.put("key_home_top_tab", homeTabList);
                MessageCenter.getInstance().send(message0);
                aB();
            }
            boolean g = com.xunmeng.pinduoduo.home.base.util.e.g(homeTabList2, homeTabList);
            PLog.logI("PddHome.HomeFragment", "onSkinChanged tab_skin_changed=" + g, "0");
            if (g) {
                d(homeTabList.top_skin);
            }
            TabLayout tabLayout = this.I;
            if (tabLayout instanceof HomeTabLayout) {
                ((HomeTabLayout) tabLayout).setGrayMode(homeTabList.isGrayMode());
            }
            aE();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        if (com.xunmeng.pinduoduo.e.i.a("exp_home_support_popup_6820", false)) {
            return true;
        }
        return super.supportPopup();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(boolean z) {
        ImpressionTracker impressionTracker = this.ac;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    private Drawable aF(String str, String str2, float f) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (!TextUtils.isEmpty(str)) {
            gradientDrawable.setColor(com.xunmeng.pinduoduo.x.a.c(str, -1184275));
        } else {
            gradientDrawable.setColor(-1184275);
        }
        if (!TextUtils.isEmpty(str2)) {
            gradientDrawable.setStroke(ScreenUtil.dip2px(f), com.xunmeng.pinduoduo.x.a.c(str2, 0));
        }
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(H);
        return gradientDrawable;
    }

    private boolean aI() {
        FragmentActivity activity = getActivity();
        if (activity instanceof com.xunmeng.pinduoduo.home.base.skin.d) {
            return ((com.xunmeng.pinduoduo.home.base.skin.d) activity).d(getSceneName());
        }
        return false;
    }

    private void aJ() {
        Bundle arguments;
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "HomeFragment#onColdStartEnd", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_home.e

            /* renamed from: a  reason: collision with root package name */
            private final HomeFragment f7499a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7499a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7499a = this;
            }
        });
        if (this.N != null) {
            aC(ar());
            if (this.ad != null) {
                boolean z = false;
                if (com.xunmeng.pinduoduo.home.base.util.a.g() && (arguments = getArguments()) != null) {
                    Serializable serializable = arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
                    if (serializable instanceof ForwardProps) {
                        z = aS((ForwardProps) serializable);
                    }
                }
                int e = this.N.e();
                if (!z && e > 0) {
                    this.ad.setCurrentItem(e);
                    this.N.z(e);
                }
            }
        }
        aN();
        this.am = true;
        if (this.ai == null) {
            this.ai = new l();
        }
        com.xunmeng.pinduoduo.popup.j.c().n(this, this.ai);
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            com.xunmeng.pinduoduo.app_default_home.e.k.a().b("tab_layout", (com.xunmeng.pinduoduo.app_default_home.e.i) this.I);
        }
        if (this.aj == null) {
            this.aj = new com.xunmeng.pinduoduo.app_home.pupup.a();
        }
        aK();
    }

    private void aK() {
        if (!isAdded()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729x", "0");
        com.xunmeng.pinduoduo.app_default_home.c.a.a().b(aL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int aR() {
        k kVar;
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(getEpvBackExtra(), "page_type");
        if (TextUtils.equals(str, "recommend")) {
            return 0;
        }
        if (TextUtils.equals(str, "opt1")) {
            return 1;
        }
        if (this.ad != null && (kVar = this.N) != null && !TextUtils.isEmpty(kVar.h(this.ad.getCurrentItem()))) {
            return 2;
        }
        return -1;
    }

    private void aq() {
        List<HomeTopTab> ar = ar();
        boolean z = true;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(as(ar));
        this.ad.setOffscreenPageLimit(1);
        this.ad.addOnPageChangeListener(this);
        k kVar = new k(this, this.ad, arrayList, this.O);
        this.N = kVar;
        this.ae = kVar;
        this.ad.setAdapter(this.ae);
        TabPlaceHolderLayout tabPlaceHolderLayout = (TabPlaceHolderLayout) this.J;
        HomeTabList homeTabList = this.O;
        tabPlaceHolderLayout.setPlaceHolderTabTitles(ar, (homeTabList == null || !homeTabList.isGrayMode()) ? false : false);
    }

    private int at(String str) {
        List<HomeTopTab> ar = ar();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(ar);
        for (int i = 0; i < u; i++) {
            HomeTopTab homeTopTab = (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.y(ar, i);
            if (homeTopTab != null && TextUtils.equals(str, homeTopTab.id)) {
                return i;
            }
        }
        return -1;
    }

    private int au(ViewGroup viewGroup, int i) {
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return 0;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (viewGroup.getChildAt(i2).getId() == i) {
                return i2;
            }
        }
        return 0;
    }

    private boolean ax(boolean z) {
        if (!com.xunmeng.pinduoduo.home.base.util.a.i()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = 60000;
        if (currentTimeMillis - com.xunmeng.pinduoduo.app_default_home.g.b().Z() <= j) {
            return false;
        }
        if ((!z && a()) || this.ad == null || this.rootView == null || this.N == null) {
            return false;
        }
        String stringValue = AbTest.getStringValue("ab_home_exp_back_recommend_refresh_6950", "0");
        if (TextUtils.equals(stringValue, "0") || currentTimeMillis - com.xunmeng.pinduoduo.app_default_home.g.b().Z() <= com.xunmeng.pinduoduo.basekit.commonutil.b.f(stringValue, 2147483647L) * j) {
            return false;
        }
        this.ad.setCurrentItem(this.N.e());
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727F", "0");
        ThreadPool.getInstance().postTaskWithView(this.rootView, ThreadBiz.Home, "HomeFragment#onBackPressed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_home.d

            /* renamed from: a  reason: collision with root package name */
            private final HomeFragment f7498a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7498a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7498a = this;
            }
        });
        return true;
    }

    private void az() {
        HomeTopTab aA;
        if (ay() && this.W != null) {
            HashMap hashMap = new HashMap(1);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, "index");
            if (com.xunmeng.pinduoduo.app_home.a.a.d() && (aA = aA()) != null && !TextUtils.isEmpty(aA.id) && !TextUtils.equals(aA.id, "0")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "opt_id", aA.id);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "opt_name", aA.opt_name);
            }
            this.W.a(this.ag, hashMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean R() {
        return com.xunmeng.pinduoduo.home.api.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public int S() {
        return com.xunmeng.pinduoduo.home.api.b.b(this);
    }

    public boolean a() {
        return as(ar()).equals(aA());
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.a
    public void aa(ForwardProps forwardProps) {
        if (com.xunmeng.pinduoduo.home.base.util.a.g()) {
            aS(forwardProps);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean aa() {
        return com.xunmeng.pinduoduo.home.api.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ab() {
        return com.xunmeng.pinduoduo.home.api.b.d(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ak() {
        return com.xunmeng.pinduoduo.home.api.b.e(this);
    }

    public void b(int i) {
        if (aa.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000726e", "0");
            return;
        }
        PLog.logI("PddHome.HomeFragment", "onCurrentClick(), tab_tap, index = " + i, "0");
        if (this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if (A instanceof p) {
                ((p) A).cD();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void checkLoadPopups() {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_checkLoadPopups_start");
        super.checkLoadPopups();
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_checkLoadPopups_end");
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        return com.xunmeng.pinduoduo.popup.page.b.a(this);
    }

    public void d(SkinConfig skinConfig) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000728c", "0");
            return;
        }
        PLog.logI("PddHome.HomeFragment", "onSkinChanged skinConfig=" + skinConfig, "0");
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onSkinChanged_start");
        int i6 = -1;
        int a2 = com.xunmeng.pinduoduo.aop_defensor.h.a("#444444");
        if (skinConfig != null) {
            i6 = skinConfig.getBackgroundColor(-1);
            int selectedTextColor = skinConfig.getSelectedTextColor(-2085340);
            i = skinConfig.getNormalTextColor(a2);
            i3 = selectedTextColor;
            i2 = r.b(skinConfig.getOptBackgroundColorStr(), 0);
        } else {
            i = a2;
            i2 = 0;
            i3 = -2085340;
        }
        aD(skinConfig);
        if (skinConfig != null) {
            i4 = skinConfig.getRedDotColor(-2085340);
        } else {
            i4 = -2085340;
        }
        if (aI()) {
            i5 = 0;
        } else {
            i5 = i6;
        }
        TabLayout tabLayout = this.I;
        if (tabLayout instanceof HomeTabLayout) {
            ((HomeTabLayout) tabLayout).onSkinChanged(i5, i2, i, i3, i4);
            if (com.xunmeng.pinduoduo.home.base.util.a.h() && (skinConfig == null || TextUtils.isEmpty(skinConfig.getBackgroundImageUrl()))) {
                com.xunmeng.pinduoduo.home.base.b.b.b().h(i6);
            }
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onSkinChanged_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_init_view_start");
        View f = com.xunmeng.pinduoduo.home.base.d.e.f(getActivity(), "home_layout_key", -1, -1);
        if (f != null) {
            com.xunmeng.pinduoduo.q.b.a().o("commonKey22", "1");
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000725u", "0");
            com.xunmeng.pinduoduo.q.b.a().o("commonKey22", "0");
            f = HomeLayoutFactory.createHomeLayout(getActivity());
        }
        this.L = f.findViewById(R.id.pdd_res_0x7f090ff5);
        this.J = f.findViewById(R.id.pdd_res_0x7f091610);
        this.ad = (ViewPager) f.findViewById(R.id.pdd_res_0x7f090891);
        aq();
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_init_view_end");
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        if (isAdded()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072bB\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(af.g(this.L.getContext())), Integer.valueOf(this.K.getHeight()));
            int[] iArr = new int[2];
            this.K.getLocationOnScreen(iArr);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072bK\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
            this.K.getLocationInWindow(iArr);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072c9\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_on_cold_start_delayed_task_start");
        aM();
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            com.xunmeng.pinduoduo.app_default_home.e.k.a().b("main_search", new com.xunmeng.pinduoduo.app_default_home.e.i() { // from class: com.xunmeng.pinduoduo.app_home.HomeFragment.1
                @Override // com.xunmeng.pinduoduo.app_default_home.e.i
                public Rect getRect() {
                    Rect rect = new Rect();
                    rect.left = HomeFragment.this.K.getLeft();
                    rect.top = HomeFragment.this.K.getTop() + af.g(HomeFragment.this.getContext());
                    rect.right = rect.left + HomeFragment.this.K.getWidth();
                    rect.bottom = rect.top + HomeFragment.this.K.getHeight();
                    return rect;
                }

                @Override // com.xunmeng.pinduoduo.app_default_home.e.i
                public void drawCanvas(Canvas canvas) {
                    if (com.xunmeng.pinduoduo.app_home.a.a.g()) {
                        HomeFragment.this.K.o(canvas);
                    } else {
                        HomeFragment.this.K.draw(canvas);
                    }
                }

                @Override // com.xunmeng.pinduoduo.app_default_home.e.i
                public Rect getSnapshotRect() {
                    return com.xunmeng.pinduoduo.app_default_home.e.j.b(this);
                }

                @Override // com.xunmeng.pinduoduo.app_default_home.e.i
                public void setSnapshotRect(Rect rect) {
                    com.xunmeng.pinduoduo.app_default_home.e.j.a(this, rect);
                }
            });
        }
        if (getActivity() != null) {
            if (this.ah == null) {
                this.ah = new com.xunmeng.pinduoduo.app_home.widget.b(this, (ViewGroup) this.rootView);
            }
            HomeTabList homeTabList = this.O;
            if (homeTabList != null) {
                aT(homeTabList.isGrayMode());
            }
            this.ah.a();
        }
        if (this.al == null && com.xunmeng.pinduoduo.app_home.a.a.f()) {
            BackToFrontPresenter backToFrontPresenter = new BackToFrontPresenter(this);
            this.al = backToFrontPresenter;
            backToFrontPresenter.init();
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.h() && this.rootView != null) {
            com.xunmeng.pinduoduo.home.base.b.b.b().i(this.rootView.findViewById(R.id.pdd_res_0x7f090e8b), this.rootView.findViewById(R.id.pdd_res_0x7f090e8a));
            HomeTabList homeTabList2 = this.O;
            if (homeTabList2 != null) {
                d(homeTabList2.top_skin);
            }
            if (this.ad instanceof BanSlidePager) {
                com.xunmeng.pinduoduo.home.base.b.b.b().c((BanSlidePager) this.ad, true);
            }
        }
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_on_cold_start_delayed_task_finish");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onActivityCreated_start");
        super.onActivityCreated(bundle);
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onActivityCreated_parent_end");
        this.pageTitle = ImString.getStringForAop(this, R.string.app_home_title);
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).updatePageStackTitle(this.pageTitle);
        }
        if (com.xunmeng.pinduoduo.home.base.f.a.b().c()) {
            f(true);
        } else {
            com.xunmeng.pinduoduo.home.base.f.a.b().e(this);
        }
        HomeTabList homeTabList = this.O;
        if (homeTabList != null) {
            d(homeTabList.top_skin);
        }
        HomeTabList homeTabList2 = this.O;
        if (homeTabList2 != null) {
            e(homeTabList2.home_screen_skin);
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onActivityCreated_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        k kVar;
        boolean onBackPressed = super.onBackPressed();
        PLog.logI("PddHome.HomeFragment", "onBackPressed result=" + onBackPressed, "0");
        if (!onBackPressed && (kVar = this.N) != null && kVar.A() != null) {
            if (ax(false)) {
                return true;
            }
            return this.N.A().onBackPressed();
        }
        return onBackPressed;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            if (this.Z) {
                this.Z = false;
                return;
            } else {
                az();
                return;
            }
        }
        com.xunmeng.pinduoduo.home.base.a.a.a(this.al, c.f7497a);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(final boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
        this.af.a(new com.xunmeng.pinduoduo.home.base.e.c(this, z) { // from class: com.xunmeng.pinduoduo.app_home.b

            /* renamed from: a  reason: collision with root package name */
            private final HomeFragment f7490a;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f7490a.u(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7490a = this;
                this.c = z;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_parent_onCreate_start");
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onCreate_start");
        com.xunmeng.pinduoduo.home.base.d.e.i();
        ao(bundle);
        this.W = new com.xunmeng.pinduoduo.app_search_common.hot.a(this);
        this.V = new a(this);
        IHomePageBasic.b.f16339a.setHomeTopTabListener(this.V);
        com.xunmeng.pinduoduo.home.base.c.a.a().b(this.V);
        registerEvent("key_home_jump_category_page", BotMessageConstants.LOGIN_STATUS_CHANGED);
        com.xunmeng.pinduoduo.app_default_home.request.h.a().addHomePageCallBack(this);
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onCreate_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImpressionTracker impressionTracker = this.ac;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        com.xunmeng.pinduoduo.app_home.widget.b bVar = this.ah;
        if (bVar != null) {
            bVar.e();
        }
        unRegisterEvent("key_home_jump_category_page", BotMessageConstants.LOGIN_STATUS_CHANGED);
        com.xunmeng.pinduoduo.home.base.d.e.j();
        if (this.ai != null) {
            com.xunmeng.pinduoduo.popup.j.c().o(this);
            this.ai = null;
        }
        com.xunmeng.pinduoduo.app_default_home.request.h.a().removeRequestCallBack(this);
        a aVar = this.V;
        if (aVar != null) {
            aVar.l();
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            com.xunmeng.pinduoduo.home.base.b.b.b().k();
            if (this.ad instanceof BanSlidePager) {
                com.xunmeng.pinduoduo.home.base.b.b.b().c((BanSlidePager) this.ad, false);
            }
        }
        com.xunmeng.pinduoduo.app_default_home.c.a.a().g(this.an);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!com.xunmeng.pinduoduo.common_upgrade.a.b().c()) {
            if (z) {
                com.xunmeng.pinduoduo.volantis.a.g(getContext()).s();
            } else {
                com.xunmeng.pinduoduo.volantis.a.g(getContext()).r(this, getPageContext());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        k kVar = this.N;
        if (kVar != null) {
            PDDTabChildFragment k = kVar.k(i);
            if ((k instanceof com.xunmeng.pinduoduo.home.base.interfaces.c) && ((com.xunmeng.pinduoduo.home.base.interfaces.c) k).a()) {
                com.xunmeng.pinduoduo.app_home.widget.b bVar = this.ah;
                if (bVar != null) {
                    bVar.d();
                }
            } else {
                com.xunmeng.pinduoduo.app_home.widget.b bVar2 = this.ah;
                if (bVar2 != null) {
                    bVar2.b();
                }
            }
            if (k != null) {
                this.pageTitle = k.getPageTitle();
                FragmentActivity activity = getActivity();
                if (activity instanceof BaseActivity) {
                    ((BaseActivity) activity).updatePageStackTitle(this.pageTitle);
                }
            }
            if (com.xunmeng.pinduoduo.app_home.a.a.d()) {
                az();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (!com.xunmeng.pinduoduo.common_upgrade.a.b().c()) {
            com.xunmeng.pinduoduo.volantis.a.g(getContext()).s();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onResume_start");
        super.onResume();
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onResume_parent_end");
        if (!com.xunmeng.pinduoduo.common_upgrade.a.b().c()) {
            com.xunmeng.pinduoduo.volantis.a.g(getContext()).r(this, getPageContext());
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onResume_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int currentItem = this.ad.getCurrentItem();
        this.M = currentItem;
        bundle.putInt("currentTabPos", currentItem);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onStart_start");
        super.onStart();
        com.xunmeng.pinduoduo.q.b.a().l("home_fragment_onStart_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (!com.xunmeng.pinduoduo.app_default_home.d.a.a().f()) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_fragment_on_stop", "1");
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabReselected(TabLayout.d dVar) {
        b(dVar.j());
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
        boolean z3;
        String str;
        int j = dVar.j();
        this.M = j;
        TabLayout tabLayout = this.I;
        if (tabLayout != null) {
            z3 = tabLayout.hasRedDot(j);
            if (z3) {
                this.I.hideRedDot(j);
            }
        } else {
            z3 = false;
        }
        if (z) {
            if (!com.xunmeng.pinduoduo.home.base.f.a.b().c() && this.N != null) {
                aC(ar());
                av(j);
            }
            if (z2) {
                str = "click";
            } else if (this.Y > j) {
                str = "left_slide";
            } else {
                str = "right_slide";
            }
            aH(j, true, str, z3);
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabUnselected(TabLayout.d dVar) {
        this.Y = dVar.j();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            av(bundle.getInt("currentTabPos"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        if (isAdded() && a() && !com.xunmeng.pinduoduo.app_default_home.g.b().k(true)) {
            PDDTabChildFragment A = this.N.A();
            if (A instanceof DefaultHomeFragmentDouble) {
                ((DefaultHomeFragmentDouble) A).k();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void s(String str, int i, HttpError httpError, String str2) {
        com.xunmeng.pinduoduo.app_default_home.request.i.c(this, str, i, httpError, str2);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void r(String str, Exception exc, String str2) {
        com.xunmeng.pinduoduo.app_default_home.request.i.b(this, str, exc, str2);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar) {
        com.xunmeng.android_ui.tablayout.g.a(this, dVar);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void t(HomePageData homePageData) {
        com.xunmeng.pinduoduo.app_default_home.request.i.a(this, homePageData);
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.b
    public void c() {
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cD() {
        q.a(this);
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.c
    public String getSceneName() {
        return "scene_home";
    }
}
