package com.xunmeng.pinduoduo.timeline.goods_selection;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.c.bo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsMallListResponse;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsCommentPostcardMallPresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.view.MomentsCommentGoodsEmptyDataStateView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentPostcardMallFragment extends MomentsCommentGoodsBaseFragment<TimelineInternalServiceImpl, com.xunmeng.pinduoduo.timeline.presenter.bc, MomentsCommentPostcardMallPresenter> implements BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.timeline.presenter.bc {
    private ImpressionTracker A;
    private ProductListView w;
    private View x;
    private bo y;
    private int z = 0;

    private void B() {
        showLoading(com.pushsdk.a.d, new String[0]);
        onPullRefresh();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        this.z = 0;
        C();
    }

    private void C() {
        ((MomentsCommentPostcardMallPresenter) this.f23252a).queryFavoriteMallList(requestTag(), this.z, 10, true);
    }

    public static MomentsCommentPostcardMallFragment s() {
        Bundle bundle = new Bundle();
        MomentsCommentPostcardMallFragment momentsCommentPostcardMallFragment = new MomentsCommentPostcardMallFragment();
        momentsCommentPostcardMallFragment.setArguments(bundle);
        return momentsCommentPostcardMallFragment;
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void h() {
        bo boVar = this.y;
        if (boVar != null) {
            boVar.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void i(CommentPostcard commentPostcard) {
        bo boVar = this.y;
        if (boVar != null) {
            boVar.c(commentPostcard);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    protected void l(View view) {
        if (this.b) {
            return;
        }
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09144c);
        this.w = productListView;
        productListView.setPullRefreshEnabled(true);
        this.w.setOnRefreshListener(this);
        this.w.setLoadWhenScrollSlow(false);
        this.w.setLayoutManager(new LinearLayoutManager(getContext()));
        this.w.setItemViewCacheSize(0);
        bo boVar = new bo(this, this.e);
        this.y = boVar;
        boVar.setPreLoading(true);
        this.y.setOnBindListener(this);
        this.y.setOnLoadMoreListener(this);
        this.w.setAdapter(this.y);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090856);
        this.x = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.bh

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentPostcardMallFragment f23279a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23279a.v(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23279a = this;
            }
        });
        ProductListView productListView2 = this.w;
        bo boVar2 = this.y;
        this.A = new ImpressionTracker(new RecyclerViewTrackableManager(productListView2, boVar2, boVar2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment
    public void n() {
        ProductListView productListView = this.w;
        if (productListView != null) {
            productListView.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        int i2;
        View view = this.x;
        if (i > 10) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        ((MomentsCommentPostcardMallPresenter) this.f23252a).queryFavoriteMallList(requestTag(), this.z, 10, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(View view) {
        this.w.scrollToPosition(5);
        this.w.smoothScrollToPosition(0);
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!this.b) {
            MomentsCommentGoodsEmptyDataStateView momentsCommentGoodsEmptyDataStateView = new MomentsCommentGoodsEmptyDataStateView(getErrorStateView().getContext());
            momentsCommentGoodsEmptyDataStateView.setHint(ImString.get(R.string.app_timeline_comment_goods_mall_tab_empty_tip));
            momentsCommentGoodsEmptyDataStateView.setEmptyImgIconView(ImString.get(R.string.app_timeline_comment_mall_tab_empty_icon));
            momentsCommentGoodsEmptyDataStateView.setTipLite(ImString.get(R.string.app_timeline_comments_postcard_mall_lite));
            momentsCommentGoodsEmptyDataStateView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            getErrorStateView().replaceNoDataHintView(momentsCommentGoodsEmptyDataStateView);
            dismissErrorStateView();
            B();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.A;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImpressionTracker impressionTracker = this.A;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bc
    public void t(MomentsMallListResponse momentsMallListResponse, int i, int i2) {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext())) {
            hideLoading();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075d8\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", momentsMallListResponse, Integer.valueOf(i), Integer.valueOf(i2));
            dismissErrorStateView();
            if (momentsMallListResponse == null) {
                this.w.stopRefresh();
                this.y.stopLoadingMore(false);
                if (i != 0) {
                    showErrorStateView(i);
                    return;
                } else if (this.y.b()) {
                    getErrorStateView().updateState(ErrorState.EMPTY_DATA);
                    return;
                } else {
                    return;
                }
            }
            List<Moment.Mall> mallList = momentsMallListResponse.getMallList();
            boolean isHasMore = momentsMallListResponse.isHasMore();
            int offset = momentsMallListResponse.getOffset();
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            bo boVar = this.y;
                            if (boVar != null) {
                                boVar.stopLoadingMore(false);
                            }
                            ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                            return;
                        }
                        return;
                    }
                    this.y.stopLoadingMore(true);
                    this.y.setHasMorePage(isHasMore);
                    this.z = offset;
                    this.y.a(mallList, false);
                    return;
                }
                this.w.stopRefresh();
                showErrorStateView(i);
                ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_base_request_fail));
                return;
            }
            this.w.stopRefresh();
            this.y.setHasMorePage(isHasMore);
            this.z = offset;
            this.y.a(mallList, true);
            if (this.y.b()) {
                getErrorStateView().updateState(ErrorState.EMPTY_DATA);
            }
        }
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
        return R.layout.pdd_res_0x7f0c0645;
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
