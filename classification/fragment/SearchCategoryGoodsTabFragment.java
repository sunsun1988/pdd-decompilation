package com.xunmeng.pinduoduo.classification.fragment;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.classification.viewmodel.SearchCategoryViewModel;
import com.xunmeng.pinduoduo.classification.widgets.BanViewPager;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.TabBarViewTrackableManager;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SearchCategoryGoodsTabFragment extends PDDTabFragment implements View.OnClickListener, TabLayout.b, com.xunmeng.pinduoduo.classification.c.d {
    private TabLayout k;
    private BanViewPager l;
    @EventTrackInfo(key = "link_id")
    private String linkId;
    private View m;
    @EventTrackInfo(key = "_x_goods_id")
    private String mainGoodsId;
    private com.xunmeng.pinduoduo.classification.a.g n;
    private View o;
    @EventTrackInfo(key = "opt_cate1_id")
    private String opt1ID;
    @EventTrackInfo(key = "opt_cate2_id")
    private String opt2ID;
    @EventTrackInfo(key = "opt_cate3_id")
    private String opt3ID;
    @EventTrackInfo(key = "opt_type")
    private String optType;
    private TextView p;
    private SearchCategoryViewModel q;
    private com.xunmeng.pinduoduo.classification.k.d r;
    private ImpressionTracker s;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String source;
    private View t;
    @EventTrackInfo(key = "page_name")
    private String pageName = "search_opt";
    @EventTrackInfo(key = "page_sn")
    private String pageSn = "23699";
    @EventTrackInfo(key = "sort")
    private String sort = SearchSortType.DEFAULT.sort();

    @Override // com.xunmeng.pinduoduo.classification.c.d
    public void b() {
        showErrorStateView(-1);
    }

    private void u(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("save_opt_id", com.pushsdk.a.d);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.q.r(string);
    }

    private void w() {
        this.source = this.q.i();
        this.mainGoodsId = this.q.j();
        this.opt1ID = this.q.c();
        this.opt2ID = this.q.d();
        this.opt3ID = this.q.e();
        this.optType = this.q.h();
        this.linkId = this.q.u();
        x();
    }

    @Override // com.xunmeng.pinduoduo.classification.c.d
    public void a(com.xunmeng.pinduoduo.classification.entity.c cVar, List<com.xunmeng.pinduoduo.classification.entity.j> list) {
        this.n.b(list, this.opt3ID, cVar, this.l);
        dismissErrorStateView();
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
        this.n.c(dVar, this);
    }

    private void A(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090c02);
        this.m = findViewById;
        int i = 0;
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            this.m.setOnClickListener(this);
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.p = textView;
        if (textView != null) {
            if (!TextUtils.isEmpty(this.q.g())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, this.q.g());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, ImString.getString((int) R.string.app_classification_catgoods_default_title));
            }
        }
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090afc);
        this.o = findViewById2;
        if (findViewById2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
            this.o.setOnClickListener(this);
        }
        View findViewById3 = view.findViewById(R.id.pdd_res_0x7f090bea);
        this.t = findViewById3;
        if (findViewById3 != null) {
            if (!com.xunmeng.pinduoduo.classification.j.a.k()) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, i);
            this.t.setOnClickListener(this);
        }
    }

    private void v() {
        String str;
        Intent intent = requireActivity().getIntent();
        if (intent != null) {
            com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
            str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "pre_list_id");
        } else {
            str = null;
        }
        if (str == null) {
            str = com.xunmeng.pinduoduo.t.a.u();
        }
        this.r.d(str);
    }

    private void x() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.q.m(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.classification.fragment.k

            /* renamed from: a  reason: collision with root package name */
            private final SearchCategoryGoodsTabFragment f13296a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f13296a.g((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13296a = this;
            }
        });
        this.q.q(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.classification.fragment.l

            /* renamed from: a  reason: collision with root package name */
            private final SearchCategoryGoodsTabFragment f13297a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f13297a.f((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13297a = this;
            }
        });
        this.q.s(activity, new Observer(this) { // from class: com.xunmeng.pinduoduo.classification.fragment.m

            /* renamed from: a  reason: collision with root package name */
            private final SearchCategoryGoodsTabFragment f13298a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f13298a.e((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13298a = this;
            }
        });
    }

    private void y(View view) {
        A(view);
        z(view);
    }

    private void z(View view) {
        this.k = (TabLayout) view.findViewById(R.id.pdd_res_0x7f091603);
        this.l = (BanViewPager) view.findViewById(R.id.pdd_res_0x7f091e02);
        this.n = new com.xunmeng.pinduoduo.classification.a.g(getChildFragmentManager(), this.l, this);
        this.ad = this.l;
        this.ae = this.n;
        BanViewPager banViewPager = this.l;
        if (banViewPager != null) {
            banViewPager.setAdapter(this.n);
        }
        if (this.ad != null) {
            this.ad.addOnPageChangeListener(this);
        }
        TabLayout tabLayout = this.k;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.l);
            this.k.addOnTabSelectedListener(this);
            this.k.setIndicatorWidthWrapContent(true);
            this.k.setTabFakeBold(true);
            this.s = new ImpressionTracker(new TabBarViewTrackableManager(getContext(), this.k, this.n));
        }
    }

    @Override // com.xunmeng.pinduoduo.classification.c.d
    public Object d() {
        return requestTag();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.sort = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.opt3ID = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.p) == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0751, viewGroup, false);
        y(inflate);
        this.rootView = inflate;
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        w();
        u(bundle);
        v();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof FragmentActivity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000734I", "0");
            finish();
            return;
        }
        SearchCategoryViewModel searchCategoryViewModel = (SearchCategoryViewModel) ViewModelProviders.of((FragmentActivity) context).get(SearchCategoryViewModel.class);
        this.q = searchCategoryViewModel;
        this.r = new com.xunmeng.pinduoduo.classification.k.d(this, searchCategoryViewModel);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.s;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        if (view == this.o) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735b", "0");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (view == this.m) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735c", "0");
            com.xunmeng.pinduoduo.classification.d.b.c(view.getContext(), this.q, this.n.A());
        } else if (view == this.t) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735d", "0");
            NewEventTrackerUtils.with(this).pageElSn(6818448).click().track();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Consts.PAGE_SOURCE, "search");
                jSONObject.put("source_detail", "opt_rlt");
            } catch (JSONException e) {
                Logger.e("SearchCategoryGoodsTabFragment", e);
            }
            com.xunmeng.pinduoduo.app_search_common.g.d.c(getContext(), jSONObject, null, com.xunmeng.pinduoduo.app_search_common.g.j.b());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q.a(getArguments());
        if (!this.q.b()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007352", "0");
            finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.classification.j.d.c();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        v();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("save_opt_id", this.opt3ID);
    }

    @Override // com.xunmeng.pinduoduo.classification.c.d
    public void c(int i) {
        showErrorStateView(i);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabReselected(TabLayout.d dVar) {
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar) {
        com.xunmeng.android_ui.tablayout.g.a(this, dVar);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabUnselected(TabLayout.d dVar) {
    }
}
