package com.xunmeng.pinduoduo.app_search_common.filter;

import com.xunmeng.pinduoduo.app_search_common.entity.sort.DynamicSortBarModel;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.OptExposedFilterModel;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.OutSideFilterModel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface c {
    boolean A();

    void B(boolean z);

    boolean C();

    void D();

    List<SearchFilterProperty> E();

    SearchFilterPrice[] F();

    SearchFilterPrice[] G(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list);

    List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> k();

    List<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> l();

    OptExposedFilterModel m();

    OutSideFilterModel o();

    void s(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list);

    List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t();

    List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u();

    List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> v();

    List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> w();

    void x(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z);

    void y(boolean z);

    DynamicSortBarModel z();
}
