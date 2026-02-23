package com.xunmeng.pinduoduo.fragment;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.interfaces.GoodsListContract;
import com.xunmeng.pinduoduo.interfaces.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsListPresenterImpl implements b {
    protected int mPageSize = GoodsConfig.getPageSize();
    public GoodsListContract.GoodsListView mView;

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void attachView(GoodsListContract.GoodsListView goodsListView) {
        this.mView = goodsListView;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    public void loadData(BaseFragment baseFragment, int i) {
    }
}
