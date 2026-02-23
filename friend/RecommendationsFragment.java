package com.xunmeng.pinduoduo.friend;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.GoodsListFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.friend.entity.FriendListResponse;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RecommendationsFragment extends GoodsListFragment<FriendListResponse, com.xunmeng.pinduoduo.friend.adapter.ar> implements com.xunmeng.pinduoduo.friend.listener.d, com.xunmeng.pinduoduo.friend.view.e {
    private com.xunmeng.pinduoduo.friend.f.i d;
    private ImpressionTracker e;
    private String f = com.pushsdk.a.d;
    private String g;
    private String h;
    @EventTrackInfo(key = "page_name", value = "recommended_friends")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10059")
    private String pageSn;

    @Override // com.xunmeng.pinduoduo.base.fragment.GoodsListFragment, com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        c(true);
        this.f = com.pushsdk.a.d;
        i(com.pushsdk.a.d);
    }

    private void i(String str) {
        this.d.h(this, str, getListId(), 20);
    }

    private void k(ForwardProps forwardProps) {
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                this.g = new JSONObject(forwardProps.getProps()).optString("list_id", com.pushsdk.a.d);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.view.e
    public void V(int i) {
        if (this.mProductListView.getAdapter() == null) {
            this.mProductListView.setAdapter(this.mAdapter);
            hideLoading();
        }
        ((com.xunmeng.pinduoduo.friend.adapter.ar) this.mAdapter).stopLoadingMore(false);
        this.mProductListView.stopRefresh();
        showErrorStateView(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.GoodsListFragment
    /* renamed from: b */
    public com.xunmeng.pinduoduo.friend.adapter.ar getAdapter() {
        com.xunmeng.pinduoduo.friend.adapter.ar arVar = new com.xunmeng.pinduoduo.friend.adapter.ar(getContext(), this, this);
        this.e = new ImpressionTracker(new RecyclerViewTrackableManager(this.mProductListView, arVar, arVar));
        return arVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        String str = this.h;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        i(this.f);
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public void t(boolean z) {
        if (((com.xunmeng.pinduoduo.friend.adapter.ar) this.mAdapter).getHasMorePage()) {
            onLoadMore();
        }
    }

    public void c(boolean z) {
        this.h = com.xunmeng.pinduoduo.social.common.m.b.a().b(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        JSONArray jSONArray;
        ForwardProps forwardProps;
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                jSONArray = new JSONObject(forwardProps.getProps()).getJSONArray("forward_rec_friend_filter_type");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            com.xunmeng.pinduoduo.friend.f.b bVar = new com.xunmeng.pinduoduo.friend.f.b(jSONArray);
            this.d = bVar;
            return bVar;
        }
        jSONArray = null;
        com.xunmeng.pinduoduo.friend.f.b bVar2 = new com.xunmeng.pinduoduo.friend.f.b(jSONArray);
        this.d = bVar2;
        return bVar2;
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public String j() {
        return com.xunmeng.pinduoduo.friend.listener.e.a(this);
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public String l() {
        return com.xunmeng.pinduoduo.friend.listener.e.b(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        showLoading(com.pushsdk.a.d, new String[0]);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            this.e.startTracking();
        } else {
            this.e.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!com.aimi.android.common.auth.b.K()) {
            onBack();
        }
        Bundle arguments = getArguments();
        ForwardProps forwardProps = null;
        if (arguments != null) {
            forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        }
        k(forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.GoodsListFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mProductListView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        super.showGo2Top(false);
        setTitle(ImString.get(R.string.app_friend_label_recommend_friend_v2));
        c(false);
        this.f = com.pushsdk.a.d;
        i(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.friend.view.e
    public void p(RecommendFriendResponse recommendFriendResponse, boolean z, boolean z2) {
        dismissErrorStateView();
        if (this.mProductListView.getAdapter() == null) {
            this.mProductListView.setAdapter(this.mAdapter);
            hideLoading();
        }
        this.f = recommendFriendResponse.getLastScid();
        PLog.logI("Pdd.RecommendationsFragment", "mLastScid: " + this.f + " data list size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(recommendFriendResponse.getList()) + " hasMore: " + z, "0");
        ((com.xunmeng.pinduoduo.friend.adapter.ar) this.mAdapter).setHasMorePage(z);
        ((com.xunmeng.pinduoduo.friend.adapter.ar) this.mAdapter).f(recommendFriendResponse.getList(), z2);
        ((com.xunmeng.pinduoduo.friend.adapter.ar) this.mAdapter).stopLoadingMore(true);
        this.mProductListView.stopRefresh();
        if (z2 && z && com.xunmeng.pinduoduo.aop_defensor.l.u(recommendFriendResponse.getList()) < 15) {
            onLoadMore();
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public com.xunmeng.pinduoduo.friend.view.c u() {
        return com.xunmeng.pinduoduo.friend.listener.e.d(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.GoodsListFragment
    protected boolean bindAdapter() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.GoodsListFragment, com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public boolean isShowShare() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onShare() {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    /* renamed from: a */
    public void showLoadDataSuccess(boolean z, FriendListResponse friendListResponse) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void showLoadDataFailure(boolean z, Exception exc) {
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public void v(List list, List list2) {
        com.xunmeng.pinduoduo.friend.listener.e.c(this, list, list2);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void showLoadDataError(boolean z, int i, HttpError httpError) {
    }
}
