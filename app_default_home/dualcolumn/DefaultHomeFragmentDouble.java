package com.xunmeng.pinduoduo.app_default_home.dualcolumn;

import android.app.PddActivityThread;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.cmt.CmtProperty;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.app_bubble.x;
import com.xunmeng.pinduoduo.app_default_home.bottomTip.BottomTipPresenter;
import com.xunmeng.pinduoduo.app_default_home.c.a;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyExt;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.o;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.floating.d;
import com.xunmeng.pinduoduo.app_default_home.newc.NewCustomerViewModel;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.app_default_home.widget.DefaultHomeLayoutFactory;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import com.xunmeng.pinduoduo.home.base.util.SafeStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.price_refresh.RecyclerViewUtil;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@CmtProperty(pageSn = 10002, periodNum = 4)
/* loaded from: classes3.dex */
public class DefaultHomeFragmentDouble extends PDDTabChildFragment implements View.OnClickListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, r, com.xunmeng.pinduoduo.app_default_home.floating.d, com.xunmeng.pinduoduo.app_default_home.h, com.xunmeng.pinduoduo.app_default_home.i, com.xunmeng.pinduoduo.home.base.interfaces.a, com.xunmeng.pinduoduo.widget.p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7132a;
    private com.xunmeng.pinduoduo.app_default_home.g aA;
    private com.xunmeng.pinduoduo.app_default_home.floating.e aD;
    private com.xunmeng.pinduoduo.home.base.e.a aF;
    private x aG;
    private com.xunmeng.pinduoduo.app_default_home.a.e.a aI;
    private com.xunmeng.pinduoduo.app_default_home.a.e.b aJ;
    private NewCustomerViewModel aK;
    private com.xunmeng.pinduoduo.app_default_home.d aL;
    private com.xunmeng.pinduoduo.home.base.coupon.price.a aM;
    private com.xunmeng.pinduoduo.app_default_home.a.f.a aN;
    private ErrorStateView aU;
    private a.InterfaceC0396a aV;
    private boolean at;
    private k au;
    private ImpressionTracker av;
    private View aw;
    private boolean ay;
    ProductListView b;
    p c;
    private int ax = 0;
    private String az = "default_home";
    private ListIdProvider aB = new CommonListIdProvider();
    private com.xunmeng.pinduoduo.app_default_home.util.e aC = new com.xunmeng.pinduoduo.app_default_home.util.e();
    private com.xunmeng.pinduoduo.home.base.e.b aE = new com.xunmeng.pinduoduo.home.base.e.b("HomeFragmentIdleTaskHandler", (int) com.pushsdk.a.e);
    private boolean aH = false;
    private q aO = null;
    private BottomTipPresenter aP = null;
    private boolean aQ = false;
    private int aR = 0;
    private Boolean aS = null;
    private int aT = 2;

    private x aW() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20561);
        if (c.f1422a) {
            return (x) c.b;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initBubble_start");
        x b = x.b(getActivity(), new com.xunmeng.pinduoduo.app_bubble.t(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.a
            private final DefaultHomeFragmentDouble b;

            @Override // com.xunmeng.pinduoduo.app_bubble.t
            public boolean a() {
                return this.b.al();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }, this, (FrameLayout) this.rootView, 0, this.az, "10002", null);
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            com.xunmeng.pinduoduo.home.base.b.b.b().m(b);
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initBubble_end");
        return b;
    }

    private void aX() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20575).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initWithCachedData_start");
        HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
        HomeBodyData homeBodyData = DefaultHomeDataUtil.getHomeBodyData();
        StringBuilder sb = new StringBuilder();
        sb.append("initWithCachedData homepage:");
        if (homePageData != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        PLog.logI("PddHome.DefaultHomeFragment", sb.toString(), "0");
        if (homePageData == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722Q", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_preload_fail", "1");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initWithCachedData homebody:");
        sb2.append(homeBodyData != null);
        PLog.logI("PddHome.DefaultHomeFragment", sb2.toString(), "0");
        if (homeBodyData == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723l", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_preload_body_fail", "1");
        }
        if (!com.aimi.android.common.auth.b.S()) {
            p pVar = this.c;
            if (pVar != null) {
                pVar.J();
            }
            if (homePageData != null) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_home_header_cache_exists", "1");
                z(homePageData, homePageData.fromCache, homePageData.getDataListId());
            } else {
                com.xunmeng.pinduoduo.app_default_home.request.h.a().loadHomePageDataFromCache();
            }
        }
        this.aB.generateListId();
        this.aA.y(this.aB.getListId());
        if (homeBodyData != null && homeBodyData.bodyEntityList != null) {
            v(homeBodyData, 0, this.aA.x(), true, null, true);
        } else {
            this.au.d(this, this.aA.x());
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initWithCachedData_end");
    }

    private void aY() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20581).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_loadHomeData_start");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("first_request_start");
        p pVar = this.c;
        if (pVar != null) {
            pVar.K();
        }
        this.ax = 0;
        this.aA.D(5);
        bb(null, o.b());
        Logger.logI(com.pushsdk.a.d, "\u0005\u000723V", "0");
        if (this.aL == null) {
            com.xunmeng.pinduoduo.app_default_home.d dVar = new com.xunmeng.pinduoduo.app_default_home.d();
            this.aL = dVar;
            dVar.a(this);
        }
        if (com.aimi.android.common.auth.b.S()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723W", "0");
            com.xunmeng.pinduoduo.app_default_home.e.a().f();
            com.xunmeng.pinduoduo.app_default_home.d.a.a().g();
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_loadHomeData_end");
    }

    private void aZ() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20583).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_loadHomeData_start");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("first_request_start");
        this.ax = 0;
        d();
        bb(null, false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000724v", "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_loadHomeData_end");
    }

    private void bA() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20820).f1422a) {
            return;
        }
        if (this.aF == null) {
            this.aF = new com.xunmeng.pinduoduo.home.base.e.a();
        }
        this.aF.a(new com.xunmeng.pinduoduo.home.base.e.c(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.i

            /* renamed from: a  reason: collision with root package name */
            private final DefaultHomeFragmentDouble f7172a;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f7172a.ad();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7172a = this;
            }
        });
    }

    private a.InterfaceC0396a bB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20823);
        if (c.f1422a) {
            return (a.InterfaceC0396a) c.b;
        }
        if (this.aV == null) {
            this.aV = new a.InterfaceC0396a(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.j
                private final DefaultHomeFragmentDouble b;

                @Override // com.xunmeng.pinduoduo.app_default_home.c.a.InterfaceC0396a
                public void a() {
                    this.b.ac();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        return this.aV;
    }

    private void ba(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20594).f1422a && i == 0) {
            this.aB.generateListId();
            this.aA.y(this.aB.getListId());
            com.xunmeng.pinduoduo.app_default_home.util.f.c();
        }
    }

    private void bb(Map<String, String> map, boolean z) {
        String v;
        o.a aVar;
        if (com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20595).f1422a) {
            return;
        }
        o.a aVar2 = new o.a();
        if (z) {
            aVar2.e = o.d();
            aVar2.f7183a = SystemClock.elapsedRealtime();
        }
        boolean m = k.m();
        if (z) {
            aVar2.c = SystemClock.elapsedRealtime() - aVar2.f7183a;
        }
        if (m) {
            showLoading(com.pushsdk.a.d, new String[0]);
        }
        this.aA.m(true);
        ba(this.ax);
        if (this.ax == 0) {
            v = this.aA.x();
        } else {
            v = this.aA.v();
        }
        String str = v;
        k kVar = this.au;
        if (kVar != null) {
            int i = this.ax;
            com.xunmeng.pinduoduo.app_default_home.g gVar = this.aA;
            if (z) {
                aVar = aVar2;
            } else {
                aVar = null;
            }
            kVar.f(this, i, m, str, gVar, map, null, aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000724w", "0");
        }
    }

    private void bc() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20597).f1422a) {
            return;
        }
        this.ax = 0;
        this.ay = true;
        p pVar = this.c;
        if (pVar != null) {
            pVar.A(false);
        }
        com.xunmeng.pinduoduo.app_default_home.c.c.f();
        aZ();
    }

    private void bd() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20639).f1422a) {
            return;
        }
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f090856);
        if (findViewById != null) {
            this.aw = findViewById;
            findViewById.setOnClickListener(this);
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.pdd_res_0x7f0c0d83, (ViewGroup) null);
        this.aw = inflate;
        if (inflate == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ScreenUtil.dip2px(46.0f), ScreenUtil.dip2px(46.0f));
        layoutParams.gravity = 85;
        layoutParams.topMargin = ScreenUtil.dip2px(5.0f);
        layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
        layoutParams.bottomMargin = ScreenUtil.dip2px(24.0f);
        this.aw.setLayoutParams(layoutParams);
        if (this.rootView instanceof ViewGroup) {
            ((ViewGroup) this.rootView).addView(this.aw);
        }
        this.aw.setOnClickListener(this);
    }

    private boolean be() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20662);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726b", "0");
        NewEventTrackerUtils.with(this).pageElSn(2486789).appendSafely("page_scene", "home").impr().track();
        if (!bf() && this.b.getScrollState() == 0) {
            if (this.aA.k(true)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000726D", "0");
                m(false);
                return false;
            }
            u(false, true, 1);
            return false;
        }
        PLog.logI("PddHome.DefaultHomeFragment", "onBackPressedInternal(), backIsFast || !RecyclerView.SCROLL_STATE_IDLE, scroll_state = " + this.b.getScrollState(), "0");
        return false;
    }

    private boolean bf() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20664);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        long p = this.aA.p();
        long currentTimeMillis = System.currentTimeMillis();
        this.aA.q(currentTimeMillis);
        if (currentTimeMillis - p <= 2000) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000726L", "0");
            return true;
        }
        return false;
    }

    private boolean bg() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20666);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.aS == null) {
            this.aS = Boolean.valueOf(AbTest.isTrue("ab_home_fix_go_top_bottom_6890", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.aS);
    }

    private void bh(boolean z, int i, int i2, boolean z2, boolean z3) {
        int i3;
        int i4;
        int i5 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20674).f1422a) {
            return;
        }
        if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000727a", "0");
            return;
        }
        ProductListView productListView = this.b;
        if (productListView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000727h", "0");
            return;
        }
        if (productListView.getLayoutManager() instanceof StaggeredGridLayoutManager) {
            boolean h = com.xunmeng.pinduoduo.home.base.util.a.h();
            if (h) {
                com.xunmeng.pinduoduo.home.base.b.b.b().j();
            }
            if (!z) {
                if (i < 0) {
                    p pVar = this.c;
                    if (pVar != null) {
                        i4 = pVar.C(0);
                    } else {
                        i4 = 0;
                    }
                } else {
                    i4 = i;
                }
                if (!com.aimi.android.common.auth.b.S()) {
                    int dip2px = ScreenUtil.dip2px(7.0f);
                    if (h) {
                        i5 = com.xunmeng.pinduoduo.home.base.b.a.b();
                    }
                    i5 = dip2px - i5;
                }
                i3 = i4;
            } else {
                i3 = 0;
            }
            PLog.logI("PddHome.DefaultHomeFragment", "scrollToPosition " + i3 + " with offset " + i5, "0");
            if (z3) {
                com.xunmeng.pinduoduo.app_default_home.util.i.t(this.b, i3, bk(), -i5, i2, z2);
            } else if (AbTest.isTrue("ab_home_fix_scroll_6920", true)) {
                com.xunmeng.pinduoduo.app_default_home.util.i.s(this.b, i3, i5);
            } else {
                this.b.scrollToPosition(i3);
            }
        }
        this.aA.s(true);
    }

    private void bi() {
        q qVar;
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20701).f1422a) {
            return;
        }
        bj();
        NewEventTrackerUtils.with(this).pageElSn(7756018).click().track();
        if (com.xunmeng.pinduoduo.app_default_home.util.b.b()) {
            if (q.b() && (qVar = this.aO) != null) {
                qVar.c(29, 29);
            } else {
                q(true, 29, null);
            }
        }
    }

    private void bj() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20703).f1422a) {
            return;
        }
        ProductListView productListView = this.b;
        if (productListView != null && this.c != null) {
            RecyclerViewUtil.smoothScrollToTop(productListView, bk());
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000727Q", "0");
        }
    }

    private int bk() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20705);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        p pVar = this.c;
        if (pVar == null) {
            return 12;
        }
        int d = 12 - pVar.d();
        int M = d - pVar.M(d);
        if (M <= 0 || M % 2 == 0) {
            return 12;
        }
        return 13;
    }

    private void bl(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20707).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.i.c(this.b) == 0) {
            this.aA.F(1);
            this.b.passivePullRefresh(i);
            return;
        }
        bj();
    }

    private void bm() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20710).f1422a || this.aH) {
            return;
        }
        this.aH = true;
        com.xunmeng.pinduoduo.at.a.a().c();
        if (this.b != null) {
            com.xunmeng.pinduoduo.app_default_home.b.a.a().b(this.b);
        }
        bA();
    }

    private int bn(List<HomeBodyEntity> list) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f7132a, false, 20711);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) V.next();
            if (homeBodyEntity != null && !homeBodyEntity.notTakeOffset) {
                i++;
            }
        }
        return i;
    }

    private void bo(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20718).f1422a && !z && this.aG == null) {
            this.aG = aW();
            if (hasBecomeVisible()) {
                this.aG.f();
            }
        }
    }

    private boolean bp() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20723);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        p pVar = this.c;
        return pVar != null && pVar.I();
    }

    private void bq(int i, int i2) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7132a, false, 20728).f1422a && i == 0) {
            if (this.c.v()) {
                int i3 = this.aT;
                if (i3 > 0) {
                    this.aT = i3 - 1;
                }
                if (this.aT <= 0) {
                    showErrorStateView(i2);
                    return;
                }
                return;
            }
            dismissErrorStateView();
        }
    }

    private void br() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20730).f1422a) {
            return;
        }
        ErrorStateView errorStateView = (ErrorStateView) this.rootView.findViewById(R.id.pdd_res_0x7f09011d);
        if (errorStateView != null) {
            this.aU = errorStateView;
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.aU = new ErrorStateView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.aU.setId(R.id.pdd_res_0x7f09011d);
        this.aU.setLayoutParams(layoutParams);
        if (this.rootView instanceof ViewGroup) {
            ((ViewGroup) this.rootView).addView(this.aU);
        }
    }

    private void bs(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f7132a, false, 20733).f1422a && this.aI != null) {
            if (!TextUtils.equals(str, str2) || !com.aimi.android.common.auth.b.K()) {
                String str3 = "stopAlmighty(), oldOrg = " + str + ", org = " + str2 + "; PDDUser.isLogin() = " + com.aimi.android.common.auth.b.K();
                PLog.logI("PddHome.DefaultHomeFragment", str3, "0");
                this.aI.c();
                com.xunmeng.pinduoduo.app_default_home.util.d.g("home_plugins_stop_in_case", str3);
                if (com.xunmeng.android_ui.util.a.aB() && !TextUtils.equals(str, str2)) {
                    com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.e().g(str2);
                }
            }
        }
    }

    private void bt(String str, JsonObject jsonObject) {
        if (com.android.efix.d.c(new Object[]{str, jsonObject}, this, f7132a, false, 20734).f1422a) {
            return;
        }
        if (this.aJ == null && this.c != null) {
            com.xunmeng.pinduoduo.app_default_home.a.e.b bVar = new com.xunmeng.pinduoduo.app_default_home.a.e.b();
            this.aJ = bVar;
            bVar.a(this, this.c);
        }
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        PLog.logI("PddHome.DefaultHomeFragment", "initAlmighty, org = " + str, "0");
        if (!com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.f(str, com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.f2170a)) {
            if (this.aI == null) {
                com.xunmeng.pinduoduo.app_default_home.a.e.a aVar = new com.xunmeng.pinduoduo.app_default_home.a.e.a();
                this.aI = aVar;
                aVar.a(str, this, this.aA, this.c);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000729K", "0");
        com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.e().i(com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.f2170a, str, jsonObject);
        if (this.aN == null) {
            this.aN = new com.xunmeng.pinduoduo.app_default_home.a.f.a(this, this.c);
            com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.e().k(this.aN);
        }
        if (this.aI == null) {
            com.xunmeng.pinduoduo.app_default_home.a.e.a aVar2 = new com.xunmeng.pinduoduo.app_default_home.a.e.a();
            this.aI = aVar2;
            aVar2.b(str, this, this.aA, this.c);
        }
    }

    private void bu() {
        if (!com.android.efix.d.c(new Object[0], this, f7132a, false, 20736).f1422a && this.aI != null && com.xunmeng.pinduoduo.app_default_home.util.b.f()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "reactivateAlmighty", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.f

                /* renamed from: a  reason: collision with root package name */
                private final DefaultHomeFragmentDouble f7157a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7157a.ai();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7157a = this;
                }
            });
        }
    }

    private int bv(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20739);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = this.ax;
        p pVar = this.c;
        if (pVar != null && i > 0) {
            List<HomeBodyEntity> a2 = pVar.a();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(a2);
            int itemCount = this.c.getItemCount();
            int i3 = i + 1;
            if (i3 < u) {
                int b = this.c.b(i);
                ArrayList arrayList = new ArrayList(a2.subList(0, i3));
                a2.clear();
                a2.addAll(arrayList);
                int C = this.c.C(i3);
                int i4 = (u - i) - 1;
                if (C + i4 <= itemCount) {
                    this.c.notifyItemRangeRemoved(C, i4);
                } else {
                    this.c.notifyDataSetChanged();
                    String str = "itemPositionStart = " + C + ", removeCount = " + i4 + ", oldItemCount = " + itemCount;
                    PLog.logE("PddHome.DefaultHomeFragment", str, "0");
                    com.xunmeng.pinduoduo.app_default_home.util.d.c(ConversationInfo.CONVERSATION_SUB_TYPE_MALL, "onNotify(), outOfItemCount", str);
                }
                int i5 = i - b;
                if (i5 > 0) {
                    i2 = i5 + 1;
                }
            }
            this.ax = i2;
            PLog.logI("PddHome.DefaultHomeFragment", "deleteUnImprGoods(), almighty listener end, after curOffset = " + i2, "0");
        }
        return i2;
    }

    private void bw() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20747).f1422a) {
            return;
        }
        if (this.aK == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ag", "0");
            this.aK = (NewCustomerViewModel) ViewModelProviders.of(this).get(NewCustomerViewModel.class);
        }
        this.aK.a(new com.xunmeng.basiccomponent.titan.push.b(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble$$Lambda$5

            /* renamed from: a  reason: collision with root package name */
            private final DefaultHomeFragmentDouble f7133a;

            @Override // com.xunmeng.basiccomponent.titan.push.b
            public boolean handleMessage(TitanPushMessage titanPushMessage) {
                return this.f7133a.ag(titanPushMessage);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7133a = this;
            }
        });
    }

    private void bx() {
        NewCustomerViewModel newCustomerViewModel;
        if (!com.android.efix.d.c(new Object[0], this, f7132a, false, 20748).f1422a && (newCustomerViewModel = this.aK) != null) {
            newCustomerViewModel.b();
            this.aK = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void by() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20760).f1422a) {
            return;
        }
        if (this.c != null) {
            ArrayList arrayList = new ArrayList(this.c.a());
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
                this.au.o(this, this.aA, E(), arrayList);
            } else {
                this.aA.D(20);
                f();
            }
        }
        com.xunmeng.pinduoduo.home.base.coupon.price.a aVar = this.aM;
        if (aVar != null) {
            aVar.c(false);
        }
    }

    private void bz(ProductListView productListView) {
        if (com.android.efix.d.c(new Object[]{productListView}, this, f7132a, false, 20810).f1422a) {
            return;
        }
        int computeVerticalScrollOffset = productListView.computeVerticalScrollOffset();
        PLog.logI("PddHome.DefaultHomeFragment", "afterPullRefresh scrollY = " + computeVerticalScrollOffset, "0");
        if (computeVerticalScrollOffset == 0) {
            m(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void A(HomePageData homePageData) {
        if (com.android.efix.d.c(new Object[]{homePageData}, this, f7132a, false, 20716).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000729A", "0");
        p pVar = this.c;
        if (pVar != null) {
            pVar.D(homePageData, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig r5) {
        /*
            r4 = this;
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r5
            com.android.efix.a r2 = com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble.f7132a
            r3 = 20719(0x50ef, float:2.9034E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r4, r2, r1, r3)
            boolean r0 = r0.f1422a
            if (r0 == 0) goto L13
            return
        L13:
            boolean r0 = r4.isAdded()
            if (r0 != 0) goto L1a
            return
        L1a:
            r0 = -2085340(0xffffffffffe02e24, float:NaN)
            if (r5 == 0) goto L47
            com.xunmeng.pinduoduo.home.base.skin.SkinBackgroundConfig r2 = r5.background
            if (r2 == 0) goto L32
            java.lang.String r3 = r2.bg_color
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L32
            java.lang.String r2 = r2.bg_color     // Catch: java.lang.Exception -> L32
            int r2 = com.xunmeng.pinduoduo.home.base.skin.SkinConfig.getColor(r2)     // Catch: java.lang.Exception -> L32
            goto L33
        L32:
            r2 = 0
        L33:
            com.xunmeng.pinduoduo.home.base.skin.SkinButtonConfig r5 = r5.button
            if (r5 == 0) goto L46
            java.lang.String r3 = r5.font_color
            int r0 = com.xunmeng.pinduoduo.home.base.skin.SkinConfig.getColor(r3)     // Catch: java.lang.Exception -> L3d
        L3d:
            java.lang.String r5 = r5.bg_color     // Catch: java.lang.Exception -> L46
            int r1 = com.xunmeng.pinduoduo.home.base.skin.SkinConfig.getColor(r5)     // Catch: java.lang.Exception -> L46
            r5 = r1
            r1 = r2
            goto L48
        L46:
            r1 = r2
        L47:
            r5 = 0
        L48:
            com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView r2 = r4.b
            if (r2 == 0) goto L4f
            r2.setBackgroundColor(r1)
        L4f:
            com.xunmeng.pinduoduo.app_default_home.dualcolumn.p r1 = r4.c
            if (r1 == 0) goto L56
            r1.o(r0, r5)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble.C(com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig):void");
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public String D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20721);
        if (c.f1422a) {
            return (String) c.b;
        }
        String t = this.aA.t();
        if (TextUtils.isEmpty(t)) {
            return com.pushsdk.a.d;
        }
        return t;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public String E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20722);
        if (c.f1422a) {
            return (String) c.b;
        }
        String v = this.aA.v();
        if (TextUtils.isEmpty(v)) {
            return this.aA.x();
        }
        return v;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.d
    public void F(View view, com.xunmeng.pinduoduo.app_default_home.floating.k kVar, d.a aVar, android.support.v4.util.c<com.xunmeng.pinduoduo.app_default_home.floating.k> cVar) {
        if (com.android.efix.d.c(new Object[]{view, kVar, aVar, cVar}, this, f7132a, false, 20724).f1422a || view == null || !(this.rootView instanceof FrameLayout)) {
            return;
        }
        if (this.aD == null) {
            this.aD = new com.xunmeng.pinduoduo.app_default_home.floating.f(this, (FrameLayout) this.rootView);
        }
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar = this.aD;
        if (eVar instanceof com.xunmeng.pinduoduo.app_default_home.floating.f) {
            ((com.xunmeng.pinduoduo.app_default_home.floating.f) eVar).g(view, kVar, aVar, cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.d
    public void G(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20725).f1422a || !(this.rootView instanceof FrameLayout)) {
            return;
        }
        if (this.aD == null) {
            this.aD = new com.xunmeng.pinduoduo.app_default_home.floating.f(this, (FrameLayout) this.rootView);
        }
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar = this.aD;
        if (eVar instanceof com.xunmeng.pinduoduo.app_default_home.floating.f) {
            eVar.a(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.d
    public void H(com.xunmeng.pinduoduo.app_default_home.floating.k kVar) {
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar;
        if (!com.android.efix.d.c(new Object[]{kVar}, this, f7132a, false, 20726).f1422a && (eVar = this.aD) != null && (eVar instanceof com.xunmeng.pinduoduo.app_default_home.floating.f)) {
            ((com.xunmeng.pinduoduo.app_default_home.floating.f) eVar).h(kVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.d
    public void I() {
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar;
        if (!com.android.efix.d.c(new Object[0], this, f7132a, false, 20727).f1422a && (eVar = this.aD) != null && (eVar instanceof com.xunmeng.pinduoduo.app_default_home.floating.f)) {
            ((com.xunmeng.pinduoduo.app_default_home.floating.f) eVar).i();
            this.aD = null;
        }
    }

    public boolean J() {
        p pVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20737);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (hasBecomeVisible() && (pVar = this.c) != null) {
            return pVar.G();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000729L", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void K(HomeBodyData homeBodyData, int i, String str, com.xunmeng.pinduoduo.app_default_home.entity.g gVar) {
        if (!com.android.efix.d.c(new Object[]{homeBodyData, new Integer(i), str, gVar}, this, f7132a, false, 20738).f1422a && isAdded() && TextUtils.equals(E(), str) && this.c != null) {
            int N = N();
            if (N >= 0 && i >= 1) {
                if (!homeBodyData.getBodyEntityList().isEmpty()) {
                    v(homeBodyData, bv(i), str, false, homeBodyData.getOrg(), homeBodyData.isHasMore());
                    return;
                }
                return;
            }
            PLog.logI("PddHome.DefaultHomeFragment", "dealWithDeleteAndInsertStrategy(), maxImpOrVisiblePosition = " + N + ", offset = " + i, "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public int N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20741);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        p pVar = this.c;
        if (pVar == null) {
            return -1;
        }
        return Math.max(pVar.z(), this.c.r(com.xunmeng.pinduoduo.app_default_home.util.i.d(M())));
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void O(CouponPriceInfo couponPriceInfo) {
        if (com.android.efix.d.c(new Object[]{couponPriceInfo}, this, f7132a, false, 20749).f1422a) {
            return;
        }
        if (isAdded() && this.c != null) {
            Map<String, PriceInfo> goodsPriceMap = couponPriceInfo.getGoodsPriceMap();
            if (goodsPriceMap != null && com.xunmeng.pinduoduo.aop_defensor.l.M(goodsPriceMap) > 0) {
                this.c.L(goodsPriceMap);
                return;
            }
            this.aA.D(20);
            f();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00072ap", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void P() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20750).f1422a) {
            return;
        }
        if (isAdded() && this.c != null) {
            this.aA.D(20);
            f();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00072aq", "0");
    }

    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20751).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ar", "0");
        by();
    }

    public void R(int i) {
        p pVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20757).f1422a && (pVar = this.c) != null && i >= 0 && i < pVar.getItemCount()) {
            PLog.logI("PddHome.DefaultHomeFragment", "notify item changed " + i, "0");
            this.c.notifyItemChanged(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public JSONObject S(Object obj) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, f7132a, false, 20761);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        if (this.au != null) {
            int i2 = this.ax;
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("offset_id");
                int optInt = jSONObject.optInt("card_idx", -1);
                if (TextUtils.equals(optString, "max_visible_or_impr")) {
                    i2 = N() + 1;
                } else if (TextUtils.equals(optString, "real_offset") && optInt >= 0) {
                    p pVar = this.c;
                    int i3 = optInt + 1;
                    if (pVar != null) {
                        i = pVar.b(optInt);
                    }
                    i2 = i3 - i;
                }
            }
            String E = E();
            PLog.logI("PddHome.DefaultHomeFragment", "readCommonParam offset = " + i2 + ", listId = " + E, "0");
            return this.au.e(i2, E);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void U() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20706).f1422a || this.aA.ac()) {
            return;
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.i.c(this.b) == 0) {
            this.aA.F(1);
            this.b.passivePullRefresh(2);
            return;
        }
        NewEventTrackerUtils.with(this).pageElSn(7884390).op(IEventTrack.Op.DBCLICK).track();
        if (com.xunmeng.pinduoduo.app_default_home.util.b.b()) {
            if (q.b() && this.aO != null) {
                bj();
                this.aO.c(2, 1);
                return;
            }
            m(true);
            q(true, 2, null);
            return;
        }
        m(true);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public Map<String, String> V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20765);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (getContext() instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) getContext()).getReferPageContext();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void W(int i, int i2, int i3, Map<String, String> map) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), map}, this, f7132a, false, 20773).f1422a && this.c != null) {
            String E = E();
            if (i3 == 0) {
                this.ax = 0;
                this.c.A(true);
                ba(this.ax);
                E = this.aA.x();
            }
            this.aA.D(23);
            this.au.p(this, this.c, i, i2, i3, E, this.aA, map);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.h
    public void X() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20775).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.e.a().d();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.h
    public void Y() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20776).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.e.a().e();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void Z(boolean z, HomeBodyData homeBodyData, Integer num) {
        String str;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), homeBodyData, num}, this, f7132a, false, 20794).f1422a) {
            return;
        }
        this.aA.m(false);
        if (this.aA.B() != 0) {
            if (bp()) {
                com.xunmeng.pinduoduo.app_default_home.util.e eVar = this.aC;
                long z3 = this.aA.z();
                int B = this.aA.B();
                if (homeBodyData != null) {
                    str = homeBodyData.getOrg();
                } else {
                    str = null;
                }
                eVar.d(this, z ? 1 : 0, z3, B, str, 2);
            }
            this.aA.C(0);
        }
        p pVar = this.c;
        if (pVar != null) {
            pVar.e();
            this.c.stopLoadingMore(z);
            this.c.R(z);
        }
        ProductListView productListView = this.b;
        if (productListView != null) {
            productListView.stopRefresh();
        }
        hideLoading();
        if (homeBodyData != null && num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 0) {
            z2 = true;
        }
        if (z2 && productListView != null && com.xunmeng.pinduoduo.app_default_home.util.b.r()) {
            bz(productListView);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.a
    public void aa(ForwardProps forwardProps) {
        if (!com.android.efix.d.c(new Object[]{forwardProps}, this, f7132a, false, 20819).f1422a && forwardProps != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072b0\u0005\u0007%s", "0", forwardProps.toString());
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                    final String optString = a2.optString("mk_recommed_first_item_id");
                    if (!TextUtils.isEmpty(optString)) {
                        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "DefaultHomeFragment#updateProps", new Runnable(this, optString) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.g

                            /* renamed from: a  reason: collision with root package name */
                            private final DefaultHomeFragmentDouble f7158a;
                            private final String b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f7158a.af(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f7158a = this;
                                this.b = optString;
                            }
                        }, 300L);
                    } else if (TextUtils.equals(a2.optString("top_goods_list"), "1")) {
                        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "DefaultHomeFragment#updateProps", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.h

                            /* renamed from: a  reason: collision with root package name */
                            private final DefaultHomeFragmentDouble f7159a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f7159a.ae();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f7159a = this;
                            }
                        }, 300L);
                    }
                } catch (JSONException e) {
                    PLog.e("PddHome.DefaultHomeFragment", e);
                }
            }
        }
    }

    public void ab() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20825).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ba", "0");
        com.xunmeng.pinduoduo.app_default_home.c.a.a().b(bB());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae() {
        n(false, 0, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(String str) {
        n(false, 0, true);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "outside_goods_id", str);
        q(true, 27, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cE() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20828).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.widget.q.c(this);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void d() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20584).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.request.h.a().loadHomePageData(null, requestTag(), true, com.xunmeng.pinduoduo.aop_defensor.p.b(this.aA.G()));
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void e(String str, Map<String, String> map, boolean z) {
        p pVar;
        if (!com.android.efix.d.c(new Object[]{str, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20593).f1422a && (pVar = this.c) != null && pVar.y() != null) {
            com.xunmeng.pinduoduo.app_default_home.request.h.a().loadRefreshPartModuleData(requestTag(), pVar.y(), str, map, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20613).f1422a) {
            return;
        }
        g(null);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void g(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f7132a, false, 20617).f1422a) {
            return;
        }
        this.ax = 0;
        p pVar = this.c;
        if (pVar != null) {
            pVar.A(true);
        }
        bb(map, false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007252", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20731);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        ProductListView productListView = this.b;
        if (productListView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scroll_y", String.valueOf(productListView.computeVerticalScrollOffset()));
        }
        com.xunmeng.pinduoduo.app_default_home.util.i.m(hashMap, "page_type", "recommend");
        com.xunmeng.pinduoduo.app_default_home.util.i.m(hashMap, "home_goods_last_request_time", this.aA.n() + com.pushsdk.a.d);
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvLeaveExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20732);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_type", "recommend");
        return hashMap;
    }

    public void h(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20638).f1422a) {
            return;
        }
        if (z) {
            if (this.aw == null) {
                bd();
            }
            View view = this.aw;
            if (view != null && view.getVisibility() == 8) {
                ((FrameLayout.LayoutParams) this.aw.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(com.xunmeng.pinduoduo.home.base.util.f.f16369a + 24 + this.aR);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.aw, 0);
                NewEventTrackerUtils.with(this).pageElSn(7756018).impr().track();
            }
            if (!this.aQ) {
                NewEventTrackerUtils.with(this).pageElSn(7900338).op(EventStat.Op.DOWN_SLIDE).track();
            }
            this.aQ = true;
            com.xunmeng.pinduoduo.app_default_home.floating.e eVar = this.aD;
            if (eVar != null) {
                eVar.c(true);
                this.aD.d();
                this.aD.f(-ScreenUtil.dip2px(com.xunmeng.pinduoduo.home.base.util.f.f16369a + this.aR));
                return;
            }
            return;
        }
        this.aQ = false;
        View view2 = this.aw;
        if (view2 != null && view2.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aw, 8);
        }
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar2 = this.aD;
        if (eVar2 != null) {
            eVar2.c(false);
            this.aD.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void i(int i, com.xunmeng.pinduoduo.app_default_home.entity.g gVar, Map<String, String> map, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), gVar, map, new Integer(i2)}, this, f7132a, false, 20650).f1422a) {
            return;
        }
        j(i, gVar, map, i2, null);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void initGoTopPosition(BaseActivity baseActivity, int[] iArr) {
        if (!com.android.efix.d.c(new Object[]{baseActivity, iArr}, this, f7132a, false, 20629).f1422a && !BottomTipPresenter.isSupportBottomTip()) {
            super.initGoTopPosition(baseActivity, iArr);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f7132a, false, 20532);
        if (c.f1422a) {
            return (View) c.b;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initview_start");
        if (this.rootView != null) {
            this.at = true;
            return this.rootView;
        }
        View f = com.xunmeng.pinduoduo.home.base.d.e.f(getActivity(), "default_home_layout_key", -1, -1);
        if (f == null) {
            com.xunmeng.pinduoduo.q.b.a().o("commonKey9", "2");
            f = DefaultHomeLayoutFactory.createDefaultHomeLayout(requireContext());
        } else {
            com.xunmeng.pinduoduo.q.b.a().o("commonKey9", "1");
        }
        this.b = (ProductListView) f.findViewById(R.id.pdd_res_0x7f09021e);
        p pVar = new p(getActivity(), this, this.b, this.aC, this.aA);
        this.c = pVar;
        registerEvent(pVar.s());
        this.b.setAdapter(this.c);
        this.b.setHasFixedSize(true);
        this.b.setItemAnimator(null);
        SafeStaggeredGridLayoutManager safeStaggeredGridLayoutManager = new SafeStaggeredGridLayoutManager(2, 1);
        safeStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        this.b.setLayoutManager(safeStaggeredGridLayoutManager);
        this.b.addItemDecoration(this.c.u());
        this.b.setOnRefreshListener(this);
        this.c.setOnBindListener(this);
        this.c.setOnLoadMoreListener(this);
        this.c.setPreLoading(true);
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            com.xunmeng.pinduoduo.home.base.b.b.b().d(this.b);
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initview_end");
        this.aO = new q(this.b, this.aA);
        return f;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void j(int i, com.xunmeng.pinduoduo.app_default_home.entity.g gVar, Map<String, String> map, int i2, com.xunmeng.pinduoduo.app_default_home.a.b bVar) {
        boolean z;
        String v;
        if (com.android.efix.d.c(new Object[]{new Integer(i), gVar, map, new Integer(i2), bVar}, this, f7132a, false, 20651).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.g gVar2 = this.aA;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (gVar2.k(z)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000725B", "0");
            return;
        }
        p pVar = this.c;
        if (pVar != null && !pVar.getHasMorePage()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007256", "0");
            return;
        }
        boolean m = k.m();
        if (m) {
            showLoading(com.pushsdk.a.d, new String[0]);
        } else if (bVar != null && map != null && this.c != null && bVar.f7098a) {
            this.c.f(i, bVar.b);
        }
        this.aA.m(true);
        ba(i);
        com.xunmeng.pinduoduo.app_default_home.g gVar3 = this.aA;
        if (i == 0) {
            v = gVar3.x();
        } else {
            v = gVar3.v();
        }
        String str = v;
        k kVar = this.au;
        if (kVar != null) {
            kVar.f(this, i, m, str, this.aA, map, gVar, null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007263", "0");
        }
        this.aA.C(i2);
        this.aA.A(System.currentTimeMillis());
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20663).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726K", "0");
        int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(this.b);
        p pVar = this.c;
        if (pVar != null && e >= pVar.d()) {
            u(false, true, 101);
            return;
        }
        this.aA.D(101);
        f();
    }

    public void l(int i) {
        com.xunmeng.pinduoduo.app_default_home.floating.e eVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20667).f1422a) {
            return;
        }
        if (bg()) {
            i -= 13;
        }
        this.aR = i;
        View view = this.aw;
        if (view != null && view.getVisibility() == 0) {
            ((FrameLayout.LayoutParams) this.aw.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(com.xunmeng.pinduoduo.home.base.util.f.f16369a + 24 + this.aR);
        }
        if (bg() && (eVar = this.aD) != null && eVar.b()) {
            this.aD.f(-ScreenUtil.dip2px(com.xunmeng.pinduoduo.home.base.util.f.f16369a + this.aR));
        }
    }

    public void m(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20669).f1422a) {
            return;
        }
        n(z, 0, false);
    }

    public void n(boolean z, int i, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20671).f1422a) {
            return;
        }
        o(z, i, z2, true);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void o(boolean z, int i, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20672).f1422a) {
            return;
        }
        bh(z, -1, i, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f7132a, false, 20544).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_onActivityCreated_parent_start");
        super.onActivityCreated(bundle);
        com.xunmeng.pinduoduo.q.b.a().l("fragment_activity_created_start");
        if (getActivity() instanceof BaseActivity) {
            try {
                this.pageTitle = ImString.getStringForAop(PddActivityThread.getApplication(), R.string.app_default_home_title);
            } catch (RuntimeException e) {
                PLog.logE("PddHome.DefaultHomeFragment", "pageTitle getString fail:" + e, "0");
                this.pageTitle = com.pushsdk.a.d;
            }
        }
        if (this.at) {
            com.xunmeng.pinduoduo.q.b.a().l("fragment_activity_created_end");
            return;
        }
        aX();
        aY();
        ProductListView productListView = this.b;
        p pVar = this.c;
        RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(productListView, pVar, pVar);
        recyclerViewTrackableManager.setOnScreenCalculator(new com.xunmeng.pinduoduo.app_default_home.b());
        this.av = new ImpressionTracker(recyclerViewTrackableManager);
        com.xunmeng.pinduoduo.q.b.a().l("fragment_activity_created_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f7132a, false, 20687).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_attach_start");
        com.xunmeng.pinduoduo.app_default_home.g.d();
        super.onAttach(context);
        k kVar = new k(this.aC);
        this.au = kVar;
        kVar.attachView(this);
        com.xunmeng.pinduoduo.q.b.a().l("default_home_attach_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7132a, false, 20661);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726a", "0");
        return be();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        BottomTipPresenter bottomTipPresenter;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f7132a, false, 20658).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        if (z && visibleType == VisibleType.onResumeChange && this.aA.g()) {
            this.aA.F(15);
            d();
            this.aA.h(false);
        }
        if (z) {
            ImpressionTracker impressionTracker = this.av;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
            }
            com.xunmeng.pinduoduo.home.base.coupon.price.a aVar = this.aM;
            if (aVar != null && aVar.b()) {
                by();
            }
            if (this.aA.X()) {
                HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
                if (homePageData != null && !homePageData.fromCache) {
                    z(homePageData, false, homePageData.getDataListId());
                }
                this.aA.Y(false);
            }
            if (this.aA.T()) {
                this.aA.D(8);
                f();
                this.aA.V();
            } else if (this.aA.R()) {
                p pVar = this.c;
                if (pVar != null) {
                    pVar.B();
                }
                this.aA.V();
            }
            if (BottomTipPresenter.isSupportBottomTip() && (bottomTipPresenter = this.aP) != null) {
                bottomTipPresenter.requestUpdate();
            }
            this.aA.aa(Long.MAX_VALUE);
        } else {
            ImpressionTracker impressionTracker2 = this.av;
            if (impressionTracker2 != null) {
                impressionTracker2.stopTracking();
            }
            ProductListView productListView = this.b;
            if (productListView != null) {
                productListView.stopRefreshInstantly();
            }
            this.aA.aa(System.currentTimeMillis());
        }
        p pVar2 = this.c;
        if (pVar2 != null) {
            pVar2.k(z, visibleType);
        }
        this.aA.O(z);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, f7132a, false, 20622).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.i.d(this.b) >= 20) {
            z = true;
        }
        h(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f7132a, false, 20700).f1422a && view.getId() == R.id.pdd_res_0x7f090856) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000727I", "0");
            bi();
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, f7132a, false, 20720).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        p pVar = this.c;
        if (pVar != null) {
            pVar.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f7132a, false, 20530).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_onCreate_start");
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.app_default_home.g.c();
        com.xunmeng.pinduoduo.app_default_home.g b = com.xunmeng.pinduoduo.app_default_home.g.b();
        this.aA = b;
        b.f("2");
        this.aA.N();
        registerEvent(BotMessageConstants.NETWORK_STATUS_CHANGE, BotMessageConstants.LOGIN_STATUS_CHANGED, "home_quick_entrance_sort_saved", BotMessageConstants.APP_RETURN_FROM_BACKGROUND, "kPDDIndividuationPopConfirmNotification", "msg_home_open_recommend_switch_success");
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722e", "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_onCreate_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20693).f1422a) {
            return;
        }
        super.onDestroy();
        unRegisterEvent(BotMessageConstants.NETWORK_STATUS_CHANGE, BotMessageConstants.LOGIN_STATUS_CHANGED, "home_quick_entrance_sort_saved", BotMessageConstants.APP_RETURN_FROM_BACKGROUND, "kPDDIndividuationPopConfirmNotification", "msg_home_open_recommend_switch_success");
        ProductListView productListView = this.b;
        if (productListView != null) {
            productListView.setOnRefreshListener(null);
            if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
                com.xunmeng.pinduoduo.home.base.b.b.b().e(this.b);
            }
        }
        com.xunmeng.pinduoduo.app_default_home.a.e.a aVar = this.aI;
        if (aVar != null) {
            aVar.c();
            this.aI = null;
        }
        com.xunmeng.pinduoduo.app_default_home.d dVar = this.aL;
        if (dVar != null) {
            dVar.b();
        }
        com.xunmeng.pinduoduo.home.base.coupon.price.a aVar2 = this.aM;
        if (aVar2 != null) {
            aVar2.a();
            this.aM = null;
        }
        com.xunmeng.pinduoduo.app_default_home.a.e.b bVar = this.aJ;
        if (bVar != null) {
            bVar.b();
            this.aJ = null;
        }
        x xVar = this.aG;
        if (xVar != null) {
            xVar.e();
            this.aG = null;
        }
        if (this.c != null && com.xunmeng.pinduoduo.app_default_home.util.c.a()) {
            this.c.S();
        }
        if (this.aN != null) {
            com.xunmeng.android_ui.smart_list.business.bottom_recommend.a.b.e.e().l(this.aN);
        }
        com.xunmeng.pinduoduo.home.base.a.a.a(this.aO, d.f7155a);
        DefaultHomeDataUtil.reset();
        com.xunmeng.pinduoduo.app_default_home.c.a.a().g(this.aV);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20690).f1422a) {
            return;
        }
        super.onDetach();
        this.au.detachView(getRetainInstance());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20640).f1422a) {
            return;
        }
        if (this.aA.k(false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007255", "0");
            return;
        }
        p pVar = this.c;
        if (pVar != null && !pVar.getHasMorePage()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007256", "0");
            return;
        }
        bb(null, false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000725x", "0");
        if (this.aA.B() == 0) {
            this.aA.C(1);
        }
        this.aA.A(System.currentTimeMillis());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20605).f1422a) {
            return;
        }
        this.aA.D(Integer.valueOf(i));
        bc();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20602).f1422a) {
            return;
        }
        this.aA.D(0);
        this.aA.F(0);
        bc();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        this.ay = false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f7132a, false, 20506).f1422a) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1443605460:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                    c = 1;
                    break;
                }
                break;
            case -995706468:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "kPDDIndividuationPopConfirmNotification")) {
                    c = 4;
                    break;
                }
                break;
            case 299485106:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_RETURN_FROM_BACKGROUND)) {
                    c = 3;
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 0;
                    break;
                }
                break;
            case 1564906781:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "home_quick_entrance_sort_saved")) {
                    c = 2;
                    break;
                }
                break;
            case 1877756494:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_home_open_recommend_switch_success")) {
                    c = 5;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            if (c != 5) {
                                p pVar = this.c;
                                if (pVar != null) {
                                    pVar.t(message0);
                                    return;
                                }
                                return;
                            } else if (com.xunmeng.pinduoduo.home.base.util.l.a()) {
                                f();
                                return;
                            } else {
                                return;
                            }
                        } else if (com.xunmeng.pinduoduo.home.base.util.l.a()) {
                            m(false);
                            if (hasBecomeVisible()) {
                                com.xunmeng.pinduoduo.home.base.util.l.b(this);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    bu();
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000721F\u0005\u0007%s", "0", "home_quick_entrance_sort_saved");
                com.xunmeng.pinduoduo.app_default_home.g.b().F(22);
                d();
                return;
            } else if (!this.aA.i() && !this.aA.k(true) && isAdded() && message0.payload.optBoolean("available")) {
                this.aA.D(12);
                this.aA.F(16);
                bc();
                return;
            } else {
                return;
            }
        }
        int optInt = message0.payload.optInt("type");
        if (optInt != 0 && optInt != 1) {
            return;
        }
        if (!isAdded()) {
            this.aA.U(true);
            return;
        }
        this.aA.D(8);
        f();
        this.c.t(message0);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20528).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_default_fragment_onResume_begin");
        super.onResume();
        com.xunmeng.pinduoduo.q.b.a().l("home_default_fragment_onResume_end");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20599).f1422a) {
            return;
        }
        super.onRetry();
        this.aA.D(13);
        this.aA.F(17);
        bc();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f7132a, false, 20569).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20512).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("home_default_fragment_onStart_begin");
        super.onStart();
        com.xunmeng.pinduoduo.q.b.a().l("home_default_fragment_onStart_end");
    }

    public void p(int i, int i2, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20673).f1422a) {
            return;
        }
        bh(false, i, i2, z, z2);
    }

    public void q(final boolean z, final int i, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), map}, this, f7132a, false, 20676).f1422a) {
            return;
        }
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this, z, i, map) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.b

            /* renamed from: a  reason: collision with root package name */
            private final DefaultHomeFragmentDouble f7135a;
            private final boolean b;
            private final int c;
            private final Map d;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f7135a.ak(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7135a = this;
                this.b = z;
                this.c = i;
                this.d = map;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void r(boolean z, boolean z2, int i, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20677).f1422a) {
            return;
        }
        t(z, z2, i, z3, null);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public void s(String str, int i) {
        p pVar;
        int Q;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f7132a, false, 20679).f1422a && (pVar = this.c) != null && (Q = pVar.Q(str)) >= 1) {
            com.xunmeng.pinduoduo.app_default_home.util.i.s(this.b, Q, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20729).f1422a) {
            return;
        }
        if (this.aU == null) {
            br();
        }
        super.showErrorStateView(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, f7132a, false, 20826).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    public void t(boolean z, boolean z2, int i, boolean z3, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0), map}, this, f7132a, false, 20681).f1422a) {
            return;
        }
        PLog.logI("PddHome.DefaultHomeFragment", "doBackRefreshByStrategy(), isTopStrategy = " + z, "0");
        o(z, 0, false, z3);
        q(z2, i, map);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7132a, false, 20649).f1422a) {
            return;
        }
        this.aA.D(Integer.valueOf(com.xunmeng.pinduoduo.app_default_home.util.i.k(i)));
    }

    public void u(boolean z, boolean z2, int i) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i)}, this, f7132a, false, 20685).f1422a) {
            return;
        }
        r(z, z2, i, true);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void w(int i, HttpError httpError, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, new Integer(i2)}, this, f7132a, false, 20712).f1422a) {
            return;
        }
        this.aA.m(false);
        if (!isAdded()) {
            return;
        }
        if (this.ay) {
            showServerErrorToast();
        }
        bq(this.ax, i);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void x(Exception exc, int i) {
        if (com.android.efix.d.c(new Object[]{exc, new Integer(i)}, this, f7132a, false, 20713).f1422a) {
            return;
        }
        this.aA.m(false);
        if (!isAdded()) {
            return;
        }
        if (this.ay) {
            showNetworkErrorToast();
        }
        bq(this.ax, -1);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void y(String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20714).f1422a || !isAdded() || !com.xunmeng.pinduoduo.app_default_home.util.c.b()) {
            return;
        }
        this.aT++;
        p pVar = this.c;
        if (pVar != null && pVar.w()) {
            this.au.g(this, str, str2, z);
        }
        bm();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void z(HomePageData homePageData, boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{homePageData, new Byte(z ? (byte) 1 : (byte) 0), str}, this, f7132a, false, 20715).f1422a) {
            return;
        }
        PLog.logI("PddHome.DefaultHomeFragment", "onLoadHomeHeaderSuccess, fromCache:" + z, "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_load_data_end");
        if (this.c == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000728T", "0");
        } else if (!isAdded()) {
            this.aA.Y(true);
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007293", "0");
        } else if (z && !this.c.x()) {
        } else {
            this.aA.u(str);
            this.c.D(homePageData, z);
            if (!z && BottomTipPresenter.isSupportBottomTip()) {
                if (homePageData.bottomTipEntity != null) {
                    if (this.aP == null) {
                        this.aP = new BottomTipPresenter(this);
                    }
                    this.aP.bindData(homePageData);
                } else {
                    BottomTipPresenter bottomTipPresenter = this.aP;
                    if (bottomTipPresenter != null) {
                        bottomTipPresenter.bindData(homePageData);
                    }
                }
            }
            com.xunmeng.pinduoduo.app_default_home.c.f7122a = homePageData.isGrayMode();
            C(homePageData.home_screen_skin);
            bo(z);
            if (homePageData.isNewUser() && !z) {
                bw();
            }
            if (!z && !com.aimi.android.common.auth.b.S() && com.xunmeng.pinduoduo.home.base.util.a.a()) {
                if (com.xunmeng.pinduoduo.app_default_home.e.a.b().g()) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Home, "DefaultHomeFragmentDouble#onLoadHomeHeaderSuccess", e.f7156a);
                }
                com.xunmeng.pinduoduo.app_default_home.e.a.b().h(this.c.N(), this.c.O(), getActivity(), this.aE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac() {
        if (this.c != null) {
            HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
            if (homePageData != null) {
                this.c.D(homePageData, homePageData.fromCache);
            }
            this.c.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072bc", "0");
        if (isAdded()) {
            this.aA.D(18);
            this.aA.F(13);
            bj();
            bc();
            bx();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai() {
        com.xunmeng.pinduoduo.app_default_home.a.e.a aVar = this.aI;
        if (aVar != null && com.aimi.android.common.auth.b.K()) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean al() {
        p pVar = this.c;
        if (pVar != null && pVar.F()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void v(HomeBodyData homeBodyData, int i, String str, boolean z, String str2, boolean z2) {
        List<HomeBodyEntity> emptyList;
        boolean z3;
        HomeBodyExt homeBodyExt;
        JsonObject jsonObject;
        if (com.android.efix.d.c(new Object[]{homeBodyData, new Integer(i), str, new Byte(z ? (byte) 1 : (byte) 0), str2, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f7132a, false, 20709).f1422a) {
            return;
        }
        PLog.logI("PddHome.DefaultHomeFragment", "onLoadHomeBodySuccess, fromCache:" + z, "0");
        if ((z && !this.c.w()) || !isAdded()) {
            return;
        }
        if (homeBodyData != null) {
            emptyList = homeBodyData.getBodyEntityList();
        } else {
            emptyList = Collections.emptyList();
        }
        if (i == 0 && !TextUtils.equals(str, this.aA.v())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && com.xunmeng.pinduoduo.aop_defensor.l.u(emptyList) == 0) {
            if (!z) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000728f", "0");
                com.xunmeng.pinduoduo.app_default_home.util.d.c(111, "first page empty", "PddHome.DefaultHomeFragment, org = " + str2 + ", homeBodyEntityList = " + emptyList);
            }
            bq(i, -1);
            return;
        }
        this.aA.j(true);
        com.xunmeng.pinduoduo.app_default_home.g gVar = this.aA;
        if (homeBodyData != null) {
            homeBodyExt = homeBodyData.getExt();
        } else {
            homeBodyExt = null;
        }
        gVar.W(homeBodyExt);
        PLog.logI("PddHome.DefaultHomeFragment", " homeBodyEntityList size  = " + com.xunmeng.pinduoduo.aop_defensor.l.u(emptyList), "0");
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(emptyList) > 0) {
            this.aA.w(str);
            this.ax = bn(emptyList) + i;
            this.c.E(homeBodyData, z3, this.aA.r(), str, z2, z);
            this.aA.s(false);
        }
        if (!z) {
            bs(this.aA.I(), str2);
            if (z3) {
                if (homeBodyData != null) {
                    jsonObject = homeBodyData.intelReqRule;
                } else {
                    jsonObject = null;
                }
                bt(str2, jsonObject);
            }
            this.aA.H(str2);
            if (homeBodyData != null) {
                if (com.xunmeng.pinduoduo.app_default_home.util.i.i(str2) || com.xunmeng.pinduoduo.app_default_home.util.i.j(str2)) {
                    this.aA.K(homeBodyData.getRefreshStrategy());
                }
                com.xunmeng.pinduoduo.app_default_home.entity.e preloadStrategy = homeBodyData.getPreloadStrategy();
                if (preloadStrategy != null && this.c != null && preloadStrategy.a() > 0) {
                    this.c.setPreLoadingOffset(preloadStrategy.a());
                }
            }
            if (com.aimi.android.common.auth.b.K() && this.aM == null) {
                this.aM = new com.xunmeng.pinduoduo.home.base.coupon.price.a(new com.xunmeng.basiccomponent.titan.push.b() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f7134a;

                    @Override // com.xunmeng.basiccomponent.titan.push.b
                    public boolean handleMessage(TitanPushMessage titanPushMessage) {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{titanPushMessage}, this, f7134a, false, 20469);
                        if (c.f1422a) {
                            return ((Boolean) c.b).booleanValue();
                        }
                        if (DefaultHomeFragmentDouble.this.isAdded()) {
                            DefaultHomeFragmentDouble.this.by();
                        } else if (DefaultHomeFragmentDouble.this.aM != null) {
                            DefaultHomeFragmentDouble.this.aM.c(true);
                        }
                        return false;
                    }
                });
            }
        }
        bq(i, 0);
        bm();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000728o", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad() {
        if (!isAdded()) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072bb", "0");
        ab();
        com.xunmeng.pinduoduo.app_default_home.d.b.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ag(TitanPushMessage titanPushMessage) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "DefaultHomeFragmentDouble#initNewCustomerViewModel", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.c

            /* renamed from: a  reason: collision with root package name */
            private final DefaultHomeFragmentDouble f7154a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7154a.ah();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7154a = this;
            }
        });
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ak(boolean z, int i, Map map) {
        if (!isAdded()) {
            return false;
        }
        if (z) {
            this.aA.D(Integer.valueOf(i));
            g(map);
        } else {
            bl(i);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.r
    public void B(String str, String str2) {
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public int L() {
        return this.ax;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.i
    public RecyclerView M() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void T() {
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cD() {
    }
}
