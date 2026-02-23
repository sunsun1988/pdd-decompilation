package com.xunmeng.pinduoduo.classification.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends com.xunmeng.pinduoduo.app_search_common.filter.entity.d {

    /* renamed from: a  reason: collision with root package name */
    private final String f13285a;
    private final String b;

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        String str = this.f13285a;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        if (this.b == null) {
            return com.pushsdk.a.d;
        }
        if (this.fromMidHint) {
            return this.b + "_rec";
        }
        return this.b;
    }

    public g(String str, String str2) {
        this.b = str;
        this.f13285a = str2;
    }
}
