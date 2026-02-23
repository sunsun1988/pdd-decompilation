package com.xunmeng.pinduoduo.search.fragment;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryEntity;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.search_mall.SearchMallEventTrackInfoModel;
import com.xunmeng.pinduoduo.search.search_mall.SearchMallRequestController;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OnceValueViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OptionsViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.SearchRequestParamsViewModel;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewSearchFragment extends PDDFragment implements BottomRecTitanPushListener, com.xunmeng.pinduoduo.search.k.f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20178a;
    public static final int b = ScreenUtil.getDisplayWidth();
    private boolean F;
    private NewBaseResultFragment H;
    private SearchInputFragment I;
    private EventTrackInfoModel J;
    private SearchMallEventTrackInfoModel K;
    private SearchResultApmViewModel L;
    private SearchRequestParamsViewModel M;
    private SearchRequestController N;
    private SearchMallRequestController O;
    private MainSearchViewModel Q;
    private OptionsViewModel R;
    private BottomRecPriceInfoTitan S;
    private LiveDataBus T;
    private String U;
    private SearchHistoryModel V;
    private Observer<SearchHistoryEntity> W;
    private String X;
    String c;
    @EventTrackInfo(key = "source_detail")
    private String mSourceDetail;
    @EventTrackInfo(key = "search_org")

    /* renamed from: org  reason: collision with root package name */
    private int f20179org;
    @EventTrackInfo(key = "rn")
    private String rn;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String source;
    @EventTrackInfo(key = "source_id")
    private String sourceId;
    @EventTrackInfo(key = "topic_srch_rn")
    private String topicReqId;
    @EventTrackInfo(key = "page_name", value = "search_result")
    private String pageName = "search_result";
    @EventTrackInfo(key = "page_sn", value = "10015")
    private String pageSn = "10015";
    @EventTrackInfo(key = "query")
    private String query = com.pushsdk.a.d;
    @EventTrackInfo(key = "sort")
    private String sort = SearchSortType.DEFAULT.sort();
    @EventTrackInfo(key = "search_met")
    private String searchMet = com.pushsdk.a.d;
    @EventTrackInfo(key = "price_filter")
    private String priceFilter = "0";
    @EventTrackInfo(key = "flagship_filter")
    private String flagshipFilter = "0";
    @EventTrackInfo(key = "spin_show")
    private String spinShow = "0";
    @EventTrackInfo(key = "search_type")
    private String searchType = "goods";
    @EventTrackInfo(key = "last_page_sn")
    private String lastPageSn = "10015";
    private int E = 0;
    private boolean G = false;
    private boolean P = false;

    private void aa(String str) {
        SearchHistoryModel searchHistoryModel;
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f20178a, false, 11224).f1422a || (searchHistoryModel = this.V) == null || !com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
            return;
        }
        if (SearchInputFragment.P(str)) {
            str2 = "C0DF4AB11EA3CF51B836F72E31098AA9";
        } else {
            str2 = "search_view_" + str;
        }
        searchHistoryModel.setCacheKey(str2);
        if (!searchHistoryModel.isRead()) {
            searchHistoryModel.readFromCache();
        }
    }

    private void ab(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f20178a, false, 11227).f1422a) {
            return;
        }
        this.query = bundle.getString("query", com.pushsdk.a.d);
        this.sort = bundle.getString("sort", SearchSortType.DEFAULT.sort());
        this.searchMet = bundle.getString("search_met", com.pushsdk.a.d);
        this.priceFilter = bundle.getString("price_filter", "0");
        this.flagshipFilter = bundle.getString("flagship_filter", "0");
        this.spinShow = bundle.getString("spin_show", "0");
        this.J.g(bundle.getString("search_type", "goods"));
        this.source = bundle.getString(Consts.PAGE_SOURCE);
        this.sourceId = bundle.getString("source_id");
        this.lastPageSn = bundle.getString("last_page_sn");
        this.E = bundle.getInt("page_show_status");
        this.U = bundle.getString("his_source");
        if (com.xunmeng.pinduoduo.search.s.o.e()) {
            String string = bundle.getString("search_type", "goods");
            this.searchType = string;
            this.Q.v(string);
            ak(this.E);
        }
        this.rn = bundle.getString("rn");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MainSearchViewModel mainSearchViewModel = (MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class);
            mainSearchViewModel.j(this.source);
            mainSearchViewModel.r(bundle.getString("search_result_url"));
            ((OptionsViewModel) ViewModelProviders.of(activity).get(OptionsViewModel.class)).b(bundle.getInt("options"));
        }
        ai();
        ah();
        aa(this.U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ac(com.xunmeng.pinduoduo.search.entity.r rVar) {
        NewBaseResultFragment newBaseResultFragment;
        if (com.android.efix.d.c(new Object[]{rVar}, this, f20178a, false, 11236).f1422a || rVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(rVar.I())) {
            this.J.d(rVar.I());
            this.K.d(rVar.I());
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("voice", rVar.I())) {
                EventTrackSafetyUtils.with(this).op(EventStat.Op.EVENT).append("event", "voice").track();
            }
        }
        this.J.g(rVar.G());
        rVar.X(this.source);
        NewBaseResultFragment newBaseResultFragment2 = this.H;
        if (newBaseResultFragment2 == null) {
            rVar.V(this.sourceId);
        } else {
            newBaseResultFragment2.i();
        }
        if (!ad(rVar) && (newBaseResultFragment = this.H) != null && newBaseResultFragment.isAdded()) {
            this.H.o(rVar);
        }
    }

    private boolean ad(com.xunmeng.pinduoduo.search.entity.r rVar) {
        boolean z = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{rVar}, this, f20178a, false, 11238);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074L3", "0");
        if (!isAdded()) {
            return false;
        }
        if (com.xunmeng.pinduoduo.search.s.u.U()) {
            this.query = rVar.k();
            PLog.logI("Search.NewSearchFragment", "routeToSearchResultPage q: " + this.query, "0");
        }
        if (this.H == null) {
            ai();
            Bundle bundle = new Bundle();
            String k = rVar.k();
            if (SearchConstants.b(rVar.G())) {
                this.O.m(rVar);
            } else {
                String P = rVar.P();
                if (!TextUtils.isEmpty(P)) {
                    rVar.f(k + " " + P);
                }
                bundle.putString("sug_suffix", rVar.P());
                this.N.m(rVar);
            }
            bundle.putString(Consts.PAGE_SOURCE, rVar.W());
            bundle.putString("search_key", k);
            bundle.putString("search_key_req", rVar.ar());
            bundle.putString("search_type", rVar.G());
            bundle.putBoolean("is_direct_result", !TextUtils.isEmpty(this.Q.q()));
            Map<String, Object> af = rVar.af();
            if (af != null) {
                bundle.putString("trans_params", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(af, "trans_params")));
            }
            bundle.putBoolean("is_init", this.G);
            Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag("search_result_new");
            if (findFragmentByTag instanceof NewBaseResultFragment) {
                this.H = (NewBaseResultFragment) findFragmentByTag;
            } else {
                this.H = new NewBaseResultFragment();
            }
            this.H.setArguments(bundle);
        } else {
            z = false;
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        if (!this.H.isAdded()) {
            SearchInputFragment searchInputFragment = this.I;
            if (searchInputFragment != null && searchInputFragment.isAdded()) {
                beginTransaction.setCustomAnimations(R.anim.pdd_res_0x7f01005a, R.anim.pdd_res_0x7f010059);
            }
            beginTransaction.add(R.id.pdd_res_0x7f09075c, this.H, "search_result_new");
        } else {
            this.H.m();
            beginTransaction.show(this.H);
        }
        com.xunmeng.pinduoduo.fragment_slide.a.c.b("search_result_new", getContext(), this.H);
        SearchInputFragment searchInputFragment2 = this.I;
        if (searchInputFragment2 != null && searchInputFragment2.isAdded()) {
            beginTransaction.hide(this.I);
        }
        try {
            ak(2);
            beginTransaction.commitNowAllowingStateLoss();
        } catch (Exception e) {
            Logger.e("Search.NewSearchFragment", e);
            com.xunmeng.pinduoduo.app_search_common.g.c.a(5773, "NewSearchFragment#routeToSearchResultPage" + e.toString());
        }
        return z;
    }

    private void ae(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20178a, false, 11240).f1422a) {
            return;
        }
        ag(str, null);
    }

    private NewBaseResultFragment af() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20178a, false, 11241);
        if (c.f1422a) {
            return (NewBaseResultFragment) c.b;
        }
        NewBaseResultFragment newBaseResultFragment = this.H;
        if (newBaseResultFragment != null && newBaseResultFragment.isAdded() && this.E == 2) {
            return this.H;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ag(java.lang.String r11, com.aimi.android.common.entity.ForwardProps r12) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.fragment.NewSearchFragment.ag(java.lang.String, com.aimi.android.common.entity.ForwardProps):void");
    }

    private void ah() {
        FragmentActivity activity;
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11245).f1422a || (activity = getActivity()) == null) {
            return;
        }
        this.J.x(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.l

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20244a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20244a.B((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20244a = this;
            }
        });
    }

    private void ai() {
        FragmentActivity activity;
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11247).f1422a || (activity = getActivity()) == null) {
            return;
        }
        this.J.s(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.m

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20245a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20245a.A((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20245a = this;
            }
        });
        this.J.q(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.n

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20246a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20246a.z((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20246a = this;
            }
        });
        this.J.r(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.o

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20247a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20247a.y((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20247a = this;
            }
        });
        this.J.u(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.p

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20248a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20248a.x((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20248a = this;
            }
        });
        this.J.t(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.q

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20249a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20249a.w((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20249a = this;
            }
        });
        this.J.y(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.r

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20250a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20250a.v((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20250a = this;
            }
        });
        this.J.v(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.s

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20251a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20251a.u((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20251a = this;
            }
        });
        this.K.s(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.e

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20237a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20237a.t((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20237a = this;
            }
        });
        this.K.q(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.f

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20238a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20238a.s((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20238a = this;
            }
        });
        this.K.r(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.g

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20239a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20239a.r((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20239a = this;
            }
        });
        this.K.u(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.h

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20240a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20240a.o((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20240a = this;
            }
        });
        this.K.t(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.i

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20241a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20241a.n((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20241a = this;
            }
        });
        this.K.v(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.j

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20242a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20242a.m((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20242a = this;
            }
        });
    }

    private void aj() {
        FragmentActivity activity;
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11249).f1422a || (activity = getActivity()) == null) {
            return;
        }
        this.J.w(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.k

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20243a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20243a.l((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20243a = this;
            }
        });
    }

    private void ak(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f20178a, false, 11251).f1422a) {
            return;
        }
        this.E = i;
        this.Q.o(i);
    }

    public void d(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20178a, false, 11235).f1422a) {
            return;
        }
        this.lastPageSn = "10015";
        ae(str);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f20178a, false, 11208);
        if (c.f1422a) {
            return (View) c.b;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0483, viewGroup, false);
        this.F = com.xunmeng.pinduoduo.search.decoration.b.a(activity, inflate, null);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f20178a, false, 11210).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (bundle == null) {
            this.lastPageSn = com.xunmeng.pinduoduo.search.s.j.j(this);
            Y();
        } else {
            ab(bundle);
        }
        com.xunmeng.pinduoduo.search.c.c.a().b();
        com.xunmeng.pinduoduo.search.r.c.m(getContext(), getForwardProps());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f20178a, false, 11204).f1422a) {
            return;
        }
        super.onAttach(context);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kq", "0");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        ViewModelProvider of = ViewModelProviders.of(fragmentActivity);
        this.J = (EventTrackInfoModel) of.get(EventTrackInfoModel.class);
        this.K = (SearchMallEventTrackInfoModel) of.get(SearchMallEventTrackInfoModel.class);
        this.N = (SearchRequestController) of.get(SearchRequestController.class);
        this.O = (SearchMallRequestController) of.get(SearchMallRequestController.class);
        this.L = (SearchResultApmViewModel) of.get(SearchResultApmViewModel.class);
        this.Q = (MainSearchViewModel) of.get(MainSearchViewModel.class);
        this.R = (OptionsViewModel) of.get(OptionsViewModel.class);
        this.M = (SearchRequestParamsViewModel) of.get(SearchRequestParamsViewModel.class);
        aj();
        LiveDataBus liveDataBus = (LiveDataBus) of.get(LiveDataBus.class);
        this.T = liveDataBus;
        liveDataBus.a("search", com.xunmeng.pinduoduo.search.entity.r.class).observe(fragmentActivity, new Observer<com.xunmeng.pinduoduo.search.entity.r>() { // from class: com.xunmeng.pinduoduo.search.fragment.NewSearchFragment.1
            @Override // android.arch.lifecycle.Observer
            /* renamed from: b */
            public void onChanged(com.xunmeng.pinduoduo.search.entity.r rVar) {
                NewSearchFragment.this.ac(rVar);
            }
        });
        if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
            SearchHistoryModel searchHistoryModel = (SearchHistoryModel) of.get(SearchHistoryModel.class);
            this.V = searchHistoryModel;
            searchHistoryModel.bindContext(context);
            this.W = this.T.a("opt_history_save", SearchHistoryEntity.class).d(new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.c

                /* renamed from: a  reason: collision with root package name */
                private final NewSearchFragment f20235a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f20235a.C((SearchHistoryEntity) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20235a = this;
                }
            });
        }
        if (this.S == null) {
            BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(this);
            this.S = bottomRecPriceInfoTitan;
            bottomRecPriceInfoTitan.d();
        }
        this.T.a("input_checkout", String.class).observe(fragmentActivity, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.d

            /* renamed from: a  reason: collision with root package name */
            private final NewSearchFragment f20236a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20236a.d((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20236a = this;
            }
        });
        this.N.j(this);
        this.O.j(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        int i;
        String str;
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20178a, false, 11231);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        NewBaseResultFragment af = af();
        if (af != null && af.isVisible() && (af.checkLeavePopup() || af.onBackPressed())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074L1", "0");
            return true;
        } else if (p()) {
            return super.onBackPressed();
        } else {
            if (af != null && ((i = this.E) == 2 || i == 3)) {
                af.n();
                af.s();
                int f = af.f();
                View view = af.getView();
                if (view == null || view.getVisibility() != 8) {
                    i2 = f;
                }
                SearchInputFragment searchInputFragment = this.I;
                if (searchInputFragment != null && searchInputFragment.J()) {
                    str = "search_mid_sugst";
                } else {
                    str = "search_mid";
                }
                com.xunmeng.pinduoduo.search.r.c.x(getContext(), i2, af.e(), str, "10015");
                af.g(1);
                SearchInputFragment searchInputFragment2 = this.I;
                if (searchInputFragment2 != null && searchInputFragment2.isAdded()) {
                    this.I.G(true);
                    try {
                        this.lastPageSn = "10015";
                        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                        beginTransaction.hide(af);
                        beginTransaction.show(this.I);
                        ak(1);
                        beginTransaction.commitNowAllowingStateLoss();
                    } catch (Exception e) {
                        PLog.e("Search.NewSearchFragment", e);
                    }
                } else {
                    d(com.pushsdk.a.d);
                }
                return true;
            }
            SearchInputFragment searchInputFragment3 = this.I;
            if (searchInputFragment3 != null && this.E == 1) {
                return searchInputFragment3.onBackPressed();
            }
            return super.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11229).f1422a) {
            return;
        }
        super.onDestroy();
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.S;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
        }
        if (com.xunmeng.pinduoduo.app_search_common.g.a.a() && this.W != null) {
            this.T.a("opt_history_save", SearchHistoryEntity.class).removeObserver(this.W);
        }
        com.xunmeng.pinduoduo.search.s.u.X();
        com.xunmeng.pinduoduo.app_search_common.g.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f20178a, false, 11212).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry<String, String> entry : getPageContext().entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putString("his_source", this.U);
            bundle.putInt("page_show_status", this.E);
            bundle.putString("search_result_url", this.Q.q());
            bundle.putInt("options", this.R.a());
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.f
    public boolean p() {
        NewBaseResultFragment newBaseResultFragment;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20178a, false, 11250);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.P && this.I == null && (newBaseResultFragment = this.H) != null && newBaseResultFragment.isAdded();
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11253).f1422a) {
            return;
        }
        this.T.a("coupon_refresh", String.class).setValue("1");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
        if (com.android.efix.d.c(new Object[0], this, f20178a, false, 11254).f1422a || com.xunmeng.pinduoduo.search.s.u.L()) {
            return;
        }
        super.registerEpvTracker();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f20178a, false, 11256).f1422a || com.xunmeng.pinduoduo.search.s.u.L()) {
            return;
        }
        super.statPV(map);
    }

    private void Y() {
        ForwardProps forwardProps;
        boolean z;
        if (!com.android.efix.d.c(new Object[0], this, f20178a, false, 11215).f1422a && (forwardProps = getForwardProps()) != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(forwardProps.getProps());
                this.Q.r(a2.optString("search_result_url"));
                this.Q.z(a2.optString("extra_params"));
                this.U = a2.optString("his_source", com.pushsdk.a.d);
                this.source = a2.optString(Consts.PAGE_SOURCE);
                this.sourceId = a2.optString("source_id");
                this.mSourceDetail = a2.optString("source_detail");
                int optInt = a2.optInt("search_type", -1);
                this.Q.I(a2.optString("search_trans_params", com.pushsdk.a.d));
                if (optInt != -1) {
                    z = true;
                } else {
                    z = false;
                }
                this.G = z;
                if (optInt != 2) {
                    this.searchType = "goods";
                } else {
                    this.searchType = "mall";
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(SearchSortType.BRAND_.sort(), a2.optString("sort_type"))) {
                    this.sort = SearchSortType.BRAND_.sort();
                }
                this.c = a2.optString("hot_query_response");
                this.J.g(a2.optString("search_type", "goods"));
                this.searchMet = a2.optString("search_met");
                String optString = a2.optString("search_met");
                String Z = Z(a2);
                if (!TextUtils.isEmpty(optString)) {
                    this.J.d(optString);
                    this.K.d(optString);
                }
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    return;
                }
                ((MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class)).j(this.source);
                ((MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class)).l(this.U);
                ((MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class)).v(this.searchType);
                ((OnceValueViewModel) ViewModelProviders.of(activity).get(OnceValueViewModel.class)).b(a2.optString("filter"));
                ((OptionsViewModel) ViewModelProviders.of(activity).get(OptionsViewModel.class)).b(a2.optInt("options", 0));
                this.Q.t(a2.optString("shade_words"));
                aa(this.U);
                String optString2 = a2.optString("search_key");
                if (!com.xunmeng.pinduoduo.app_search_common.g.m.c(optString2)) {
                    this.L.x(true);
                    ag(optString2, forwardProps);
                    return;
                }
                String optString3 = a2.optString("trans_params");
                try {
                    String optString4 = new JSONObject(optString3).optString("similar_img_url");
                    this.X = optString4;
                    this.Q.f(optString4);
                } catch (Exception unused) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00074Kw", "0");
                }
                if (this.Q.d()) {
                    this.Q.c(true);
                }
                com.xunmeng.pinduoduo.search.entity.r w = com.xunmeng.pinduoduo.search.entity.r.e().f(optString2).g(a2.optString("search_key_req")).p(a2.optString("search_from")).X(this.source).V(this.sourceId).J(optString).i(this.sort).H(this.searchType).d(Z).ag("trans_params", optString3).T(true).N(true).w(a2.optString("gid"));
                this.P = true;
                ad(w);
            } catch (JSONException e) {
                PLog.e("Search.NewSearchFragment", e);
            }
        }
    }

    private String Z(JSONObject jSONObject) {
        JSONObject optJSONObject;
        Object opt;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f20178a, false, 11221);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            String optString = jSONObject.optString("q_search");
            if (TextUtils.isEmpty(optString) && (optJSONObject = new JSONObject(jSONObject.optString("hot_query_response")).optJSONObject("shade")) != null && (opt = optJSONObject.opt("q_search")) != null) {
                return opt.toString();
            }
            return optString;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(SearchHistoryEntity searchHistoryEntity) {
        SearchHistoryModel searchHistoryModel = this.V;
        if (searchHistoryModel != null && searchHistoryEntity != null) {
            searchHistoryModel.add(searchHistoryEntity);
        }
    }

    public void f(NewBaseResultFragment newBaseResultFragment) {
        if (this.H == null) {
            this.H = newBaseResultFragment;
        }
    }

    public void g(SearchInputFragment searchInputFragment) {
        if (this.I == null) {
            this.I = searchInputFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(String str) {
        if (com.xunmeng.pinduoduo.search.s.u.k()) {
            Logger.logI("Search.NewSearchFragment", "observeRn: " + str, "0");
        }
        this.rn = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(String str) {
        this.sort = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(String str) {
        this.topicReqId = str;
    }

    public void i(String str) {
        this.rn = str;
    }

    public void j(String str) {
        this.query = str;
    }

    public void k(int i) {
        this.f20179org = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(String str) {
        this.searchType = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str) {
        this.rn = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str) {
        this.priceFilter = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(String str) {
        this.spinShow = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str) {
        this.searchMet = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(String str) {
        this.query = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(String str) {
        this.sort = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str) {
        this.source = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(String str) {
        this.priceFilter = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(String str) {
        this.spinShow = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(String str) {
        this.searchMet = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(String str) {
        this.query = str;
    }

    public boolean e() {
        return this.F;
    }

    public int h() {
        return this.E;
    }

    @Override // com.xunmeng.pinduoduo.search.k.f
    public Fragment q() {
        return this.I;
    }
}
