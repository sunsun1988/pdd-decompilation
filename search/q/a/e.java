package com.xunmeng.pinduoduo.search.q.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    @SerializedName("suggestion")
    private String e;
    @SerializedName("mall_head")
    private com.xunmeng.pinduoduo.search.common_mall.c f;
    @SerializedName("tag_list")
    private List<String> g;
    @SerializedName("query_list")
    private List<String> h;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return q.a(this.e, eVar.e) && q.a(this.f, eVar.f);
    }

    public int hashCode() {
        return q.c(this.e, this.f);
    }

    public String a() {
        return this.e;
    }

    public com.xunmeng.pinduoduo.search.common_mall.c b() {
        return this.f;
    }

    public List<String> c() {
        return this.g;
    }

    public List<String> d() {
        return this.h;
    }
}
