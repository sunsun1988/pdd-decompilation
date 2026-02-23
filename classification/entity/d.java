package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.FilterResponse;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends FilterResponse {
    @SerializedName("tag_name")
    private List<f> b;

    public List<f> a() {
        List<f> list = this.b;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
