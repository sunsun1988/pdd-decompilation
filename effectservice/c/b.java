package com.xunmeng.pinduoduo.effectservice.c;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface b extends c {
    void cacheBizTypeEffectList(int i, String str);

    void cacheBizTypeResourceMap(int i, String str);

    void cacheChangeFaceAbResult(int i);

    void cacheChangeFaceResult(int i);

    void cacheResourceMap(String str);

    boolean clearCacheForOnce();

    long get240WhiteListBizId();

    long get240WhiteListTestId();

    String getApi240WhiteListUrl();

    String getApiDomain();

    String getApiEffectResourceUrlWithoutAuth();

    String getApiEffectTabListUrl();

    String getApplicationId();

    String getBizTypeCachedEffectList(int i);

    String getCacheBizTypeResourceMap(int i);

    int getCacheChangeFaceAbResult();

    int getCacheChangeFaceResult();

    long getChangeFaceAuthAbBizId();

    long getChangeFaceAuthAbTestId();

    long getChangeFaceAuthBizId();

    long getChangeFaceAuthTestId();

    String getResourceMap();
}
