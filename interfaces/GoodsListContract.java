package com.xunmeng.pinduoduo.interfaces;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface GoodsListContract {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface GoodsListView<T> extends com.aimi.android.common.mvp.a, IBaseGoodsListener {
        boolean isShowShare();

        void onBack();

        void onGo2Top();

        void onGo2Top(int i);

        void onHeaderDoubleTap();

        void onShare();

        void showGo2Top(boolean z);

        void showLoadDataError(boolean z, int i, HttpError httpError);

        void showLoadDataFailure(boolean z, Exception exc);

        void showLoadDataSuccess(boolean z, T t);
    }
}
