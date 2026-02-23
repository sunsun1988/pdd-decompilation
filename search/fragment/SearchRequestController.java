package com.xunmeng.pinduoduo.search.fragment;

import android.app.PddActivityThread;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProviders;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.f;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OnceValueViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.SearchRequestParamsViewModel;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchRequestController extends ViewModel {
    private static final boolean I = com.xunmeng.pinduoduo.apollo.a.l().s("ab_search_add_source_param_62400", false);

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20193a;
    public static long i;
    private String A;
    private OnceValueViewModel C;
    private MainSearchViewModel D;
    private SearchRequestParamsViewModel E;
    private EventTrackInfoModel F;
    public com.xunmeng.pinduoduo.search.k.n c;
    protected a d;
    public SearchResultApmViewModel e;
    private WeakReference<BaseFragment> y;
    private String z;
    public com.xunmeng.pinduoduo.search.s.t b = new com.xunmeng.pinduoduo.search.s.t(new LetterNumberListIdProvider());
    private List<Object> B = new ArrayList();
    public AtomicLong f = new AtomicLong(0);
    public int g = 0;
    public String h = com.pushsdk.a.d;
    private com.xunmeng.pinduoduo.search.entity.r G = new com.xunmeng.pinduoduo.search.entity.r();
    private boolean H = true;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20197a;
        private String n = "goods";
        private int o;
        private int p;
        private com.xunmeng.pinduoduo.search.entity.r q;
        private Map<String, String> r;
        private SearchResponse s;
        private com.xunmeng.pinduoduo.search.search_mall.j t;
        private Exception u;
        private HttpError v;
        private com.xunmeng.pinduoduo.basekit.http.c.a w;

        public void c(com.xunmeng.pinduoduo.search.k.n nVar) {
            if (com.android.efix.d.c(new Object[]{nVar}, this, f20197a, false, 11331).f1422a) {
                return;
            }
            int i = this.o;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            nVar.x(this.p, this.q, this.t, this.r);
                        }
                    } else {
                        nVar.A(this.q, this.u);
                    }
                } else {
                    nVar.z(this.p, this.q, this.v);
                }
            } else {
                nVar.T(this.p, this.q, this.s, this.r, this.w);
            }
            if (SearchRequestController.this.d != null) {
                if (SearchConstants.b(this.n)) {
                    nVar.y(SearchRequestController.this.d.q);
                } else {
                    nVar.B(SearchRequestController.this.d.q);
                }
            }
        }

        public a() {
        }

        public a d() {
            this.n = "mall";
            return this;
        }

        public a e(int i) {
            this.o = i;
            return this;
        }

        public a f(int i) {
            this.p = i;
            return this;
        }

        public a g(com.xunmeng.pinduoduo.search.entity.r rVar) {
            this.q = rVar;
            return this;
        }

        public a h(Map<String, String> map) {
            this.r = map;
            return this;
        }

        public a i(SearchResponse searchResponse) {
            this.s = searchResponse;
            return this;
        }

        public a j(com.xunmeng.pinduoduo.search.search_mall.j jVar) {
            this.t = jVar;
            return this;
        }

        public a k(Exception exc) {
            this.u = exc;
            return this;
        }

        public a l(HttpError httpError) {
            this.v = httpError;
            return this;
        }

        public a m(com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
            this.w = aVar;
            return this;
        }
    }

    private void J() {
        if (com.android.efix.d.c(new Object[0], this, f20193a, false, 11387).f1422a) {
            return;
        }
        WeakReference<BaseFragment> weakReference = this.y;
        if (weakReference != null) {
            weakReference.clear();
            this.y = null;
        }
        HttpCall.cancel(this.B);
        this.B.clear();
        this.c = null;
        this.d = null;
    }

    private Map<String, String> K() {
        BaseFragment baseFragment;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20193a, false, 11393);
        if (c.f1422a) {
            return (Map) c.b;
        }
        WeakReference<BaseFragment> weakReference = this.y;
        if (weakReference != null && (baseFragment = weakReference.get()) != null) {
            return baseFragment.getReferPageContext();
        }
        return new HashMap(0);
    }

    private void L(com.xunmeng.pinduoduo.search.entity.r rVar) {
        if (!com.android.efix.d.c(new Object[]{rVar}, this, f20193a, false, 11400).f1422a && com.xunmeng.pinduoduo.search.s.u.U() && this.F != null) {
            String k = rVar.k();
            PLog.logI("Search.SearchRequestController", "updateQueryPreReqBack q: " + k, "0");
            this.F.b(k);
        }
    }

    private void M(com.xunmeng.pinduoduo.search.entity.r rVar, Map<String, String> map, SearchResponse searchResponse) {
        if (com.android.efix.d.c(new Object[]{rVar, map, searchResponse}, this, f20193a, false, 11407).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.k.n nVar = this.c;
        if (nVar != null) {
            nVar.T(CommandConfig.VIDEO_DUMP, rVar, searchResponse, map, null);
            this.c.B(rVar);
            return;
        }
        this.d = new a().f(CommandConfig.VIDEO_DUMP).e(1).g(rVar).h(map).i(searchResponse);
    }

    private String N(com.xunmeng.pinduoduo.search.entity.r rVar) {
        SearchRequestParamsViewModel searchRequestParamsViewModel;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{rVar}, this, f20193a, false, 11425);
        if (c.f1422a) {
            return (String) c.b;
        }
        String P = rVar.P();
        if (rVar.S()) {
            SearchRequestParamsViewModel searchRequestParamsViewModel2 = this.E;
            if (searchRequestParamsViewModel2 != null) {
                searchRequestParamsViewModel2.g(P);
                return P;
            }
            return P;
        } else if (P == null && (searchRequestParamsViewModel = this.E) != null) {
            return searchRequestParamsViewModel.h();
        } else {
            return P;
        }
    }

    private void O(final com.xunmeng.pinduoduo.search.entity.r rVar, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{rVar, map}, this, f20193a, false, 11428).f1422a) {
            return;
        }
        this.G = rVar;
        String N = N(rVar);
        if (!TextUtils.isEmpty(N)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "sug_suffix", N);
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final long p = p(rVar, map);
        SearchResultApmViewModel searchResultApmViewModel = this.e;
        if (searchResultApmViewModel != null) {
            searchResultApmViewModel.i();
        }
        HttpCall.Builder callback = HttpCall.get().method("POST").tag(R()).url(P(map)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<SearchResponse>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchRequestController.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20194a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public SearchResponse parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f20194a, false, 11326);
                if (c.f1422a) {
                    return (SearchResponse) c.b;
                }
                if (SearchRequestController.this.e != null) {
                    SearchRequestController.this.e.y();
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                SearchResponse searchResponse = (SearchResponse) super.parseResponseStringWrapper(str);
                if (com.aimi.android.common.auth.b.S() && searchResponse != null) {
                    SearchResponse searchResponse2 = new SearchResponse();
                    searchResponse2.processElderVersion(searchResponse);
                    searchResponse = searchResponse2;
                }
                SearchRequestController.this.q(searchResponse);
                com.xunmeng.pinduoduo.search.s.q.e(searchResponse);
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                if (searchResponse != null) {
                    searchResponse.asyncParseHeaderList();
                    SearchRequestController.this.r(searchResponse);
                    searchResponse.setRequestStartTime(elapsedRealtime);
                    searchResponse.setParseStartTime(elapsedRealtime2);
                    searchResponse.setParseEndTime(elapsedRealtime3);
                }
                if (SearchRequestController.this.e != null) {
                    SearchRequestController.this.e.z();
                }
                return searchResponse;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public void onResponseSuccess(int i2, SearchResponse searchResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), searchResponse}, this, f20194a, false, 11333).f1422a) {
                    return;
                }
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074KI", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: i */
            public void onResponseSuccess(int i2, SearchResponse searchResponse, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), searchResponse, aVar}, this, f20194a, false, 11335).f1422a) {
                    return;
                }
                super.onResponseSuccess(i2, (int) searchResponse, aVar);
                if (SearchRequestController.this.e != null) {
                    SearchRequestController.this.e.j();
                    if (searchResponse != null) {
                        SearchRequestController.this.e.q(searchResponse.getOrg());
                        SearchRequestController.this.e.r(searchResponse.getOrg());
                        com.xunmeng.pinduoduo.app_search_common.g.i.m(searchResponse.getOrg());
                    }
                    if (aVar != null) {
                        SearchRequestController.this.e.n(aVar.d());
                        SearchRequestController.this.e.o(aVar.e());
                        SearchRequestController.this.e.p(aVar.f());
                    }
                }
                if (p == SearchRequestController.this.f.get() && !SearchRequestController.this.l()) {
                    SearchRequestController.this.b.b(rVar.Y());
                    if (SearchRequestController.this.c != null) {
                        SearchRequestController.this.c.T(i2, rVar, searchResponse, map, aVar);
                        return;
                    }
                    SearchRequestController searchRequestController = SearchRequestController.this;
                    searchRequestController.d = new a().f(i2).e(1).g(rVar).h(map).m(aVar).i(searchResponse);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (!com.android.efix.d.c(new Object[0], this, f20194a, false, 11344).f1422a && p == SearchRequestController.this.f.get() && !SearchRequestController.this.l()) {
                    super.onEndCall();
                    if (SearchRequestController.this.c != null) {
                        SearchRequestController.this.c.B(rVar);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f20194a, false, 11340).f1422a && p == SearchRequestController.this.f.get() && !SearchRequestController.this.l()) {
                    if (SearchRequestController.this.c != null) {
                        SearchRequestController.this.c.A(rVar, exc);
                        return;
                    }
                    SearchRequestController searchRequestController = SearchRequestController.this;
                    searchRequestController.d = new a().e(3).g(rVar).k(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f20194a, false, 11342).f1422a && p == SearchRequestController.this.f.get() && !SearchRequestController.this.l()) {
                    if (SearchRequestController.this.c != null) {
                        SearchRequestController.this.c.z(i2, rVar, httpError);
                        return;
                    }
                    SearchRequestController searchRequestController = SearchRequestController.this;
                    searchRequestController.d = new a().f(i2).e(2).g(rVar).l(httpError);
                }
            }
        });
        JSONObject jSONObject = new JSONObject(map);
        if (this.D != null) {
            if (rVar.S()) {
                this.D.T(null);
            } else {
                JSONArray U = this.D.U();
                if (U != null) {
                    try {
                        jSONObject.put("outside_filter", U);
                    } catch (JSONException unused) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00074KJ", "0");
                    }
                }
            }
        }
        callback.params(jSONObject.toString());
        callback.build().execute();
    }

    private String P(Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, f20193a, false, 11440);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Consts.PAGE_SOURCE);
        if (I && !TextUtils.isEmpty(str)) {
            HashMap hashMap = new HashMap(1);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, str);
            return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/search?" + com.xunmeng.pinduoduo.util.aq.a(hashMap);
        }
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/search";
    }

    private Map<String, String> Q(com.xunmeng.pinduoduo.search.entity.r rVar) {
        String str;
        String str2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{rVar}, this, f20193a, false, 11459);
        if (c.f1422a) {
            return (Map) c.b;
        }
        int l = rVar.l();
        String U = rVar.U();
        String x = rVar.x();
        int A = rVar.A();
        int C = rVar.C();
        int E = rVar.E();
        String Q = rVar.Q();
        HashMap hashMap = new HashMap();
        String k = rVar.k();
        if (com.xunmeng.pinduoduo.app_search_common.g.a.c() && !TextUtils.isEmpty(rVar.ar())) {
            k = rVar.ar();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "q", k);
        if (TextUtils.equals(rVar.o(), "corrected_sort")) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "requery", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "page", String.valueOf(l));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "size", String.valueOf(com.xunmeng.pinduoduo.search.viewmodel.a.h));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sort", rVar.m());
        MainSearchViewModel mainSearchViewModel = this.D;
        if (mainSearchViewModel != null && !TextUtils.isEmpty(mainSearchViewModel.i())) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, this.D.i());
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, rVar.W());
        }
        int aq = rVar.aq();
        if (aq > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "flip_gset_num", String.valueOf(aq));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_met", rVar.I());
        if (!TextUtils.isEmpty(x)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "gid", x);
        }
        if (!TextUtils.isEmpty(Q)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "click_goods_id", Q);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "back_search", String.valueOf(rVar.y()));
        if (A >= 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "exposure_idx", String.valueOf(A));
        }
        if (C >= 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "exposure_offset", String.valueOf(C));
        }
        if (E >= 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "max_offset", String.valueOf(E));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "track_data", com.xunmeng.pinduoduo.search.r.c.w(K(), rVar));
        if (!TextUtils.isEmpty(U)) {
            String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, "filter");
            if (TextUtils.isEmpty(str3)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "filter", "promotion," + U + "," + U);
            } else if (!str3.contains("promotion")) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "filter", str3 + ";promotion," + U + "," + U);
            }
        }
        OnceValueViewModel onceValueViewModel = this.C;
        if (onceValueViewModel != null) {
            str2 = onceValueViewModel.a();
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str2)) {
            String str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, "filter");
            if (TextUtils.isEmpty(str4)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "filter", str2);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "filter", str4 + ";" + str2);
            }
        }
        if (this.E != null) {
            if (rVar.S()) {
                this.E.c();
                if (rVar.af() != null) {
                    this.E.b().putAll(rVar.af());
                }
            }
            this.E.d(hashMap, false);
        }
        return hashMap;
    }

    private Object R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20193a, false, 11469);
        if (c.f1422a) {
            return c.b;
        }
        String str = StringUtil.get32UUID();
        this.B.add(str);
        return str;
    }

    public void j(BaseFragment baseFragment) {
        if (com.android.efix.d.c(new Object[]{baseFragment}, this, f20193a, false, 11378).f1422a) {
            return;
        }
        this.y = new WeakReference<>(baseFragment);
        FragmentActivity activity = baseFragment.getActivity();
        if (activity != null) {
            this.e = (SearchResultApmViewModel) ViewModelProviders.of(activity).get(SearchResultApmViewModel.class);
            this.C = (OnceValueViewModel) ViewModelProviders.of(activity).get(OnceValueViewModel.class);
            this.D = (MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class);
            this.E = (SearchRequestParamsViewModel) ViewModelProviders.of(activity).get(SearchRequestParamsViewModel.class);
            this.F = (EventTrackInfoModel) ViewModelProviders.of(activity).get(EventTrackInfoModel.class);
        }
    }

    public void k(com.xunmeng.pinduoduo.search.k.n nVar) {
        if (com.android.efix.d.c(new Object[]{nVar}, this, f20193a, false, 11382).f1422a) {
            return;
        }
        this.c = nVar;
        a aVar = this.d;
        if (aVar != null) {
            aVar.c(nVar);
        }
    }

    public boolean l() {
        BaseFragment baseFragment;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20193a, false, 11389);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        WeakReference<BaseFragment> weakReference = this.y;
        return weakReference == null || (baseFragment = weakReference.get()) == null || !baseFragment.isAdded();
    }

    public void m(com.xunmeng.pinduoduo.search.entity.r rVar) {
        Map<String, Object> af;
        if (com.android.efix.d.c(new Object[]{rVar}, this, f20193a, false, 11398).f1422a) {
            return;
        }
        if (SearchConstants.b(rVar.G())) {
            if (this.E != null && (af = rVar.af()) != null) {
                this.E.b().putAll(af);
            }
            t(rVar.k(), rVar.I(), false);
            return;
        }
        n(rVar);
    }

    public void n(com.xunmeng.pinduoduo.search.entity.r rVar) {
        if (com.android.efix.d.c(new Object[]{rVar}, this, f20193a, false, 11399).f1422a) {
            return;
        }
        o(rVar, Q(rVar));
    }

    public void o(com.xunmeng.pinduoduo.search.entity.r rVar, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{rVar, map}, this, f20193a, false, 11402).f1422a) {
            return;
        }
        L(rVar);
        MainSearchViewModel mainSearchViewModel = this.D;
        if (mainSearchViewModel != null) {
            String q = mainSearchViewModel.q();
            if (!TextUtils.isEmpty(q)) {
                M(rVar, map, MainSearchViewModel.B(q, rVar.k()));
                return;
            }
        }
        O(rVar, map);
    }

    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        if (com.android.efix.d.c(new Object[0], this, f20193a, false, 11375).f1422a) {
            return;
        }
        super.onCleared();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ka", "0");
        J();
    }

    public long p(com.xunmeng.pinduoduo.search.entity.r rVar, Map<String, String> map) {
        long j;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{rVar, map}, this, f20193a, false, 11411);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        int l = rVar.l();
        if (l == 1) {
            HttpCall.cancel(this.B);
            this.B.clear();
            j = this.f.incrementAndGet();
            this.d = null;
            this.b.generateListId();
            this.G = rVar;
            MainSearchViewModel mainSearchViewModel = this.D;
            if (mainSearchViewModel != null) {
                mainSearchViewModel.N();
            }
        } else {
            j = this.f.get();
        }
        if (!map.containsKey("q")) {
            map.putAll(Q(rVar));
        }
        if (rVar.Y() != null && !rVar.Y().isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "list_id", rVar.Y());
        } else {
            String a2 = this.b.a();
            rVar.Z(a2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "list_id", a2);
        }
        String c2 = rVar.c();
        Map<String, String> ad = rVar.ad();
        if (!TextUtils.isEmpty(c2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "q_search", c2);
        } else if (ad != null && ad.containsKey("q_search")) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "q_search", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(ad, "q_search"));
        }
        SearchRequestParamsViewModel searchRequestParamsViewModel = this.E;
        if (searchRequestParamsViewModel != null) {
            String e = searchRequestParamsViewModel.e();
            if (!TextUtils.isEmpty(e) && !map.containsKey("q_search")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "q_search", e);
            }
            this.E.f((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "q_search"));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "item_ver", "lzqq");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_sn", "10015");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "install_token", DeviceUtil.getUUID(PddActivityThread.getApplication()));
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(map, "search_result.html");
        if (rVar.aj()) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "is_new_query", str);
        if (this.H) {
            this.H = false;
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "is_page_init", "1");
        }
        MainSearchViewModel mainSearchViewModel2 = this.D;
        if (mainSearchViewModel2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "referer_params", mainSearchViewModel2.G());
            String J = this.D.J();
            if (!TextUtils.isEmpty(J)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "search_trans_params", J);
            }
            if (l != 1) {
                String O = this.D.O();
                if (!TextUtils.isEmpty(O)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, "clicked_sp_card_ids", O);
                }
            }
            String R = this.D.R();
            if (!TextUtils.isEmpty(R)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "keyboard_extension_strategy_info", R);
            }
        }
        if (com.xunmeng.pinduoduo.search.s.u.i()) {
            if (i == 0) {
                i = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_search_user_close_remote_address_filter_duration_org_1", "86400"));
            }
            if (com.xunmeng.pinduoduo.app_search_common.g.i.k() > 0 && System.currentTimeMillis() - com.xunmeng.pinduoduo.app_search_common.g.i.k() < i * 1000) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "remote_pre_filter_close", "1");
            }
        }
        return j;
    }

    public void q(SearchResponse searchResponse) {
        List<com.xunmeng.pinduoduo.search.f.a.a> expansionList;
        if (com.android.efix.d.c(new Object[]{searchResponse}, this, f20193a, false, 11432).f1422a || searchResponse == null || (expansionList = searchResponse.getExpansionList()) == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(expansionList);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.search.f.a.a aVar = (com.xunmeng.pinduoduo.search.f.a.a) V.next();
            if (aVar != null && aVar.f()) {
                Object h = aVar.h();
                if (h instanceof SearchDynamicViewEntity) {
                    if (((SearchDynamicViewEntity) h).getItemSpan() == 2) {
                        com.xunmeng.pinduoduo.search.lego.i.e(h, 1);
                    } else {
                        com.xunmeng.pinduoduo.search.lego.i.e(h, searchResponse.getStyle());
                    }
                }
            }
        }
    }

    public void r(SearchResponse searchResponse) {
        com.xunmeng.pinduoduo.search.entity.f headerResponse;
        boolean z;
        if (com.android.efix.d.c(new Object[]{searchResponse}, this, f20193a, false, 11434).f1422a || searchResponse == null || (headerResponse = searchResponse.getHeaderResponse()) == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(headerResponse.b());
        while (V.hasNext()) {
            f.a aVar = (f.a) V.next();
            if (aVar != null && aVar.c() == 18) {
                SearchDynamicViewEntity b = aVar.b();
                if (b == null) {
                    V.remove();
                } else {
                    JsonElement data = b.getData();
                    if (data != null && data.isJsonObject()) {
                        JsonObject asJsonObject = data.getAsJsonObject();
                        if (asJsonObject.has("items")) {
                            JsonElement jsonElement = asJsonObject.get("items");
                            if (jsonElement == null || (jsonElement.isJsonArray() && jsonElement.getAsJsonArray().f() == 0)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074KL", "0");
                                V.remove();
                            }
                        }
                        if (!com.xunmeng.pinduoduo.search.lego.i.e(b, 1)) {
                            V.remove();
                        }
                    } else {
                        V.remove();
                    }
                }
            }
        }
    }

    public void s(final com.xunmeng.pinduoduo.search.entity.r rVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{rVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20193a, false, 11447).f1422a) {
            return;
        }
        L(rVar);
        if (!z) {
            this.g = 0;
            this.h = com.pushsdk.a.d;
        }
        this.z = rVar.k();
        this.A = rVar.I();
        final HashMap hashMap = new HashMap(8);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "q", this.z);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page", String.valueOf(rVar.l()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "size", "20");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "flip", this.h);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_met", this.A);
        SearchRequestParamsViewModel searchRequestParamsViewModel = this.E;
        if (searchRequestParamsViewModel != null) {
            searchRequestParamsViewModel.d(hashMap, true);
        }
        MainSearchViewModel mainSearchViewModel = this.D;
        if (mainSearchViewModel != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, mainSearchViewModel.i());
        }
        HttpCall.get().method("get").tag(R()).url(com.xunmeng.pinduoduo.search.s.z.b(hashMap, 2)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.search.search_mall.j>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchRequestController.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20195a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.search.search_mall.j jVar) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i2), jVar}, this, f20195a, false, 11319).f1422a && jVar != null && !SearchRequestController.this.l()) {
                    SearchRequestController.this.h = jVar.b();
                    SearchRequestController.this.g = rVar.l();
                    if (SearchRequestController.this.c != null) {
                        SearchRequestController.this.c.x(i2, rVar, jVar, hashMap);
                        return;
                    }
                    SearchRequestController searchRequestController = SearchRequestController.this;
                    searchRequestController.d = new a().f(i2).e(4).d().g(rVar).j(jVar).h(hashMap);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f20195a, false, 11327).f1422a || SearchRequestController.this.l()) {
                    return;
                }
                super.onEndCall();
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.y(rVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20195a, false, 11324).f1422a) {
                    return;
                }
                super.onFailure(exc);
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.A(rVar, exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f20195a, false, 11321).f1422a) {
                    return;
                }
                super.onResponseError(i2, httpError);
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.z(i2, rVar, httpError);
                }
            }
        }).build().execute();
    }

    public void t(String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20193a, false, 11453).f1422a) {
            return;
        }
        s(com.xunmeng.pinduoduo.search.entity.r.e().H("mall").h(this.g + 1).T(!z ? 1 : 0).J(str2).f(str), z);
    }

    public void u(final com.xunmeng.pinduoduo.search.entity.r rVar, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{rVar, map}, this, f20193a, false, 11456).f1422a || rVar == null) {
            return;
        }
        L(rVar);
        com.xunmeng.pinduoduo.search.viewmodel.a.i = rVar;
        if (map == null) {
            map = new HashMap<>();
        }
        boolean ah = rVar.ah();
        if (ah) {
            rVar.h(this.g + 1);
        } else if (rVar.a()) {
            rVar.h(this.g);
        } else {
            this.h = com.pushsdk.a.d;
            rVar.h(1);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "q", rVar.k());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "size", "20");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "search_met", rVar.I());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "sort", rVar.m());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page", String.valueOf(rVar.l()));
        if (ah || rVar.a()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "flip", this.h);
        }
        MainSearchViewModel mainSearchViewModel = this.D;
        if (mainSearchViewModel != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, Consts.PAGE_SOURCE, mainSearchViewModel.i());
        }
        SearchRequestParamsViewModel searchRequestParamsViewModel = this.E;
        if (searchRequestParamsViewModel != null) {
            searchRequestParamsViewModel.d(map, true);
        }
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(map, "search_result.html");
        HttpCall.get().method("GET").tag(R()).url(com.xunmeng.pinduoduo.search.s.z.b(map, 2)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.search.search_mall.j>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchRequestController.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20196a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.search.search_mall.j jVar) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i2), jVar}, this, f20196a, false, 11320).f1422a && jVar != null && !SearchRequestController.this.l()) {
                    SearchRequestController.this.g = rVar.l();
                    SearchRequestController.this.h = jVar.b();
                    if (SearchRequestController.this.c != null) {
                        if (rVar.a()) {
                            SearchRequestController.this.c.w(i2, rVar, jVar, map);
                            return;
                        } else {
                            SearchRequestController.this.c.x(i2, rVar, jVar, map);
                            return;
                        }
                    }
                    SearchRequestController searchRequestController = SearchRequestController.this;
                    searchRequestController.d = new a().f(i2).e(4).d().g(rVar).j(jVar).h(map);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f20196a, false, 11330).f1422a || SearchRequestController.this.l()) {
                    return;
                }
                super.onEndCall();
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.y(rVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20196a, false, 11328).f1422a) {
                    return;
                }
                super.onFailure(exc);
                PLog.logE("Search.SearchRequestController", "mall onFailure" + com.xunmeng.pinduoduo.aop_defensor.l.s(exc), "0");
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.A(rVar, exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f20196a, false, 11325).f1422a) {
                    return;
                }
                super.onResponseError(i2, httpError);
                PLog.logE(com.pushsdk.a.d, "\u0005\u00074KH", "0");
                if (SearchRequestController.this.c != null) {
                    SearchRequestController.this.c.z(i2, rVar, httpError);
                }
            }
        }).build().execute();
    }

    public void w(com.xunmeng.pinduoduo.search.entity.r rVar) {
        this.G = rVar;
    }

    public com.xunmeng.pinduoduo.search.entity.r v() {
        return this.G;
    }

    public com.xunmeng.pinduoduo.search.s.t x() {
        return this.b;
    }
}
