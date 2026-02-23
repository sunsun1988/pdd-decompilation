package com.xunmeng.pinduoduo.search.search_mall.a.a;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    @SerializedName("p_search")
    private JsonElement c;
    @SerializedName("items")
    private List<a> d;
    @SerializedName("shade_word")
    private String e;

    public List<a> a() {
        List<a> list = this.d;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public String b() {
        return this.e;
    }
}
