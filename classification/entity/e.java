package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    @SerializedName("outside_filter")
    private List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> c;
    @SerializedName("sort")
    private List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> d;

    public List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> a() {
        return this.c;
    }

    public List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> b() {
        return this.d;
    }
}
