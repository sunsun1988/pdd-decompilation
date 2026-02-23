package com.xunmeng.pinduoduo.search.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends com.xunmeng.pinduoduo.app_search_common.filter.entity.d {

    /* renamed from: a  reason: collision with root package name */
    private String f20130a;

    public o() {
        this(null);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        if (TextUtils.isEmpty(this.f20130a)) {
            return ImString.get(R.string.more);
        }
        return this.f20130a;
    }

    public o(String str) {
        this.f20130a = str;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        return null;
    }
}
