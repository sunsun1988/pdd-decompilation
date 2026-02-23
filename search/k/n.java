package com.xunmeng.pinduoduo.search.k;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.r;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface n {
    void A(r rVar, Exception exc);

    void B(r rVar);

    void T(int i, r rVar, SearchResponse searchResponse, Map<String, String> map, com.xunmeng.pinduoduo.basekit.http.c.a aVar);

    void w(int i, r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map);

    void x(int i, r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map);

    void y(r rVar);

    void z(int i, r rVar, HttpError httpError);
}
