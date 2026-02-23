package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.FilterResponse;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends FilterResponse {
    @SerializedName("total_num_str")
    private String d;
    @SerializedName("brand_sidebars")
    private List<n> e;
    @SerializedName("mixed_sidebars")
    private List<n> f;

    public List<n> c() {
        List<n> list = this.f;
        if (list != null) {
            return list;
        }
        return this.e;
    }

    public void b(String str) {
        this.d = str;
    }

    public String a() {
        return this.d;
    }
}
