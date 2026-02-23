package com.xunmeng.pinduoduo.search.fragment;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.ui.widget.SuggestionEditText;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchSuggestFragment extends PDDFragment {
    private SuggestionEditText p;
    private LiveDataBus q;
    private MainSearchViewModel r;
    private com.xunmeng.pinduoduo.search.q.h s;
    private com.xunmeng.pinduoduo.search.q.a t;
    private boolean v;
    private int w;
    @EventTrackInfo(key = "page_sn", value = "31592")
    private final String pageSn = "31592";
    @EventTrackInfo(key = "page_name", value = "search_active")
    private final String pageName = "search_active";
    private boolean u = false;
    private Observer<String> x = new Observer<String>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchSuggestFragment.1
        @Override // android.arch.lifecycle.Observer
        /* renamed from: b */
        public void onChanged(String str) {
            if (SearchSuggestFragment.this.s != null) {
                SearchSuggestFragment.this.s.F();
            }
        }
    };
    private com.xunmeng.pinduoduo.search.k.m y = new com.xunmeng.pinduoduo.search.k.m() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchSuggestFragment.2
        @Override // com.xunmeng.pinduoduo.search.k.m
        public void b(int i, String str, com.xunmeng.pinduoduo.search.q.a.d dVar, Map<String, String> map) {
            int i2;
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            int i3 = dVar.f7785a;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 7) {
                            if (i3 == 11) {
                                SearchSuggestFragment.this.D(dVar);
                                return;
                            }
                            return;
                        }
                    } else {
                        com.xunmeng.pinduoduo.search.q.a.b h = dVar.h();
                        if (h != null && !TextUtils.isEmpty(h.c())) {
                            com.xunmeng.pinduoduo.search.s.j.c(SearchSuggestFragment.this.getContext(), RouterService.getInstance().url2ForwardProps(h.c()), com.xunmeng.pinduoduo.search.r.af.f(SearchSuggestFragment.this).click().pageElSn(792026).appendSafely("scene_name", h.i()).track());
                            return;
                        }
                        return;
                    }
                } else {
                    com.xunmeng.pinduoduo.search.common_mall.c g = dVar.g();
                    if (g != null && !TextUtils.isEmpty(g.getPddRoute())) {
                        if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
                            SearchSuggestFragment.this.q.a("opt_history_save", SearchHistoryEntity.class).setValue(new SearchHistoryEntity(str, str, 2));
                        } else {
                            SearchSuggestFragment.this.q.a("history_save", String.class).setValue(str);
                        }
                        EventTrackSafetyUtils.Builder f = com.xunmeng.pinduoduo.search.r.af.f(SearchSuggestFragment.this);
                        if (SearchSuggestFragment.this.u) {
                            i2 = 1032239;
                        } else {
                            i2 = 524348;
                        }
                        EventTrackSafetyUtils.Builder click = f.pageElSn(i2).pageSection("rec_query_list").append("mall_id", g.getMallId()).appendSafely("q_search", (Object) g.a()).appendSafely("mall_type", g.getMallType()).click();
                        click.track();
                        String pddRoute = g.getPddRoute();
                        if (pddRoute != null) {
                            String str2 = "?";
                            if (pddRoute.contains("?")) {
                                str2 = "&";
                            }
                            com.xunmeng.pinduoduo.search.s.j.c(SearchSuggestFragment.this.getContext(), RouterService.getInstance().url2ForwardProps(pddRoute.concat(str2).concat("page_from=").concat("23")), click.getEventMap());
                            return;
                        }
                        return;
                    }
                    PLog.logI("Search.SearchSuggestFragment", "suggestion direct mall have invalid pdd route," + dVar.toString(), "0");
                    return;
                }
            }
            String d = dVar.d();
            if (!TextUtils.isEmpty(d)) {
                StringBuilder sb = new StringBuilder();
                List<String> e = dVar.e();
                if (e != null && !e.isEmpty()) {
                    for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(e); i4++) {
                        sb.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(e, i4));
                        if (i4 != com.xunmeng.pinduoduo.aop_defensor.l.u(e) - 1) {
                            sb.append(",");
                        }
                    }
                }
                SearchSuggestFragment searchSuggestFragment = SearchSuggestFragment.this;
                String valueOf = String.valueOf(i);
                String value = SearchSuggestFragment.this.r.u().getValue();
                SearchSuggestFragment.this.e(d, 16, i, com.xunmeng.pinduoduo.search.r.c.e(searchSuggestFragment, "rec_sort", str, d, valueOf, map, value, SearchSuggestFragment.this.r.m() + com.pushsdk.a.d, dVar.b, sb.toString()));
            }
        }
    };
    private final com.xunmeng.pinduoduo.app_search_common.d.e z = new com.xunmeng.pinduoduo.app_search_common.d.e(this) { // from class: com.xunmeng.pinduoduo.search.fragment.bc
        private final SearchSuggestFragment b;

        @Override // com.xunmeng.pinduoduo.app_search_common.d.e
        public void a(Object obj, String str, String str2, String str3, int i) {
            this.b.i(obj, str, str2, str3, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private boolean A = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Object obj, String str, String str2, String str3, int i) {
        if (obj instanceof com.xunmeng.pinduoduo.search.q.a.d) {
            com.xunmeng.pinduoduo.search.q.a.d dVar = (com.xunmeng.pinduoduo.search.q.a.d) obj;
            String d = dVar.d();
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sug_sn", str);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "target_button_query", str3);
            List<String> f = dVar.f();
            if (f != null) {
                StringBuilder sb = new StringBuilder();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f);
                while (V.hasNext()) {
                    String str4 = (String) V.next();
                    if (!TextUtils.isEmpty(str4)) {
                        sb.append(str4);
                        sb.append(",");
                    }
                }
                int length = sb.length();
                if (length >= 1) {
                    sb.delete(length - 1, length);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_name", sb.toString());
            }
            this.q.a("search", com.xunmeng.pinduoduo.search.entity.r.class).setValue(com.xunmeng.pinduoduo.search.entity.r.e().f(d).p("rec_sort").J("suggestion").L(16).T(true).N(true).H(this.r.u().getValue()).O(str3).ae(com.xunmeng.pinduoduo.search.r.c.e(this, "rec_sort", str2, d + " " + str3, String.valueOf(i), hashMap, this.r.u().getValue(), this.r.m() + com.pushsdk.a.d, dVar.b, null)));
        }
    }

    private void C() {
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.B();
        }
    }

    public void a(Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer) {
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.D(this, observer);
        }
    }

    public void b(Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer) {
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.E(observer);
        }
    }

    public void f(boolean z) {
        this.u = z;
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.o().k(this.u);
        }
    }

    public void h(boolean z, int i) {
        this.v = z;
        this.w = i;
        com.xunmeng.pinduoduo.search.q.a aVar = this.t;
        if (aVar != null) {
            aVar.e(z, i);
        }
    }

    private void B(View view) {
        Fragment parentFragment = getParentFragment();
        if (this.p == null && (parentFragment instanceof SearchInputFragment)) {
            this.p = ((SearchInputFragment) parentFragment).O();
        }
        SuggestionEditText suggestionEditText = this.p;
        if (suggestionEditText == null) {
            return;
        }
        this.s = new com.xunmeng.pinduoduo.search.q.h(this, view, suggestionEditText, this.u);
        com.xunmeng.pinduoduo.search.q.a aVar = new com.xunmeng.pinduoduo.search.q.a(this, view, this.r);
        this.t = aVar;
        aVar.a(this.s);
        this.s.G(this.t);
        this.t.e(this.v, this.w);
        this.s.o().o(this.A);
        this.s.n().s(this.y).t(this.z);
        d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(com.xunmeng.pinduoduo.search.q.a.d dVar) {
        com.xunmeng.pinduoduo.search.q.a.c j = dVar.j();
        if (j == null) {
            return;
        }
        String f = j.f();
        if (!TextUtils.isEmpty(f)) {
            com.xunmeng.pinduoduo.search.s.j.c(getContext(), RouterService.getInstance().url2ForwardProps(f), com.xunmeng.pinduoduo.search.r.af.f(this).pageElSn(1932183).append("q_search", (Object) dVar.b).click().track());
        }
    }

    public void d(boolean z) {
        String charSequence;
        if (!isAdded()) {
            return;
        }
        if (!z) {
            com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.p);
        }
        SuggestionEditText suggestionEditText = this.p;
        if (suggestionEditText != null && this.s != null) {
            Editable text = suggestionEditText.getText();
            if (z) {
                this.s.g = true;
            }
            com.xunmeng.pinduoduo.search.q.h hVar = this.s;
            if (text == null) {
                charSequence = com.pushsdk.a.d;
            } else {
                charSequence = text.toString();
            }
            hVar.s(charSequence, true);
        }
    }

    public void e(String str, int i, int i2, Map<String, String> map) {
        if (com.xunmeng.pinduoduo.app_search_common.g.m.b(str)) {
            ToastUtil.showToast(getContext(), ImString.get(R.string.app_search_common_search_content_can_not_empty));
            return;
        }
        this.q.a("search", com.xunmeng.pinduoduo.search.entity.r.class).setValue(com.xunmeng.pinduoduo.search.entity.r.e().f(str).p("rec_sort").J("suggestion").L(i2).T(true).N(true).H(this.r.u().getValue()).ae(map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean hasPageContext() {
        return com.xunmeng.pinduoduo.search.s.u.L();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0466, viewGroup, false);
        B(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof SearchInputFragment) {
                ((SearchInputFragment) parentFragment).K(this);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            this.q = (LiveDataBus) ViewModelProviders.of(fragmentActivity).get(LiveDataBus.class);
            this.r = (MainSearchViewModel) ViewModelProviders.of(fragmentActivity).get(MainSearchViewModel.class);
            this.q.a("refresh_sug_data", String.class).observe(this, this.x);
            if (com.xunmeng.pinduoduo.search.s.u.r()) {
                this.q.a("search_result_page_back", String.class).observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.bd

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchSuggestFragment f20232a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f20232a.j((String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20232a = this;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.v();
        }
        this.q.a("refresh_sug_data", String.class).removeObserver(this.x);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            if (z) {
                hVar.q();
                this.s.u();
            }
            this.s.g = !z;
        }
        com.xunmeng.pinduoduo.search.q.a aVar = this.t;
        if (aVar != null) {
            aVar.b(null, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.xunmeng.pinduoduo.search.q.h hVar = this.s;
        if (hVar != null) {
            hVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
        if (!com.xunmeng.pinduoduo.search.s.u.L()) {
            super.registerEpvTracker();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        if (!com.xunmeng.pinduoduo.search.s.u.L()) {
            super.statPV(map);
        }
    }

    public void c(SuggestionEditText suggestionEditText) {
        this.p = suggestionEditText;
    }

    public void g(boolean z) {
        this.A = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str) {
        C();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
    }
}
