package com.xunmeng.pinduoduo.app_search_common.sort;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface ISortBarController extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        a a(com.xunmeng.pinduoduo.app_search_common.d.c cVar);

        a b(com.xunmeng.pinduoduo.app_search_common.filter.c cVar);

        a c(com.xunmeng.pinduoduo.app_search_common.viewmodel.a aVar);

        a d(LayoutInflater layoutInflater, ViewGroup viewGroup);

        View e();
    }

    a build();

    int getSortBarHeight();

    void invalidateSortFilterBrandView();

    void invalidateSortFilterView();

    boolean isVisible();

    void setSortFilterController(h hVar);

    void setVisible(boolean z);
}
