package com.xunmeng.pinduoduo.search.entity.header;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.search.entity.k;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    @SerializedName("items")
    private List<k> b;

    public List<k> a() {
        List<k> list = this.b;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
