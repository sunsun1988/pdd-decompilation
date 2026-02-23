package com.xunmeng.pinduoduo.mall.entity.combinedOrder;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.combiner_order.u;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    @SerializedName("goods_list")
    private List<c> d;
    @SerializedName("mergePayRuleVO")
    private u e;
    @SerializedName("has_more")
    private boolean f;
    @SerializedName("front_control")
    private JsonElement g;

    public List<c> a() {
        List<c> list = this.d;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public boolean b() {
        return this.f;
    }

    public JsonElement c() {
        return this.g;
    }
}
