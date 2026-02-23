package com.xunmeng.pinduoduo.classification.fragment;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.classification.a.h;
import com.xunmeng.pinduoduo.classification.entity.BackSearchEntity;
import com.xunmeng.pinduoduo.classification.entity.PrimaryClassification;
import com.xunmeng.pinduoduo.classification.entity.TitleHeaderEntity;
import com.xunmeng.pinduoduo.classification.viewmodel.ClassificationViewModel;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ClassificationListFragment extends PDDTabChildFragment implements View.OnClickListener, BottomRecTitanPushListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.classification.c.a, com.xunmeng.pinduoduo.classification.c.e, com.xunmeng.pinduoduo.classification.f.b {
    private ImpressionTracker A;
    private long E;
    private String F;
    private BottomRecPriceInfoTitan H;
    private boolean I;
    public com.xunmeng.pinduoduo.classification.a.h f;
    private int n;
    private PrimaryClassification o;
    private String p;
    private ProductListView q;
    private View r;
    private LinearLayoutManager s;
    private com.xunmeng.pinduoduo.classification.g.e v;
    private com.xunmeng.pinduoduo.classification.g.a w;
    private ClassificationViewModel x;
    private ListIdProvider t = new CommonListIdProvider();
    private boolean y = false;
    private boolean z = false;
    private boolean B = false;
    public com.xunmeng.pinduoduo.classification.d.a g = new com.xunmeng.pinduoduo.classification.d.a();
    public com.xunmeng.pinduoduo.classification.h.a h = new com.xunmeng.pinduoduo.classification.h.a();
    private boolean C = false;
    private long D = 0;
    private boolean G = com.xunmeng.pinduoduo.classification.j.a.c();

    private void M(PrimaryClassification primaryClassification) {
        N(primaryClassification, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Boolean bool) {
        if (bool == null) {
            ProductListView productListView = this.q;
            if (productListView != null) {
                productListView.setPullRefreshEnabled(true);
                return;
            }
            return;
        }
        ProductListView productListView2 = this.q;
        if (productListView2 != null) {
            productListView2.setPullRefreshEnabled(!p.g(bool));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        k(null);
    }

    private void J(int i) {
        int f;
        PLog.logI("ClassificationListFragment", "enableBackSearch" + this.G, "0");
        if (this.G && (f = this.h.f()) >= 0 && i == this.h.h()) {
            BackSearchEntity backSearchEntity = new BackSearchEntity();
            backSearchEntity.setExposureIdx(f);
            backSearchEntity.setClickGoodsId(this.g.c());
            this.h.j(backSearchEntity, false);
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "back_search", String.valueOf(true));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exposure_idx", String.valueOf(f));
            String clickGoodsId = backSearchEntity.getClickGoodsId();
            if (clickGoodsId == null) {
                clickGoodsId = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "click_goods_id", clickGoodsId);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "discard_flag", String.valueOf(backSearchEntity.isDiscardFlag()));
            k(hashMap);
        }
    }

    private void K() {
        if (this.H == null) {
            BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(this);
            this.H = bottomRecPriceInfoTitan;
            bottomRecPriceInfoTitan.d();
        }
    }

    private void N(PrimaryClassification primaryClassification, boolean z) {
        if (primaryClassification == null) {
            com.xunmeng.pinduoduo.classification.j.c.a("processClassificationData with null;isRefresh=" + z + "call stack=" + Arrays.toString(Thread.currentThread().getStackTrace()));
            return;
        }
        if (!primaryClassification.getChildrenList().isEmpty()) {
            primaryClassification.getChildrenList().removeAll(Collections.singleton(null));
        }
        if (!primaryClassification.getBrandList().isEmpty()) {
            primaryClassification.getBrandList().removeAll(Collections.singleton(null));
        }
        List<Object> listData = PrimaryClassification.getListData(this.n, primaryClassification);
        if (listData.isEmpty()) {
            return;
        }
        this.o = primaryClassification;
        if (!z && primaryClassification.needRefresh() && this.n != 0) {
            this.y = true;
            this.w.c(requestTag(), primaryClassification.getOptId(), this.p);
        }
        generateListId();
        this.f.setPreLoadingOffset(primaryClassification.getPreloadScreen());
        this.f.q(listData, z);
        this.v.g();
        onLoadMore();
    }

    private void O() {
        ProductListView productListView;
        ClassificationViewModel classificationViewModel = this.x;
        if (classificationViewModel != null) {
            classificationViewModel.d(true);
        }
        if (this.s.findLastCompletelyVisibleItemPosition() + 5 > this.f.r() && (productListView = this.q) != null) {
            productListView.scrollToPosition(this.f.r());
        }
        ProductListView productListView2 = this.q;
        if (productListView2 != null) {
            productListView2.smoothScrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.classification.c.a
    public void a(PrimaryClassification primaryClassification) {
        ClassificationViewModel classificationViewModel;
        ProductListView productListView = this.q;
        if (productListView != null) {
            productListView.stopRefresh();
        }
        boolean z = false;
        this.y = false;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 8);
        ClassificationViewModel classificationViewModel2 = this.x;
        if (classificationViewModel2 != null) {
            classificationViewModel2.h(com.xunmeng.pinduoduo.classification.j.b.a(primaryClassification.getBannerList(), 1));
        }
        if (hasBecomeVisible() && (classificationViewModel = this.x) != null) {
            if (com.xunmeng.pinduoduo.classification.j.b.a(primaryClassification.getBannerList(), 1) != null) {
                z = true;
            }
            classificationViewModel.j(z);
        }
        N(primaryClassification, true);
    }

    @Override // com.xunmeng.pinduoduo.classification.c.a
    public void b(int i) {
        ProductListView productListView = this.q;
        if (productListView != null) {
            productListView.stopRefresh();
        }
        if (NewAppConfig.debuggable()) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_classification_refresh_error));
        }
    }

    @Override // com.xunmeng.pinduoduo.classification.c.e
    public void c(boolean z) {
        this.f.stopLoadingMore(false);
        com.xunmeng.pinduoduo.classification.a.h hVar = this.f;
        hVar.setHasMorePage(hVar.t());
    }

    @Override // com.xunmeng.pinduoduo.classification.c.e
    public void d(boolean z, int i, String str, List<com.xunmeng.pinduoduo.classification.entity.i> list) {
        this.f.setHasMorePage(z);
        this.f.stopLoadingMore(true);
        if (i == 1 && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            TitleHeaderEntity titleHeaderEntity = new TitleHeaderEntity();
            if (TextUtils.isEmpty(str)) {
                str = ImString.getString((int) R.string.app_classification_rec_goods_title);
            }
            titleHeaderEntity.setOptName(str);
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, titleHeaderEntity);
        }
        this.f.s(list);
    }

    @Override // com.xunmeng.pinduoduo.classification.f.b
    public void e() {
        ProductListView productListView;
        ProductListView productListView2;
        if (this.o == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000735h", "0");
            return;
        }
        ClassificationViewModel classificationViewModel = this.x;
        if (classificationViewModel != null) {
            classificationViewModel.d(true);
        }
        boolean z = false;
        if (this.s.findFirstCompletelyVisibleItemPosition() == 0) {
            ClassificationViewModel classificationViewModel2 = this.x;
            if (classificationViewModel2 != null) {
                z = p.g(classificationViewModel2.a().getValue());
            }
            Boolean valueOf = Boolean.valueOf(z);
            if ((valueOf == null || !p.g(valueOf)) && (productListView2 = this.q) != null) {
                productListView2.manuallyPullRefresh();
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.o.getChildrenList()) <= 3) {
            ProductListView productListView3 = this.q;
            if (productListView3 != null) {
                productListView3.scrollToPosition(0);
            }
        } else {
            if (this.s.findLastVisibleItemPosition() > 15 && (productListView = this.q) != null) {
                productListView.scrollToPosition(15);
            }
            ProductListView productListView4 = this.q;
            if (productListView4 != null) {
                productListView4.smoothScrollToPosition(0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void generateListId() {
        this.t.generateListId();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        return this.t.getListId();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000734M", "0");
        if (this.rootView != null) {
            this.B = true;
            ProductListView productListView = this.q;
            if (productListView != null) {
                productListView.stopRefresh();
            }
            if (this.o == null) {
                com.xunmeng.pinduoduo.classification.j.c.a("initView() tabPos=" + this.n + ";entity==null;optId=" + this.F);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    i(arguments.getInt("tab_pos"));
                }
            }
            return this.rootView;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i(arguments2.getInt("tab_pos"));
        }
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0177, viewGroup, false);
        L(this.rootView);
        return this.rootView;
    }

    public void j() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(BotMessageConstants.APP_GO_TO_BACK);
        arrayList.add("message_pay_result");
        registerEvent(arrayList);
    }

    public void k(Map<String, String> map) {
        if (!this.y && this.z) {
            ClassificationViewModel classificationViewModel = this.x;
            if (classificationViewModel != null && (!classificationViewModel.E() || !this.I)) {
                this.f.setHasMorePage(true);
                this.f.stopLoadingMore(true);
                return;
            }
            this.v.h(requestTag(), this.F, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i, Goods goods) {
        this.g.a(true);
        this.g.b(goods);
        J(2);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        if (i > this.f.r()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.r) {
            O();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (this.n == 0) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof com.xunmeng.pinduoduo.classification.f.a) {
                ((com.xunmeng.pinduoduo.classification.f.a) parentFragment).d();
            }
        } else {
            this.w.c(requestTag(), this.F, this.p);
        }
        ClassificationViewModel classificationViewModel = this.x;
        if (classificationViewModel != null) {
            classificationViewModel.f(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.APP_GO_TO_BACK, message0.name)) {
            this.C = true;
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        this.f.p();
    }

    private void L(View view) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.r = view.findViewById(R.id.pdd_res_0x7f090856);
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f090d09);
        this.q = productListView;
        com.xunmeng.pinduoduo.classification.a.h hVar = new com.xunmeng.pinduoduo.classification.a.h(context, productListView, this.t, this);
        this.f = hVar;
        hVar.setHasMorePage(true);
        this.f.u(this.n);
        this.f.setOnBindListener(this);
        this.f.k(this.h);
        this.f.h(new h.b(this) { // from class: com.xunmeng.pinduoduo.classification.fragment.b
            private final ClassificationListFragment b;

            @Override // com.xunmeng.pinduoduo.classification.a.h.b
            public void a(int i, Goods goods) {
                this.b.l(i, goods);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        ProductListView productListView2 = this.q;
        if (productListView2 != null) {
            productListView2.setAdapter(this.f);
        }
        this.f.setOnLoadMoreListener(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.s = linearLayoutManager;
        ProductListView productListView3 = this.q;
        if (productListView3 != null) {
            productListView3.setLayoutManager(linearLayoutManager);
            this.q.setOnRefreshListener(this);
            this.q.addItemDecoration(new h.a(this.f));
            this.q.setItemAnimator(null);
        }
        this.v = new com.xunmeng.pinduoduo.classification.g.e(this);
        this.w = new com.xunmeng.pinduoduo.classification.g.a(this);
        ProductListView productListView4 = this.q;
        com.xunmeng.pinduoduo.classification.a.h hVar2 = this.f;
        RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(productListView4, hVar2, hVar2);
        recyclerViewTrackableManager.setOnScreenCalculator(new com.xunmeng.pinduoduo.classification.i.g());
        this.A = new ImpressionTracker(recyclerViewTrackableManager);
        this.r.setOnClickListener(this);
    }

    public void i(int i) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        ClassificationViewModel classificationViewModel = (ClassificationViewModel) ViewModelProviders.of(activity).get(ClassificationViewModel.class);
        this.x = classificationViewModel;
        classificationViewModel.a().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.classification.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final ClassificationListFragment f13289a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f13289a.m((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13289a = this;
            }
        });
        this.E = this.x.C();
        this.n = i;
        PrimaryClassification s = this.x.s(i);
        if (s != null) {
            this.o = s;
            this.z = s.needLoadRecGoods();
            this.F = s.getOptId();
        } else {
            com.xunmeng.pinduoduo.classification.j.c.a("tabPos=" + i + ";entity==null;optId=" + this.F + ";classificationListSize" + com.xunmeng.pinduoduo.aop_defensor.l.u(this.x.r()));
        }
        this.p = this.x.v();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000734X", "0");
        if (this.B) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ClassificationViewModel classificationViewModel = (ClassificationViewModel) ViewModelProviders.of(activity).get(ClassificationViewModel.class);
                if (!classificationViewModel.A(this.D)) {
                    return;
                }
                this.D = classificationViewModel.z();
            }
            i(this.n);
        }
        M(this.o);
        K();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        boolean z2;
        super.onBecomeVisible(z);
        this.I = z;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        ClassificationViewModel classificationViewModel = (ClassificationViewModel) ViewModelProviders.of(activity).get(ClassificationViewModel.class);
        if (z && classificationViewModel.D(this.E)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = classificationViewModel.C();
        com.xunmeng.pinduoduo.classification.i.l.q(this.A, z, z2);
        if (!this.f.t() && this.v.j()) {
            onLoadMore();
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImpressionTracker impressionTracker = this.A;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.H;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
        }
        this.g.e();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.g.d(this.C)) {
            J(1);
        }
        this.C = false;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        com.xunmeng.pinduoduo.classification.i.l.p(this.A, z);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
