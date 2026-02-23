package com.xunmeng.pinduoduo.app_search_common.history.internal;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.g.m;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel;
import com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView;
import com.xunmeng.pinduoduo.app_search_common.widgets.SearchSeeMoreTagLayout;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BaseSearchHistoryFragment extends SlidePDDFragment implements View.OnClickListener, SearchBarView.a, TagCloudLayout.TagItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected View f7817a;
    protected SearchSeeMoreTagLayout d;
    protected IconSVGView e;
    protected SearchBarView f;
    protected ViewGroup g;
    protected TextView h;
    protected IconSVGView i;
    protected SearchHistoryModel j;
    protected a k;
    protected Context l;
    private final Observer b = new Observer(this) { // from class: com.xunmeng.pinduoduo.app_search_common.history.internal.b

        /* renamed from: a  reason: collision with root package name */
        private final BaseSearchHistoryFragment f7819a;

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            this.f7819a.E(observable, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7819a = this;
        }
    };
    protected View.OnClickListener m = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_search_common.history.internal.c

        /* renamed from: a  reason: collision with root package name */
        private final BaseSearchHistoryFragment f7820a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7820a.C(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7820a = this;
        }
    };
    protected View.OnClickListener n = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_search_common.history.internal.d

        /* renamed from: a  reason: collision with root package name */
        private final BaseSearchHistoryFragment f7821a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7821a.B(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7821a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(View view) {
        a aVar = this.k;
        if (aVar == null) {
            return;
        }
        boolean z = !aVar.d;
        SearchSeeMoreTagLayout searchSeeMoreTagLayout = this.d;
        if (searchSeeMoreTagLayout != null) {
            searchSeeMoreTagLayout.a(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        List<String> list;
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null) {
            list = searchHistoryModel.get();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty() && i >= 0 && i < l.u(list)) {
            y((String) l.y(list, i), 4);
        }
    }

    protected void p() {
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null) {
            searchHistoryModel.bindContext(this.l);
            this.j.setCacheKey(u());
            this.j.registerObserver(this.b);
        }
    }

    protected void s() {
        List<String> list;
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null) {
            list = searchHistoryModel.get();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            a t = t();
            if (t != null) {
                t.m(list);
            }
            View view = this.f7817a;
            if (view != null) {
                l.T(view, 0);
                return;
            }
            return;
        }
        View view2 = this.f7817a;
        if (view2 != null) {
            l.T(view2, 8);
        }
    }

    protected a t() {
        if (this.k == null && this.l != null) {
            this.k = new a(this.l);
        }
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        SearchHistoryModel searchHistoryModel;
        Object tag = view.getTag();
        if (tag instanceof View) {
            Object tag2 = ((View) tag).getTag();
            if ((tag2 instanceof Integer) && (searchHistoryModel = this.j) != null) {
                searchHistoryModel.deleteGoodsItem(p.b((Integer) tag2));
            }
        }
        a aVar = this.k;
        if (aVar != null) {
            aVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D() {
        SearchBarView searchBarView;
        if (isAdded() && (searchBarView = this.f) != null) {
            searchBarView.getEtInput().requestFocus();
            showSoftInputFromWindow(getContext(), this.f.getEtInput());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(Observable observable, Object obj) {
        if (isAdded() && this.f7817a != null) {
            s();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        return layoutInflater.inflate(r(), viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("BaseSearchHistoryFragment#showSoftInputAtSearchBar", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_search_common.history.internal.e

            /* renamed from: a  reason: collision with root package name */
            private final BaseSearchHistoryFragment f7822a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7822a.D();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7822a = this;
            }
        }, 200L);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        o();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.l = context;
        if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
            this.j = (SearchHistoryModel) ViewModelProviders.of((FragmentActivity) context).get(SearchHistoryModel.class);
        } else {
            this.j = new SearchHistoryModel();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        a aVar = this.k;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SearchHistoryModel searchHistoryModel;
        if (view.getId() == R.id.pdd_res_0x7f090118 && (searchHistoryModel = this.j) != null) {
            searchHistoryModel.clear();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().setSoftInputMode(34);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null) {
            searchHistoryModel.unregisterObserver();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null) {
            searchHistoryModel.notifyOnMainThread();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        p();
        q(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q(View view) {
        SearchBarView searchBarView = (SearchBarView) view.findViewById(R.id.pdd_res_0x7f0914c8);
        this.f = searchBarView;
        if (searchBarView != null) {
            searchBarView.setListener(this);
        }
        this.f7817a = view.findViewById(R.id.pdd_res_0x7f090117);
        this.e = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090118);
        this.d = (SearchSeeMoreTagLayout) view.findViewById(R.id.pdd_res_0x7f090119);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f09011a);
        this.i = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09011b);
        IconSVGView iconSVGView = this.e;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(this);
        }
        a t = t();
        a aVar = this.k;
        if (aVar != null) {
            aVar.l = false;
            this.k.c = this.m;
            this.k.s(this.n);
        }
        SearchSeeMoreTagLayout searchSeeMoreTagLayout = this.d;
        if (searchSeeMoreTagLayout != null) {
            searchSeeMoreTagLayout.setItemClickListener(this);
            this.d.setAdapter(t);
            this.d.setEnableShowSeeMore(v());
        }
        SearchHistoryModel searchHistoryModel = this.j;
        if (searchHistoryModel != null && !searchHistoryModel.isRead()) {
            this.j.readFromCache();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView.a
    public void w(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView.a
    public void y(String str, int i) {
        SearchHistoryModel searchHistoryModel;
        if (m.b(str)) {
            ToastUtil.showToast(this.l, ImString.get(R.string.app_search_common_search_content_can_not_empty));
            return;
        }
        if (z(str, i) && (searchHistoryModel = this.j) != null) {
            searchHistoryModel.add(str);
        }
        A(str, i);
    }

    public void A(String str, int i) {
    }

    public boolean z(String str, int i) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView.a
    public void x(View view) {
    }

    public int r() {
        return R.layout.pdd_res_0x7f0c0042;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return false;
    }

    public String u() {
        return "96f1ec8ec5ed50cfbb58d835adcced07";
    }

    protected boolean v() {
        return false;
    }
}
