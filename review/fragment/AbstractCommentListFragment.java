package com.xunmeng.pinduoduo.review.fragment;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.review.a.q;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class AbstractCommentListFragment extends GoodsInnerFragment implements BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.review.utils.a.b {
    protected ProductListView c;
    protected LinearLayoutManager d;
    protected View e;
    protected q f;
    protected View g;
    protected String h;
    protected View i;
    protected TextView j;
    protected com.xunmeng.pinduoduo.review.utils.a.b k;

    protected abstract void l(boolean z);

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        l(true);
    }

    public void m(String str) {
        this.h = str;
        l.O(this.j, str);
    }

    protected com.xunmeng.pinduoduo.review.utils.a.b n() {
        if (this.k == null) {
            this.k = new com.xunmeng.pinduoduo.review.utils.a.a();
        }
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.review.utils.a.b
    public void p() {
        com.xunmeng.pinduoduo.review.utils.a.b bVar = this.k;
        if (bVar != null) {
            bVar.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(RecyclerView.Adapter adapter, int i) {
        if (i > 10) {
            l.T(this.e, 0);
        } else {
            l.T(this.e, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        this.c.scrollToPosition(10);
        this.c.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0438, viewGroup, false);
        this.c = (ProductListView) inflate.findViewById(R.id.pdd_res_0x7f091328);
        this.d = new LinearLayoutManager(getContext());
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f090856);
        this.e = findViewById;
        findViewById.setTranslationY(ScreenUtil.dip2px(54.0f));
        this.g = inflate.findViewById(R.id.pdd_res_0x7f09011d);
        this.c.setAdapter(this.f);
        this.c.setLayoutManager(this.d);
        this.c.setPullRefreshEnabled(false);
        this.c.setOnRefreshListener(this);
        this.i = inflate.findViewById(R.id.pdd_res_0x7f090727);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09192e);
        this.c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.review.fragment.AbstractCommentListFragment.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (!TextUtils.isEmpty(AbstractCommentListFragment.this.h) && !com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (!(layoutManager instanceof LinearLayoutManager)) {
                        l.T(AbstractCommentListFragment.this.i, 8);
                        return;
                    }
                    if (AbstractCommentListFragment.this.f.s(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition())) {
                        l.T(AbstractCommentListFragment.this.i, 8);
                        return;
                    } else {
                        l.T(AbstractCommentListFragment.this.i, 0);
                        return;
                    }
                }
                l.T(AbstractCommentListFragment.this.i, 8);
            }
        });
        this.f.setOnLoadMoreListener(this);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final AbstractCommentListFragment f19853a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19853a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19853a = this;
            }
        });
        this.f.setOnBindListener(new BaseLoadingListAdapter.OnBindListener(this) { // from class: com.xunmeng.pinduoduo.review.fragment.b

            /* renamed from: a  reason: collision with root package name */
            private final AbstractCommentListFragment f19854a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
            public void onBind(RecyclerView.Adapter adapter, int i) {
                this.f19854a.r(adapter, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19854a = this;
            }
        });
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.review.utils.a.b
    public void o(com.xunmeng.pinduoduo.review.utils.a.c cVar) {
        n().o(cVar);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        hideLoading();
    }

    public void q(Runnable runnable) {
        ThreadPool.getInstance().uiTaskWithView(this.c, ThreadBiz.Goods, "AbstractCommentListFragment#postWithRecyclerView", runnable);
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
    public void onPullRefresh() {
        ProductListView$OnRefreshListener$$CC.onPullRefresh(this);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
