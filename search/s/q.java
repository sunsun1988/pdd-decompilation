package com.xunmeng.pinduoduo.search.s;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    public static SearchDirectMallEntity a(SearchResponse searchResponse) {
        if (searchResponse == null) {
            return null;
        }
        if (!searchResponse.getSearchMallList().isEmpty()) {
            return (SearchDirectMallEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(searchResponse.getSearchMallList(), 0);
        }
        SearchResponse.b searchDirectMallResponse = searchResponse.getSearchDirectMallResponse();
        if (searchDirectMallResponse == null) {
            return null;
        }
        List<SearchDirectMallEntity> a2 = searchDirectMallResponse.a();
        if (a2.isEmpty()) {
            return null;
        }
        return (SearchDirectMallEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, 0);
    }

    public static int c(SearchResponse searchResponse, List<com.xunmeng.pinduoduo.search.entity.b.a> list, String str) {
        com.xunmeng.pinduoduo.search.entity.w tagExt;
        if (searchResponse == null || list == null || TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.aop_defensor.l.R(SearchSortType.DEFAULT.sort(), str) || searchResponse.getQ_opt() != 2 || TextUtils.isEmpty(searchResponse.getQc())) {
            return -1;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            SearchResultEntity e = ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).e();
            if (e != null && (tagExt = e.getTagExt()) != null && tagExt.a() == 2) {
                if (i == 0 || TextUtils.isEmpty(searchResponse.getQc())) {
                    return -1;
                }
                return i;
            }
        }
        return -1;
    }

    private static boolean f(int i, int i2, boolean z) {
        if (i == 0 && i2 == 1) {
            return true;
        }
        return (z && i == -1 && i2 == 2) || i2 == 3;
    }

    public static boolean b(SearchStarMallAds searchStarMallAds) {
        List<SearchStarMallAds.MallEntity> malls;
        if (searchStarMallAds != null && (malls = searchStarMallAds.getMalls()) != null && !malls.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void e(SearchResponse searchResponse) {
        if (searchResponse == null) {
            return;
        }
        List<com.xunmeng.pinduoduo.search.entity.b.a> items = searchResponse.getItems();
        CollectionUtils.removeNull(items);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(items);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.search.entity.b.a) V.next()).a();
        }
    }

    public static int d(List<com.xunmeng.pinduoduo.search.entity.b.a> list, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (list.isEmpty()) {
            return -1;
        }
        SearchResultEntity e = ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).e();
        if (e != null) {
            i2 = e.getListType();
        } else {
            i2 = 0;
        }
        if (f(i, i2, z)) {
            return 0;
        }
        for (int i5 = 1; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i5++) {
            SearchResultEntity e2 = ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i5 - 1)).e();
            SearchResultEntity e3 = ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i5)).e();
            if (e2 != null) {
                i3 = e2.getListType();
            } else {
                i3 = 0;
            }
            if (e3 != null) {
                i4 = e3.getListType();
            } else {
                i4 = 0;
            }
            if (f(i3, i4, z)) {
                return i5;
            }
        }
        return -1;
    }
}
