package com.xunmeng.pinduoduo.app_search_common.sort;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_search_common.filter.k;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IInnerFilterViewController extends ModuleService {
    void addOnWindowVisibilityChangedListener(k kVar);

    void bindData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar);

    void dismissView();

    View getContentView();

    int getViewVisibility();

    void hideLocalLoading();

    void initView(LayoutInflater layoutInflater, ViewGroup viewGroup);

    boolean isLocalLoadingShow();

    void setConfirmListener(View.OnClickListener onClickListener);

    void setData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z);

    void show();

    void showAsDropDown(View view);
}
