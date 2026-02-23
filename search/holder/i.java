package com.xunmeng.pinduoduo.search.holder;

import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;

/* loaded from: classes5.dex */
public final /* synthetic */ class i implements com.xunmeng.pinduoduo.arch.foundation.a.e {
    private final SearchResultEntity b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.e a(SearchResultEntity searchResultEntity) {
        return new i(searchResultEntity);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
    public Object get() {
        return Boolean.valueOf(this.b.hasValidPhonePropInfo());
    }

    private i(SearchResultEntity searchResultEntity) {
        this.b = searchResultEntity;
    }
}
