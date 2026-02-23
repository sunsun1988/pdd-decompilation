package com.xunmeng.pinduoduo.timeline.goods_selection;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.timeline.c.bj;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.MomentsCommentGoodsViewModel;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsCommentGoodsPurchasedPresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.view.MomentsCommentGoodsEmptyDataStateView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsPurchasedFragment extends MomentsCommentGoodsBaseFragment<TimelineInternalServiceImpl, com.xunmeng.pinduoduo.timeline.presenter.ba, MomentsCommentGoodsPurchasedPresenter> implements BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.timeline.presenter.ba {
    private static final String B = "MomentsCommentGoodsPurchasedFragment";
    private ProductListView C;
    private View D;
    private bj E;
    private int F;
    private int G;
    private boolean H;
    private ImpressionTracker I;

    private void J() {
        showLoading(com.pushsdk.a.d, new String[0]);
        onPullRefresh();
    }

    private void K() {
        L(true);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        L(false);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        this.G = 0;
        K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean A(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        if (cVar.e == 1) {
            return true;
        }
        return false;
    }

    public static MomentsCommentGoodsPurchasedFragment s(int i) {
        MomentsCommentGoodsPurchasedFragment momentsCommentGoodsPurchasedFragment = new MomentsCommentGoodsPurchasedFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("scene_type", i);
        momentsCommentGoodsPurchasedFragment.setArguments(bundle);
        return momentsCommentGoodsPurchasedFragment;
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void h() {
        bj bjVar = this.E;
        if (bjVar != null) {
            bjVar.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void i(CommentPostcard commentPostcard) {
        bj bjVar = this.E;
        if (bjVar != null) {
            bjVar.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void l(View view) {
        if (this.b) {
            return;
        }
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09144b);
        this.C = productListView;
        productListView.setPullRefreshEnabled(true);
        this.C.setOnRefreshListener(this);
        this.C.setLoadWhenScrollSlow(false);
        this.C.setLayoutManager(new LinearLayoutManager(getContext()));
        this.C.setItemViewCacheSize(0);
        bj bjVar = new bj(this, this.F);
        this.E = bjVar;
        bjVar.setPreLoading(true);
        this.E.setOnBindListener(this);
        this.E.setOnLoadMoreListener(this);
        this.C.setAdapter(this.E);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090856);
        this.D = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.aq

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsPurchasedFragment f23268a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23268a.w(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23268a = this;
            }
        });
        ProductListView productListView2 = this.C;
        bj bjVar2 = this.E;
        this.I = new ImpressionTracker(new RecyclerViewTrackableManager(productListView2, bjVar2, bjVar2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    public void n() {
        ProductListView productListView = this.C;
        if (productListView != null) {
            productListView.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        int i2;
        View view = this.D;
        if (i > 10) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(View view) {
        this.C.scrollToPosition(5);
        this.C.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        t((MomentsGoodsListResponse) cVar.f23293a, cVar.b, cVar.d);
    }

    private void L(final boolean z) {
        if (g()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ar
                private final MomentsCommentGoodsPurchasedFragment b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.v(this.c, (MomentsCommentGoodsViewModel) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = z;
                }
            });
        } else {
            ((MomentsCommentGoodsPurchasedPresenter) this.f23252a).queryPurchasedGoodsList(requestTag(), this.F, this.G, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!this.b) {
            MomentsCommentGoodsEmptyDataStateView momentsCommentGoodsEmptyDataStateView = new MomentsCommentGoodsEmptyDataStateView(getErrorStateView().getContext());
            momentsCommentGoodsEmptyDataStateView.setHint(ImString.get(R.string.app_timeline_comment_goods_purchased_tab_empty_tip));
            momentsCommentGoodsEmptyDataStateView.setTipLite(ImString.get(R.string.app_timeline_comments_goods_head));
            momentsCommentGoodsEmptyDataStateView.setEmptyImgIconView(ImString.get(R.string.app_timeline_comment_goods_purchased_tab_empty_icon));
            momentsCommentGoodsEmptyDataStateView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            getErrorStateView().replaceNoDataHintView(momentsCommentGoodsEmptyDataStateView);
            dismissErrorStateView();
            J();
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).h(ao.f23267a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ap
            private final MomentsCommentGoodsPurchasedFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.x((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.I;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment, com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.F = arguments.getInt("scene_type");
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImpressionTracker impressionTracker = this.I;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.ba
    public void t(MomentsGoodsListResponse momentsGoodsListResponse, int i, int i2) {
        boolean z;
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext())) {
            hideLoading();
            dismissErrorStateView();
            if (momentsGoodsListResponse == null) {
                this.C.stopRefresh();
                this.E.stopLoadingMore(false);
                if (i != 0) {
                    showErrorStateView(i);
                    return;
                } else if (this.E.b()) {
                    getErrorStateView().updateState(ErrorState.EMPTY_DATA);
                    return;
                } else {
                    return;
                }
            }
            List<CommentPostcard> goodsList = momentsGoodsListResponse.getGoodsList();
            int offset = momentsGoodsListResponse.getOffset();
            boolean isHasMore = momentsGoodsListResponse.isHasMore();
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            bj bjVar = this.E;
                            if (bjVar != null) {
                                bjVar.stopLoadingMore(false);
                            }
                            ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                            return;
                        }
                        return;
                    }
                    this.G = offset;
                    this.E.stopLoadingMore(true);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > 0) {
                        this.E.setHasMorePage(isHasMore);
                    } else {
                        this.E.setHasMorePage(false);
                    }
                    this.E.a(goodsList, false);
                    return;
                }
                this.C.stopRefresh();
                showErrorStateView(i);
                ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                return;
            }
            this.G = offset;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > 0) {
                z = true;
            } else {
                z = false;
            }
            this.H = z;
            this.C.stopRefresh();
            if (this.H) {
                this.E.setHasMorePage(isHasMore);
            } else {
                this.E.setHasMorePage(false);
            }
            this.E.a(goodsList, true);
            if (this.E.b()) {
                getErrorStateView().updateState(ErrorState.EMPTY_DATA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(boolean z, MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        momentsCommentGoodsViewModel.m(requestTag(), com.pushsdk.a.d, this.f, this.G, 20, 1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(MutableLiveData mutableLiveData) {
        mutableLiveData.observe(getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.as

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsPurchasedFragment f23269a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23269a.y((com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23269a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c cVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(cVar).g(at.f23270a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.au
            private final MomentsCommentGoodsPurchasedFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.z((com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected int k() {
        return R.layout.pdd_res_0x7f0c0643;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        onPullRefresh();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
