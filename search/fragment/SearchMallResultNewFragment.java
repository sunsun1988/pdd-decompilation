package com.xunmeng.pinduoduo.search.fragment;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Build;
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
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryEntity;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.m_0;
import com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment;
import com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView;
import com.xunmeng.pinduoduo.search.search_mall.SearchMallEventTrackInfoModel;
import com.xunmeng.pinduoduo.search.search_mall.SearchMallRequestController;
import com.xunmeng.pinduoduo.search.search_mall.f;
import com.xunmeng.pinduoduo.search.search_mall.j;
import com.xunmeng.pinduoduo.search.sort.a;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.SearchRequestParamsViewModel;
import com.xunmeng.pinduoduo.search.widgets.ResultListView;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchMallResultNewFragment extends BaseResultFragment implements View.OnClickListener, com.xunmeng.pinduoduo.popup.page.a, com.xunmeng.pinduoduo.search.k.n, SearchResultBarView.b, a.InterfaceC0834a {
    private final com.xunmeng.pinduoduo.search.viewmodel.a V;
    private boolean W;
    private int X;
    private int Y;
    private boolean Z;

    /* renamed from: a  reason: collision with root package name */
    List<String> f20188a;
    private com.xunmeng.pinduoduo.search.sort.p aA;
    private bf aa;
    private ResultListView ab;
    private com.xunmeng.pinduoduo.search.decoration.c ac;
    private com.xunmeng.pinduoduo.search.sort.a ad;
    private LinearLayoutManager ae;
    private com.xunmeng.pinduoduo.search.search_mall.e af;
    private ImpressionTracker ag;
    private com.xunmeng.pinduoduo.search.sort.v ah;
    private ListIdProvider ai;
    private com.xunmeng.pinduoduo.search.filter.g aj;
    private EventTrackInfoModel ak;
    private SearchMallRequestController al;
    private LiveDataBus am;
    private boolean an;
    private SearchRequestParamsViewModel ao;
    private FragmentActivity ap;
    private MainSearchViewModel aq;
    private int ar;
    private boolean as;
    private boolean at;
    private Observer<String> au;
    private f.d av;
    private BaseLoadingListAdapter.OnLoadMoreListener aw;
    private com.xunmeng.pinduoduo.search.k.j ax;
    private com.xunmeng.pinduoduo.search.search_mall.b.f ay;
    private com.xunmeng.pinduoduo.app_search_common.filter.h az;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Observer<String> {
        AnonymousClass1() {
        }

        @Override // android.arch.lifecycle.Observer
        /* renamed from: b */
        public void onChanged(String str) {
            if (!com.xunmeng.pinduoduo.util.x.c(SearchMallResultNewFragment.this)) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kb", "0");
            ThreadPool.getInstance().computeTask(ThreadBiz.Search, "SearchMallResultNewFragment#refreshAfterCoupon", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ap

                /* renamed from: a  reason: collision with root package name */
                private final SearchMallResultNewFragment.AnonymousClass1 f20222a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20222a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20222a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            if (com.xunmeng.pinduoduo.util.x.c(SearchMallResultNewFragment.this) && SearchMallResultNewFragment.this.af != null) {
                SearchMallResultNewFragment.this.af.p();
            }
        }
    }

    private void aL() {
        this.at = true;
        this.as = false;
    }

    public void o(com.xunmeng.pinduoduo.search.entity.r rVar) {
        Map<String, Object> af;
        String str;
        rVar.T(true);
        rVar.i(SearchSortType.DEFAULT.sort());
        if (TextUtils.isEmpty(rVar.I())) {
            EventTrackInfoModel eventTrackInfoModel = this.ak;
            if (eventTrackInfoModel != null) {
                str = eventTrackInfoModel.j();
            } else {
                str = com.pushsdk.a.d;
            }
            rVar.J(str);
        }
        if (this.ao != null && (af = rVar.af()) != null) {
            this.ao.b().putAll(af);
        }
        q(rVar);
    }

    public void q(com.xunmeng.pinduoduo.search.entity.r rVar) {
        r(rVar, null);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, LoadingType loadingType) {
        this.an = true;
        RecyclerView.Adapter aM = aM();
        if (aM != null && aM.getItemCount() <= 1 && !this.W) {
            loadingType = LoadingType.TRANSPARENT;
        }
        super.showLoading(str, loadingType);
        com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
        if (eVar != null) {
            eVar.g(true);
        }
    }

    private void aB(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.Z = bundle.getBoolean("is_immersive");
        if (com.xunmeng.pinduoduo.search.s.o.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ki", "0");
            com.xunmeng.pinduoduo.search.entity.r b = m_0.b(bundle);
            if (b != null && !TextUtils.isEmpty(b.k())) {
                b.h(1);
                SearchMallRequestController searchMallRequestController = this.al;
                if (searchMallRequestController != null) {
                    searchMallRequestController.w(b);
                }
            }
        }
    }

    private void aC() {
        this.aj.ag(this.ad);
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
        if (cVar != null) {
            this.aj.ah(cVar.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE(com.xunmeng.pinduoduo.search.entity.r rVar, String str, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_id", "6");
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "same_name_flip", str);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_name", str2);
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        if (eventTrackInfoModel != null) {
            str3 = eventTrackInfoModel.j();
        } else {
            str3 = com.pushsdk.a.d;
        }
        rVar.J(str3);
        r(rVar, hashMap);
    }

    private void aG(String str) {
        LiveDataBus liveDataBus = this.am;
        if (liveDataBus == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                LiveDataBus liveDataBus2 = (LiveDataBus) ViewModelProviders.of(activity).get(LiveDataBus.class);
                this.am = liveDataBus2;
                liveDataBus2.a("input_checkout", String.class).setValue(str);
                return;
            }
            return;
        }
        liveDataBus.a("input_checkout", String.class).setValue(str);
    }

    private void aI() {
        SearchResultBarView e;
        com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
        if (eVar != null && eVar.onLoadMoreListener == null) {
            this.af.setOnLoadMoreListener(this.aw);
        }
        ImpressionTracker impressionTracker = this.ag;
        if (impressionTracker != null && !impressionTracker.isStarted()) {
            this.ag.startTracking();
        }
        if (this.ad != null && (!this.V.J().z().c() || this.V.ai())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ad.itemView, 8);
        }
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
        if (cVar != null && (e = cVar.e()) != null) {
            e.setOnCameraClickListener(this);
            e.setCameraIconVisibility(0);
        }
    }

    private void aK(List<com.xunmeng.pinduoduo.search.search_mall.a> list) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            j.a h = ((com.xunmeng.pinduoduo.search.search_mall.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).h();
            if (h != null && com.xunmeng.pinduoduo.aop_defensor.l.R("1", h.h())) {
                h.c(false);
                com.xunmeng.pinduoduo.search.search_mall.a aVar = new com.xunmeng.pinduoduo.search.search_mall.a();
                if (this.at && i == 0) {
                    aVar.b(true);
                } else {
                    aVar.d(true);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.C(list, i, aVar);
                return;
            }
        }
    }

    private int aN() {
        if (this.Z) {
            return this.Y + this.X;
        }
        return this.Y;
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void A(com.xunmeng.pinduoduo.search.entity.r rVar, Exception exc) {
        String exc2;
        if (exc == null) {
            exc2 = "exception null";
        } else {
            exc2 = exc.toString();
        }
        PLog.logE("Search.SearchMallResultNewFragment", exc2, "0");
        com.xunmeng.pinduoduo.search.s.r.b(rVar, "search mall type", exc);
        if (rVar.a()) {
            aH();
            return;
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.ad;
        if (aVar != null) {
            aVar.L(false);
        }
        com.xunmeng.pinduoduo.app_search_common.d.i n = rVar.n();
        if (n != null) {
            n.a(false);
        }
        if (rVar.l() == 1) {
            showErrorStateView(-1);
            return;
        }
        com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
        if (eVar != null) {
            eVar.stopLoadingMore(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void B(com.xunmeng.pinduoduo.search.entity.r rVar) {
        SearchMallRequestController searchMallRequestController;
        com.xunmeng.pinduoduo.search.viewmodel.a.i = rVar;
        if (com.xunmeng.pinduoduo.search.s.o.e() && (searchMallRequestController = this.al) != null) {
            searchMallRequestController.w(rVar);
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.ad;
        if (aVar != null) {
            aVar.i();
        }
        hideLoading();
        SearchMallEventTrackInfoModel.p(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(SearchResultBarView searchResultBarView, final int i, int i2) {
        if (i2 * i == 0) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("SearchMallResultNewFragment#initViews", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.search.fragment.ao

                /* renamed from: a  reason: collision with root package name */
                private final SearchMallResultNewFragment f20221a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20221a.F(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20221a = this;
                    this.b = i;
                }
            });
        }
        if (searchResultBarView != null) {
            searchResultBarView.setBackgroundColorWithAlphaChange(i);
        }
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
        if (cVar != null) {
            cVar.p(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.BaseResultFragment
    public boolean e() {
        String str;
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        if (eventTrackInfoModel != null) {
            str = eventTrackInfoModel.k();
        } else {
            str = null;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("1", str) && !this.an) {
            return false;
        }
        return true;
    }

    public void k(com.xunmeng.pinduoduo.search.decoration.c cVar) {
        this.ac = cVar;
        SearchResultBarView e = cVar.e();
        if (e != null) {
            e.setOnSearchListener(this);
            e.setOnCameraClickListener(this);
        }
    }

    public void l() {
        ArrayList arrayList = new ArrayList(5);
        this.f20188a = arrayList;
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        this.f20188a.add(BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES);
        registerEvent(this.f20188a);
    }

    public void n(View view) {
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
        if (cVar == null) {
            return;
        }
        SearchDecoratedBoard a2 = cVar.a();
        this.c = view.findViewById(R.id.pdd_res_0x7f090856);
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = (ScrollingWrapperVerticalView) view.findViewById(R.id.pdd_res_0x7f0914bf);
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof NewBaseResultFragment) && ((NewBaseResultFragment) parentFragment).l()) {
            com.xunmeng.pinduoduo.search.decoration.b.c(view, a2, scrollingWrapperVerticalView, this.X);
        }
        a2.setImmersive(this.Z);
        final SearchResultBarView e = this.ac.e();
        a2.setOnBgAlphaChangeListener(new SearchDecoratedBoard.a(this, e) { // from class: com.xunmeng.pinduoduo.search.fragment.am
            private final SearchMallResultNewFragment b;
            private final SearchResultBarView c;

            @Override // com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard.a
            public void a(int i, int i2) {
                this.b.E(this.c, i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = e;
            }
        });
        if (e != null) {
            e.setOnSearchListener(this);
        }
        if (this.c != null) {
            this.c.setOnClickListener(this);
        }
        View findViewById = a2.findViewById(R.id.pdd_res_0x7f0914d2);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        aD(view);
        ResultListView resultListView = this.ab;
        com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
        this.ag = new ImpressionTracker(new RecyclerViewTrackableManager(resultListView, eVar, eVar));
        if (this.ab != null) {
            com.xunmeng.pinduoduo.search.sort.v vVar = new com.xunmeng.pinduoduo.search.sort.v(this.ab, a2, this.V, this.aj, this.X, aN());
            this.ah = vVar;
            scrollingWrapperVerticalView.setOnScrollChangeListener(vVar);
            this.ab.addOnScrollListener(this.ah);
            com.xunmeng.pinduoduo.search.sort.a aVar = new com.xunmeng.pinduoduo.search.sort.a(view.findViewById(R.id.pdd_res_0x7f091575), this.V, this.ax, this.ah, this.az, this, this, 2);
            this.ad = aVar;
            this.ah.h(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        boolean z = true;
        if (i != -667104719) {
            if (i == 997811965 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES)) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 && message0.payload.optInt("type") == 0 && this.W) {
                q(com.xunmeng.pinduoduo.search.viewmodel.a.i);
                this.W = false;
            }
        } else if (this.W) {
            if (message0.payload.optInt("is_success") != 1) {
                z = false;
            }
            if (z) {
                q(com.xunmeng.pinduoduo.search.viewmodel.a.i);
                this.W = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        q(com.xunmeng.pinduoduo.search.viewmodel.a.i);
    }

    public void p(com.xunmeng.pinduoduo.search.entity.r rVar) {
        String str;
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        String str2 = com.pushsdk.a.d;
        if (eventTrackInfoModel != null) {
            str = eventTrackInfoModel.h();
        } else {
            str = com.pushsdk.a.d;
        }
        rVar.f(str);
        EventTrackInfoModel eventTrackInfoModel2 = this.ak;
        if (eventTrackInfoModel2 != null) {
            str2 = eventTrackInfoModel2.j();
        }
        rVar.J(str2);
        q(rVar);
    }

    public void r(com.xunmeng.pinduoduo.search.entity.r rVar, Map<String, String> map) {
        com.xunmeng.pinduoduo.search.decoration.c cVar;
        Map<String, Object> af;
        if (this.ao != null && (af = rVar.af()) != null) {
            this.ao.b().putAll(af);
        }
        if (!rVar.ah()) {
            EventTrackInfoModel eventTrackInfoModel = this.ak;
            if (eventTrackInfoModel != null) {
                eventTrackInfoModel.c(rVar.m());
            }
            showLoading(com.pushsdk.a.d, LoadingType.BLACK);
            aL();
        }
        if (rVar.S()) {
            String k = rVar.k();
            EventTrackInfoModel eventTrackInfoModel2 = this.ak;
            if (eventTrackInfoModel2 != null) {
                eventTrackInfoModel2.b(k);
                this.ak.d(rVar.I());
                this.ak.g("mall");
            }
            if (rVar.M() && (cVar = this.ac) != null && k != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(k, cVar.j())) {
                this.ac.g(k);
            }
            if (this.am != null) {
                if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
                    this.am.a("opt_history_save", SearchHistoryEntity.class).setValue(new SearchHistoryEntity(k, k, 2));
                } else {
                    this.am.a("history_save", String.class).setValue(k);
                }
            }
            if (this.ac != null) {
                hideSoftInputFromWindow(getContext(), this.ac.e());
            }
            aI();
        }
        com.xunmeng.pinduoduo.search.viewmodel.a.i = rVar;
        HashMap hashMap = null;
        if (!rVar.S()) {
            rVar.aa(this.aj.ae());
            hashMap = new HashMap(4);
            if (rVar.ab()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "filter", this.aj.V(rVar));
            }
            if (map != null) {
                hashMap.putAll(map);
            }
        }
        SearchMallRequestController searchMallRequestController = this.al;
        if (searchMallRequestController != null) {
            searchMallRequestController.u(rVar, hashMap);
        }
    }

    public String v() {
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        if (eventTrackInfoModel == null) {
            return SearchSortType.DEFAULT.sort();
        }
        String i = eventTrackInfoModel.i();
        if (TextUtils.isEmpty(i)) {
            return SearchSortType.DEFAULT.sort();
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void w(int i, com.xunmeng.pinduoduo.search.entity.r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map) {
        com.xunmeng.pinduoduo.search.search_mall.e eVar;
        if (jVar != null && this.ar != -1 && (eVar = this.af) != null) {
            eVar.c(jVar.d(), this.ar);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void y(com.xunmeng.pinduoduo.search.entity.r rVar) {
        SearchMallRequestController searchMallRequestController;
        com.xunmeng.pinduoduo.search.viewmodel.a.i = rVar;
        if (com.xunmeng.pinduoduo.search.s.o.e() && (searchMallRequestController = this.al) != null) {
            searchMallRequestController.w(rVar);
        }
        hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void z(int i, com.xunmeng.pinduoduo.search.entity.r rVar, HttpError httpError) {
        String error_msg;
        com.xunmeng.pinduoduo.search.s.r.a(rVar, "search mall type", httpError, i);
        if (rVar.a()) {
            aH();
            return;
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.ad;
        int i2 = 0;
        if (aVar != null) {
            aVar.L(false);
        }
        if (httpError == null) {
            error_msg = com.pushsdk.a.d;
        } else {
            error_msg = httpError.getError_msg();
        }
        if (error_msg == null) {
            error_msg = "Http error content is null.";
        }
        PLog.logI("Search.SearchMallResultNewFragment", error_msg, "0");
        com.xunmeng.pinduoduo.app_search_common.d.i n = rVar.n();
        if (n != null) {
            n.a(false);
        }
        if (httpError != null) {
            i2 = httpError.getError_code();
        }
        boolean a2 = com.xunmeng.pinduoduo.search.s.m.a(i, i2);
        this.W = a2;
        if (a2) {
            i = i2;
        }
        showErrorStateView(i);
    }

    public SearchMallResultNewFragment() {
        com.xunmeng.pinduoduo.search.viewmodel.a aVar = new com.xunmeng.pinduoduo.search.viewmodel.a();
        this.V = aVar;
        this.W = false;
        this.ai = new com.xunmeng.pinduoduo.search.s.s();
        this.aj = aVar.J();
        this.an = false;
        this.ar = -1;
        this.as = false;
        this.at = true;
        this.au = new AnonymousClass1();
        this.av = new f.d() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment.2
            @Override // com.xunmeng.pinduoduo.search.search_mall.f.d
            public void b(int i, j.a aVar2) {
                String str;
                SearchMallResultNewFragment.this.ar = i;
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                EventTrackInfoModel eventTrackInfoModel = SearchMallResultNewFragment.this.ak;
                String str2 = com.pushsdk.a.d;
                if (eventTrackInfoModel != null) {
                    str = SearchMallResultNewFragment.this.ak.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r H = e.f(str).H("mall");
                if (SearchMallResultNewFragment.this.ak != null) {
                    str2 = SearchMallResultNewFragment.this.ak.i();
                }
                com.xunmeng.pinduoduo.search.entity.r i2 = H.i(str2);
                i2.b(true);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(aVar2.p()) > 0) {
                    SearchMallResultNewFragment.this.aE(i2, aVar2.n(), ((com.xunmeng.pinduoduo.search.common_mall.ui_tag.g) com.xunmeng.pinduoduo.aop_defensor.l.y(aVar2.p(), 0)).g());
                }
            }

            @Override // com.xunmeng.pinduoduo.search.search_mall.f.d
            public void c() {
                if (SearchMallResultNewFragment.this.am != null) {
                    SearchMallResultNewFragment.this.am.a("refresh_sug_data", String.class).setValue("mall");
                }
            }
        };
        this.aw = new BaseLoadingListAdapter.OnLoadMoreListener() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment.3
            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void onLoadMore() {
                String str;
                String str2;
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                EventTrackInfoModel eventTrackInfoModel = SearchMallResultNewFragment.this.ak;
                String str3 = com.pushsdk.a.d;
                if (eventTrackInfoModel != null) {
                    str = SearchMallResultNewFragment.this.ak.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r H = e.f(str).H("mall");
                if (SearchMallResultNewFragment.this.ak != null) {
                    str2 = SearchMallResultNewFragment.this.ak.i();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r i = H.i(str2);
                if (SearchMallResultNewFragment.this.ak != null) {
                    str3 = SearchMallResultNewFragment.this.ak.j();
                }
                SearchMallResultNewFragment.this.aF(i.J(str3));
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void tellLoadMoreScene(int i) {
                BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
            }
        };
        this.ax = new com.xunmeng.pinduoduo.search.k.j() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment.4
            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void a(String str, com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                String str2;
                String str3;
                if (SearchMallResultNewFragment.this.ak != null) {
                    str2 = SearchMallResultNewFragment.this.ak.i();
                } else {
                    str2 = null;
                }
                if (TextUtils.equals(str2, str)) {
                    return;
                }
                SearchMallResultNewFragment.this.aJ(str);
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                if (SearchMallResultNewFragment.this.ak != null) {
                    str3 = SearchMallResultNewFragment.this.ak.h();
                } else {
                    str3 = com.pushsdk.a.d;
                }
                SearchMallResultNewFragment.this.p(e.f(str3).H("mall").i(str).r(1).j(iVar));
            }

            @Override // com.xunmeng.pinduoduo.search.k.j
            public void e(int i, com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                String str;
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                EventTrackInfoModel eventTrackInfoModel = SearchMallResultNewFragment.this.ak;
                String str2 = com.pushsdk.a.d;
                if (eventTrackInfoModel != null) {
                    str = SearchMallResultNewFragment.this.ak.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r H = e.f(str).H("mall");
                if (SearchMallResultNewFragment.this.ak != null) {
                    str2 = SearchMallResultNewFragment.this.ak.i();
                }
                SearchMallResultNewFragment.this.p(H.i(str2).j(iVar).r(i));
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void b(com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                com.xunmeng.pinduoduo.search.k.k.a(this, iVar);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void c() {
                com.xunmeng.pinduoduo.app_search_common.d.d.a(this);
            }
        };
        this.ay = new com.xunmeng.pinduoduo.search.search_mall.b.f(this) { // from class: com.xunmeng.pinduoduo.search.fragment.al
            private final SearchMallResultNewFragment b;

            @Override // com.xunmeng.pinduoduo.search.search_mall.b.f
            public void a(String str) {
                this.b.G(str);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        this.az = new com.xunmeng.pinduoduo.app_search_common.filter.h() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment.5
            @Override // com.xunmeng.pinduoduo.app_search_common.filter.h
            public void a(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
                String str;
                String str2;
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                EventTrackInfoModel eventTrackInfoModel = SearchMallResultNewFragment.this.ak;
                String str3 = com.pushsdk.a.d;
                if (eventTrackInfoModel != null) {
                    str = SearchMallResultNewFragment.this.ak.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r H = e.f(str).H("mall");
                if (SearchMallResultNewFragment.this.ak != null) {
                    str2 = SearchMallResultNewFragment.this.ak.i();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r i = H.i(str2);
                if (SearchMallResultNewFragment.this.ak != null) {
                    str3 = SearchMallResultNewFragment.this.ak.j();
                }
                SearchMallResultNewFragment.this.p(i.J(str3));
            }
        };
        this.aA = new com.xunmeng.pinduoduo.search.sort.p() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchMallResultNewFragment.6
            @Override // com.xunmeng.pinduoduo.search.sort.p
            public void b(View view) {
                boolean z;
                if (SearchMallResultNewFragment.this.ad == null) {
                    return;
                }
                if (!SearchMallResultNewFragment.this.V.ai() && SearchMallResultNewFragment.this.V.J().z().c()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchMallResultNewFragment.this.ad.itemView, 8);
                } else if (SearchMallResultNewFragment.this.ad.itemView.getVisibility() != 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchMallResultNewFragment.this.ad.itemView, 0);
                }
                if (SearchMallResultNewFragment.this.ac != null && SearchMallResultNewFragment.this.ah != null) {
                    SearchMallResultNewFragment.this.ah.n(SearchMallResultNewFragment.this.ac.a().getScrollY());
                }
            }

            @Override // com.xunmeng.pinduoduo.search.sort.p
            public void c(View view) {
            }
        };
    }

    private void aD(View view) {
        ResultListView resultListView = (ResultListView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.ab = resultListView;
        if (resultListView != null) {
            resultListView.setItemAnimator(null);
            this.ab.setRecycledViewPool(com.xunmeng.pinduoduo.search.s.l.b());
            this.ab.addOnScrollListener(new com.xunmeng.pinduoduo.app_search_common.g.f());
            this.ab.setHasFixedSize(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.ap);
        this.ae = linearLayoutManager;
        linearLayoutManager.setItemPrefetchEnabled(true);
        ResultListView resultListView2 = this.ab;
        if (resultListView2 != null) {
            resultListView2.setLayoutManager(this.ae);
        }
        com.xunmeng.pinduoduo.search.search_mall.e eVar = new com.xunmeng.pinduoduo.search.search_mall.e(this.ap, this, this.ab, this.V, aN());
        this.af = eVar;
        eVar.d(this.ai);
        this.af.setOnBindListener(this.d);
        this.af.k(this.ay);
        this.af.h(this.av);
        ResultListView resultListView3 = this.ab;
        if (resultListView3 != null) {
            resultListView3.setAdapter(this.af);
        }
        this.af.m(this.aA);
        this.af.l(this.ah);
        this.af.setRecyclerView(this.ab);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aF(com.xunmeng.pinduoduo.search.entity.r rVar) {
        String str;
        rVar.i(v());
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        if (eventTrackInfoModel != null) {
            str = eventTrackInfoModel.j();
        } else {
            str = com.pushsdk.a.d;
        }
        rVar.J(str);
        rVar.ai(true);
        q(rVar);
    }

    private void aH() {
        if (!isAdded()) {
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_search_load_fail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aJ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = SearchSortType.DEFAULT.sort();
        }
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        if (eventTrackInfoModel != null) {
            eventTrackInfoModel.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(int i) {
        com.xunmeng.pinduoduo.search.decoration.c cVar;
        boolean z;
        if (isAdded() && (cVar = this.ac) != null) {
            FragmentActivity activity = getActivity();
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            cVar.n(activity, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(String str) {
        String str2;
        com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
        EventTrackInfoModel eventTrackInfoModel = this.ak;
        String str3 = com.pushsdk.a.d;
        if (eventTrackInfoModel != null) {
            str2 = eventTrackInfoModel.h();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.search.entity.r H = e.f(str2).H("mall");
        EventTrackInfoModel eventTrackInfoModel2 = this.ak;
        if (eventTrackInfoModel2 != null) {
            str3 = eventTrackInfoModel2.i();
        }
        p(H.i(str3));
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BaseFragment) {
            return ((BaseFragment) parentFragment).onBackPressed();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof NewBaseResultFragment) {
            Fragment parentFragment2 = parentFragment.getParentFragment();
            if ((parentFragment2 instanceof NewSearchFragment) && ((NewSearchFragment) parentFragment2).h() != 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        super.hideLoading();
        this.an = false;
        com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
        if (eVar != null) {
            eVar.g(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0482, viewGroup, false);
        if (com.xunmeng.pinduoduo.search.s.u.Q()) {
            this.Z = com.xunmeng.pinduoduo.search.decoration.b.a(getActivity(), inflate, this.V);
        }
        n(inflate);
        if (bundle != null) {
            aD(inflate);
        }
        aC();
        if (this.aa == null) {
            this.aa = new bf(getContext(), ThreadBiz.Search, "SearchMallResultNewFragment#initView");
        } else {
            ThreadPool.getInstance().removeMainIdleHandler(this.aa);
        }
        ThreadPool.getInstance().addMainIdleHandler(this.aa);
        return inflate;
    }

    public void m() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("search_key");
            String string2 = arguments.getString(Consts.PAGE_SOURCE);
            if (com.xunmeng.pinduoduo.app_search_common.g.m.c(string)) {
                if (this.ac != null) {
                    hideSoftInputFromWindow(getContext(), this.ac.e());
                }
                showLoading(com.pushsdk.a.d, LoadingType.BLACK);
                if (this.aq.p() && this.am != null) {
                    if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
                        this.am.a("opt_history_save", SearchHistoryEntity.class).setValue(new SearchHistoryEntity(string, string, 2));
                    } else {
                        this.am.a("history_save", String.class).setValue(string);
                    }
                }
                aI();
                if ((getParentFragment() instanceof NewBaseResultFragment) && arguments.getBoolean("is_init")) {
                    if (arguments.getBoolean("is_first")) {
                        com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
                        if (cVar != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(string, cVar.j())) {
                            this.ac.g(string);
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.search.entity.r rVar = new com.xunmeng.pinduoduo.search.entity.r();
                    rVar.N(true);
                    rVar.H("mall");
                    rVar.X(string2);
                    rVar.f(string);
                    o(rVar);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        com.xunmeng.pinduoduo.search.entity.r rVar;
        super.onActivityCreated(bundle);
        if (bundle == null) {
            m();
        } else if (com.xunmeng.pinduoduo.search.s.o.e()) {
            SearchMallRequestController searchMallRequestController = this.al;
            if (searchMallRequestController != null) {
                rVar = searchMallRequestController.v();
            } else {
                rVar = null;
            }
            if (rVar != null && !TextUtils.isEmpty(rVar.k())) {
                o(rVar);
                com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
                if (cVar != null) {
                    cVar.g(rVar.k());
                }
            } else {
                aG(com.pushsdk.a.d);
            }
        } else {
            aG(com.pushsdk.a.d);
        }
        SearchMallRequestController searchMallRequestController2 = this.al;
        if (searchMallRequestController2 != null) {
            searchMallRequestController2.k(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        boolean z;
        super.onAttach(context);
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        this.ap = fragmentActivity;
        ViewModelProvider of = ViewModelProviders.of(fragmentActivity);
        this.X = ScreenUtil.getStatusBarHeight(context);
        com.xunmeng.pinduoduo.search.viewmodel.a.h = GoodsConfig.getPageSize();
        this.Y = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof NewBaseResultFragment) {
            this.Z = ((NewBaseResultFragment) parentFragment).l();
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
        }
        this.ak = (EventTrackInfoModel) of.get(EventTrackInfoModel.class);
        this.al = (SearchMallRequestController) of.get(SearchMallRequestController.class);
        this.am = (LiveDataBus) of.get(LiveDataBus.class);
        this.ao = (SearchRequestParamsViewModel) of.get(SearchRequestParamsViewModel.class);
        this.aq = (MainSearchViewModel) of.get(MainSearchViewModel.class);
        this.ak.c(SearchSortType.DEFAULT.sort());
        LiveDataBus liveDataBus = this.am;
        if (liveDataBus != null) {
            liveDataBus.a("coupon_refresh", String.class).d(this.au);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.ag;
        if (z) {
            if (impressionTracker != null) {
                impressionTracker.startTracking();
            }
            EventTrackSafetyUtils.with(this).pageElSn(3293313).impr().append("query", this.V.E()).track();
            if (this.ac != null) {
                com.xunmeng.pinduoduo.search.decoration.b.b(getActivity(), !this.ac.q());
            }
        } else if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090856) {
            com.xunmeng.pinduoduo.search.sort.v vVar = this.ah;
            if (vVar != null) {
                vVar.q();
            }
        } else if (id == R.id.pdd_res_0x7f0914d2) {
            g(2);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        } else if (id == R.id.pdd_res_0x7f0908c3) {
            com.xunmeng.pinduoduo.search.s.j.f(getActivity(), EventTrackSafetyUtils.with(this).pageElSn(294115).click().track());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.xunmeng.pinduoduo.search.s.u.L()) {
            registerEpvTracker();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().setSoftInputMode(34);
        }
        l();
        aB(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.aa != null) {
            ThreadPool.getInstance().removeMainIdleHandler(this.aa);
            this.aa = null;
        }
        ImpressionTracker impressionTracker = this.ag;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        unRegisterEvent(this.f20188a);
        LiveDataBus liveDataBus = this.am;
        if (liveDataBus != null) {
            liveDataBus.a("coupon_refresh", String.class).removeObserver(this.au);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            com.xunmeng.pinduoduo.search.sort.v vVar = this.ah;
            if (vVar != null) {
                vVar.d();
            }
            com.xunmeng.pinduoduo.search.sort.a aVar = this.ad;
            if (aVar != null) {
                aVar.e();
            }
            resetPopupManager();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        SearchMallRequestController searchMallRequestController;
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_immersive", this.Z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074KF\u0005\u0007%b", "0", Boolean.valueOf(com.xunmeng.pinduoduo.search.s.o.e()));
        if (com.xunmeng.pinduoduo.search.s.o.e() && (searchMallRequestController = this.al) != null) {
            m_0.a(bundle, searchMallRequestController.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        if (!isAdded()) {
            return;
        }
        super.showErrorStateView(i);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.b
    public void t(String str, com.xunmeng.pinduoduo.search.search_bar.l lVar) {
        if (com.xunmeng.pinduoduo.app_search_common.g.m.c(str)) {
            o(com.xunmeng.pinduoduo.search.entity.r.e().T(true).f(str).H("mall").J("manual"));
            com.xunmeng.pinduoduo.search.r.c.i(this, str);
            return;
        }
        aG(com.pushsdk.a.d);
    }

    public void u() {
        com.xunmeng.pinduoduo.search.decoration.c cVar;
        boolean z;
        com.xunmeng.pinduoduo.search.sort.a aVar;
        if (!isAdded() || (cVar = this.ac) == null) {
            return;
        }
        if (this.V.B() && (aVar = this.ad) != null && !aVar.a()) {
            z = true;
        } else {
            z = false;
        }
        cVar.k(false, z);
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void x(int i, com.xunmeng.pinduoduo.search.entity.r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map) {
        com.xunmeng.pinduoduo.search.sort.v vVar;
        if (!isAdded()) {
            return;
        }
        dismissErrorStateView();
        String g = jVar.g();
        if (!TextUtils.isEmpty(g)) {
            com.xunmeng.pinduoduo.search.s.j.h(getContext(), g, null, null, false);
            HandlerBuilder.getMainHandler(ThreadBiz.Search).postDelayed("SearchMallResultNewFragment#onResponseSuccess", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.an

                /* renamed from: a  reason: collision with root package name */
                private final SearchMallResultNewFragment f20220a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20220a.D();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20220a = this;
                }
            }, 100L);
            return;
        }
        boolean z = !rVar.ah();
        if (z) {
            String k = rVar.k();
            this.V.F(k);
            EventTrackInfoModel eventTrackInfoModel = this.ak;
            if (eventTrackInfoModel != null) {
                eventTrackInfoModel.b(k);
            }
            com.xunmeng.pinduoduo.search.search_mall.e eVar = this.af;
            if (eVar != null) {
                eVar.f(k);
            }
            String m = rVar.m();
            if (TextUtils.isEmpty(m)) {
                m = SearchSortType.DEFAULT.sort();
            }
            EventTrackInfoModel eventTrackInfoModel2 = this.ak;
            if (eventTrackInfoModel2 != null) {
                eventTrackInfoModel2.c(m);
            }
            this.V.ah(com.xunmeng.pinduoduo.search.s.z.a(jVar));
            if (rVar.S()) {
                this.aj.L(jVar, true);
            } else if (!rVar.ah()) {
                this.aj.N(jVar, com.xunmeng.pinduoduo.aop_defensor.l.R(SearchSortType.BRAND_.sort(), rVar.m()), true);
            }
            com.xunmeng.pinduoduo.search.sort.a aVar = this.ad;
            if (aVar != null) {
                aVar.A(true);
                this.ad.B();
                this.ad.N();
            }
            com.xunmeng.pinduoduo.search.decoration.c cVar = this.ac;
            if (cVar != null) {
                cVar.k(true, false);
            }
            this.ai.generateListId();
            com.xunmeng.pinduoduo.search.search_mall.e eVar2 = this.af;
            if (eVar2 != null) {
                eVar2.o(this.aj.j());
            }
        }
        EventTrackInfoModel eventTrackInfoModel3 = this.ak;
        if (eventTrackInfoModel3 != null) {
            eventTrackInfoModel3.f(jVar.c());
        }
        jVar.d();
        if (!this.as && com.xunmeng.pinduoduo.aop_defensor.l.R("1", jVar.a())) {
            this.as = true;
            aK(jVar.e());
        }
        this.at = false;
        com.xunmeng.pinduoduo.search.search_mall.e eVar3 = this.af;
        if (eVar3 != null) {
            eVar3.b(jVar.e(), !z);
        }
        if (!rVar.ah() && (vVar = this.ah) != null) {
            vVar.j();
        }
        com.xunmeng.pinduoduo.search.r.c.g(getContext(), jVar, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    @Override // com.xunmeng.pinduoduo.search.sort.a.InterfaceC0834a
    public void U(int i) {
        com.xunmeng.pinduoduo.search.sort.j.a(this, i);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.b
    public void s(String str) {
        aG(str);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        j(map);
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void T(int i, com.xunmeng.pinduoduo.search.entity.r rVar, SearchResponse searchResponse, Map map, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        com.xunmeng.pinduoduo.search.k.o.a(this, i, rVar, searchResponse, map, aVar);
    }

    private RecyclerView.Adapter aM() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.search.sort.a.InterfaceC0834a
    public void C() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.BaseResultFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return false;
    }
}
