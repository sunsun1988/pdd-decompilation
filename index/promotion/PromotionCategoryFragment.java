package com.xunmeng.pinduoduo.index.promotion;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.j;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.home.api.IHomePageBasic;
import com.xunmeng.pinduoduo.home.base.c.b;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import com.xunmeng.pinduoduo.home.base.d.e;
import com.xunmeng.pinduoduo.home.base.util.SafeStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.home.base.util.f;
import com.xunmeng.pinduoduo.index.promotion.b;
import com.xunmeng.pinduoduo.index.ui.r;
import com.xunmeng.pinduoduo.index.ui.s;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.p;
import com.xunmeng.pinduoduo.widget.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PromotionCategoryFragment extends PDDTabChildFragment<b.a> implements View.OnClickListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, b.a, b.InterfaceC0691b, p {
    private ProductListView o;
    private a p;
    private View q;
    private ImpressionTracker r;
    private b.a s;
    private com.xunmeng.pinduoduo.home.base.coupon.price.a v;
    private String w;
    private String x;
    private final r t = new r();
    private int y = 1;

    private void D() {
        E(null, true);
    }

    private void G() {
        f(null);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        g(null, 1);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (i != -1) {
            if (i == 0) {
                this.t.e(10);
                return;
            }
            return;
        }
        this.t.e(14);
    }

    private void A() {
        ProductListView productListView = this.o;
        if (productListView != null && this.p != null) {
            productListView.scrollToPosition(20);
            this.o.smoothScrollToPosition(0);
        }
    }

    private void B(int i) {
        if (this.t.b() == 0) {
            showErrorStateView(i);
        }
    }

    private void E(Map<String, String> map, boolean z) {
        boolean z2;
        if (this.t.b() == 0) {
            generateListId();
            if (!this.t.p()) {
                if (z && isAdded()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    showLoading(com.pushsdk.a.d, new String[0]);
                } else {
                    hideLoading();
                }
            }
        }
        if (this.s != null) {
            HashMap hashMap = new HashMap();
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(map);
            }
            this.t.C(true);
            this.t.w(false);
            b.a aVar = this.s;
            r rVar = this.t;
            aVar.a(this, rVar, rVar.b(), this.y, hashMap, this.w, this.x);
        }
    }

    private void F(boolean z, boolean z2) {
        this.t.C(false);
        a aVar = this.p;
        if (aVar != null) {
            aVar.stopLoadingMore(z2);
        }
        ProductListView productListView = this.o;
        if (productListView != null) {
            productListView.stopRefresh();
        }
        if (z) {
            hideLoading();
        }
    }

    private void H() {
        View view = this.q;
        if (view == null) {
            return;
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(f.f16369a + 17);
        l.T(this.q, 0);
    }

    private void I() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073LM", "0");
        NewEventTrackerUtils.with(this).pageElSn(2486789).appendSafely("page_scene", "big_promotion_home_tab").impr().track();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.p != null && this.s != null) {
            ArrayList arrayList = new ArrayList(this.p.p());
            if (l.u(arrayList) > 0) {
                this.s.b(this, this.t, getListId(), arrayList);
            } else {
                this.t.e(20);
                G();
            }
        }
        com.xunmeng.pinduoduo.home.base.coupon.price.a aVar = this.v;
        if (aVar != null) {
            aVar.c(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void U() {
        ProductListView productListView = this.o;
        if (productListView == null) {
            return;
        }
        if (s.g(productListView) == 0) {
            this.o.passivePullRefresh(2);
        } else {
            this.o.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.InterfaceC0691b
    public void b(int i, PromotionCategoryApi promotionCategoryApi, boolean z, String str) {
        boolean z2;
        PLog.logI("PromotionCategoryFragment", "showLoadDataSuccess(), fromCache = " + z + ", offset = " + i, "0");
        if (promotionCategoryApi != null && isAdded()) {
            if (!z) {
                this.t.K(promotionCategoryApi.getOrg());
                if (com.aimi.android.common.auth.b.K() && this.v == null) {
                    this.v = new com.xunmeng.pinduoduo.home.base.coupon.price.a(new com.xunmeng.basiccomponent.titan.push.b() { // from class: com.xunmeng.pinduoduo.index.promotion.PromotionCategoryFragment.1
                        @Override // com.xunmeng.basiccomponent.titan.push.b
                        public boolean handleMessage(TitanPushMessage titanPushMessage) {
                            if (PromotionCategoryFragment.this.isAdded()) {
                                PromotionCategoryFragment.this.K();
                                return false;
                            } else if (PromotionCategoryFragment.this.v != null) {
                                PromotionCategoryFragment.this.v.c(true);
                                return false;
                            } else {
                                return false;
                            }
                        }
                    });
                }
            }
            boolean z3 = false;
            if (this.t.H() != 0) {
                if (l()) {
                    J(this, 1, this.t.F(), this.t.H(), promotionCategoryApi.getOrg());
                }
                this.t.I(0);
            }
            this.t.E(System.currentTimeMillis());
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            F(z2, true);
            this.t.w(true);
            C();
            if (promotionCategoryApi.getGoodsList() != null) {
                this.t.M(str);
                this.t.o(l.u(promotionCategoryApi.getGoodsList()) + i);
                this.y++;
                a aVar = this.p;
                if (aVar != null) {
                    List<PromotionGoodsEntity> goodsList = promotionCategoryApi.getGoodsList();
                    if (i == 0) {
                        z3 = true;
                    }
                    aVar.k(goodsList, z3, promotionCategoryApi.isHasMore());
                    return;
                }
                return;
            }
            return;
        }
        PLog.logE("PromotionCategoryFragment", "response = " + promotionCategoryApi + ", isAdded = " + isAdded(), "0");
    }

    public void f(Map<String, String> map) {
        this.t.o(0);
        this.t.q(true);
        this.y = 1;
        E(map, true);
    }

    public void g(Map<String, String> map, int i) {
        if (this.t.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LB", "0");
            return;
        }
        a aVar = this.p;
        if (aVar != null && !aVar.getHasMorePage()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LK", "0");
            return;
        }
        E(map, false);
        this.t.I(i);
        this.t.G(System.currentTimeMillis());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        HashMap hashMap = new HashMap();
        ProductListView productListView = this.o;
        if (productListView != null) {
            l.I(hashMap, "scroll_y", String.valueOf(productListView.computeVerticalScrollOffset()));
            l.I(hashMap, "goods_last_request_time", String.valueOf(this.t.D()));
            l.I(hashMap, "carnival_id", this.x);
            l.I(hashMap, "promotion_id", this.w);
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        return this.t.O();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /* renamed from: h */
    public b.a createPresenter() {
        if (this.s == null) {
            this.s = new c();
        }
        return this.s;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView != null) {
            this.t.s(true);
            return this.rootView;
        }
        View d = e.d(requireActivity(), R.layout.pdd_res_0x7f0c02ab, -1, -1);
        if (d == null) {
            d = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02ab, (ViewGroup) null);
        }
        z(d);
        this.rootView = d;
        return d;
    }

    public boolean l() {
        a aVar = this.p;
        if (aVar != null && aVar.q()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073LL", "0");
        I();
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        View view = this.q;
        if (view != null) {
            if (i >= 20 && view.getVisibility() == 8) {
                H();
            } else if (i < 20 && this.q.getVisibility() == 0) {
                l.T(this.q, 8);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        this.t.e(Integer.valueOf(i));
        G();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073LA", "0");
        this.t.e(0);
        G();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        this.t.q(false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = l.i(str);
        if (i != -1443605460) {
            if (i == 997811965 && l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 && !this.t.v() && !this.t.p() && message0.payload.optBoolean("available")) {
                this.t.e(12);
                G();
                return;
            }
            return;
        }
        int optInt = message0.payload.optInt("type");
        if (optInt == 0 || optInt == 1) {
            if (isAdded()) {
                this.t.e(8);
                G();
                return;
            }
            this.t.z(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        this.t.e(13);
        D();
    }

    private void J(BaseFragment baseFragment, int i, long j, int i2, String str) {
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(baseFragment).pageElSn(5620612).append("network_status", j.l(baseFragment.getActivity()) ? 1 : 0).append("tab_scene", "1").append("loading_status", i).append("loading_scene", i2);
        if (i == 1) {
            append.append("loading_time", (Object) Long.valueOf(System.currentTimeMillis() - j));
            append.appendSafely("loading_org", str);
        }
        append.impr().track();
    }

    private void z(View view) {
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09126e);
        this.o = productListView;
        productListView.setItemAnimator(null);
        this.o.setLayoutManager(new SafeStaggeredGridLayoutManager(2, 1));
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            ((FrameLayout.LayoutParams) this.o.getLayoutParams()).topMargin = com.xunmeng.pinduoduo.home.base.b.a.b();
        }
        a aVar = new a(this, this.o, this.t);
        this.p = aVar;
        aVar.setPreLoading(true);
        this.o.addItemDecoration(this.p.j());
        this.p.setOnBindListener(this);
        this.o.setAdapter(this.p);
        this.o.setOnRefreshListener(this);
        ProductListView productListView2 = this.o;
        a aVar2 = this.p;
        this.r = new ImpressionTracker(new RecyclerViewTrackableManager(productListView2, aVar2, aVar2));
        this.p.setOnLoadMoreListener(this);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090856);
        this.q = findViewById;
        findViewById.setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment
    public void E_() {
        ProductListView productListView;
        a aVar;
        super.E_();
        if (!this.t.v()) {
            if (this.t.a() && this.t.r() && (aVar = this.p) != null) {
                aVar.notifyDataSetChanged();
            }
            this.t.e(6);
            D();
        } else if (this.t.y()) {
            this.t.e(8);
            G();
            this.t.z(false);
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.h() && (productListView = this.o) != null) {
            ((FrameLayout.LayoutParams) productListView.getLayoutParams()).topMargin = com.xunmeng.pinduoduo.home.base.b.a.b();
            com.xunmeng.pinduoduo.home.base.b.b.b().j();
        }
    }

    @Override // com.xunmeng.pinduoduo.home.base.c.b.a
    public void a(List<String> list) {
        boolean z;
        int i;
        if (!isAdded()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Me", "0");
            return;
        }
        if (list != null && list.contains(this.t.S())) {
            z = true;
        } else {
            z = false;
        }
        PLog.logD("PromotionCategoryFragment", "notifyPreloadTabChanged, enableAutoLoad = " + z, "0");
        if (z && !this.t.r() && !this.t.v()) {
            if (!getUserVisibleHint()) {
                r rVar = this.t;
                if (IHomePageBasic.b.f16339a.getCurrentTopTabType() == 1) {
                    i = 16;
                } else {
                    i = 15;
                }
                rVar.e(Integer.valueOf(i));
            } else {
                this.t.e(6);
            }
            D();
        }
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.InterfaceC0691b
    public void d(int i) {
        boolean z;
        if (!isAdded()) {
            return;
        }
        if (this.t.H() != 0) {
            if (l()) {
                J(this, 0, this.t.F(), this.t.H(), null);
            }
            this.t.I(0);
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        F(z, false);
        if (i == 0 && this.t.p()) {
            showNetworkErrorToast();
        }
        if (i == 0 && !this.t.p()) {
            if (getUserVisibleHint()) {
                B(-1);
            }
            this.t.w(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.InterfaceC0691b
    public void e(int i, HttpError httpError) {
        boolean z;
        if (!isAdded()) {
            return;
        }
        if (this.t.H() != 0) {
            if (l()) {
                J(this, 0, this.t.F(), this.t.H(), null);
            }
            this.t.I(0);
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        F(z, false);
        if (i == 0 && this.t.p()) {
            showNetworkErrorToast();
        }
        if (i == 0 && !this.t.p() && getUserVisibleHint()) {
            B(-1);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void generateListId() {
        String i;
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            i = uuid.replace("-", com.pushsdk.a.d);
            if (l.m(i) > 10) {
                i = i.b(i, 0, 10);
            }
        } else {
            i = h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
        }
        this.t.P(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        super.hideLoading();
        ProductListView productListView = this.o;
        if (productListView != null) {
            productListView.setPullRefreshEnabled(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.InterfaceC0691b
    public void i(CouponPriceInfo couponPriceInfo) {
        if (isAdded() && this.p != null) {
            Map<String, PriceInfo> goodsPriceMap = couponPriceInfo.getGoodsPriceMap();
            if (goodsPriceMap != null && l.M(goodsPriceMap) > 0) {
                this.p.r(goodsPriceMap);
                return;
            }
            this.t.e(20);
            G();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073M7", "0");
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.InterfaceC0691b
    public void k() {
        if (isAdded()) {
            this.t.e(20);
            G();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        if (getActivity() instanceof BaseActivity) {
            this.pageTitle = ImString.format(R.string.app_index_first_category_title, "-" + ImString.get(R.string.app_index_promotion_title));
        }
        if (!this.t.r() && com.xunmeng.pinduoduo.home.base.c.a.a().f(this.t.S())) {
            if (!getUserVisibleHint()) {
                r rVar = this.t;
                if (IHomePageBasic.b.f16339a.getCurrentTopTabType() == 1) {
                    i = 16;
                } else {
                    i = 15;
                }
                rVar.e(Integer.valueOf(i));
            } else {
                this.t.e(6);
            }
            D();
        }
        registerEvent(BotMessageConstants.NETWORK_STATUS_CHANGE);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
        if (z) {
            ImpressionTracker impressionTracker = this.r;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
            }
            com.xunmeng.pinduoduo.home.base.coupon.price.a aVar = this.v;
            if (aVar != null && aVar.b()) {
                K();
                return;
            }
            return;
        }
        a aVar2 = this.p;
        if (aVar2 != null && aVar2.l() != null) {
            this.p.l().i();
        }
        ImpressionTracker impressionTracker2 = this.r;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
        ProductListView productListView = this.o;
        if (productListView != null) {
            productListView.stopRefreshInstantly();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.pdd_res_0x7f090856 || aa.a()) {
            return;
        }
        A();
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.w = jSONObject.optString("promotion_id", com.pushsdk.a.d);
                this.x = jSONObject.optString("carnival_id", com.pushsdk.a.d);
            } catch (Exception unused) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073L9", "0");
            }
        }
        if (!TextUtils.isEmpty(this.w) && !TextUtils.isEmpty(this.x)) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.t.T(arguments.getString("tab_id", com.pushsdk.a.d));
            }
            com.xunmeng.pinduoduo.home.base.c.a.a().g(this);
            registerEvent(BotMessageConstants.LOGIN_STATUS_CHANGED);
            return;
        }
        ToastUtil.showToast(getContext(), ImString.get(R.string.app_index_opt_id_error));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.home.base.coupon.price.a aVar = this.v;
        if (aVar != null) {
            aVar.a();
            this.v = null;
        }
        ImpressionTracker impressionTracker = this.r;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        unRegisterEvent(BotMessageConstants.NETWORK_STATUS_CHANGE);
        ProductListView productListView = this.o;
        if (productListView != null) {
            productListView.setOnRefreshListener(null);
        }
        a aVar2 = this.p;
        if (aVar2 != null && aVar2.l() != null) {
            this.p.l().k();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, String... strArr) {
        super.showLoading(str, strArr);
        ProductListView productListView = this.o;
        if (productListView != null) {
            productListView.setPullRefreshEnabled(false);
        }
    }

    private void C() {
        dismissErrorStateView();
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void T() {
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cD() {
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cE() {
        q.c(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
