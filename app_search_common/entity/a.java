package com.xunmeng.pinduoduo.app_search_common.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a<T> {
    @SerializedName("item_type")

    /* renamed from: a  reason: collision with root package name */
    public int f7785a;
    @SerializedName("q_search")
    public JsonElement b;
    @SerializedName("item_data")
    private T d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7785a == aVar.f7785a && q.a(this.d, aVar.d);
    }

    public int hashCode() {
        return q.c(Integer.valueOf(this.f7785a), this.d);
    }

    public String toString() {
        return "CommonItemEntity{itemType=" + this.f7785a + ", itemData=" + this.d + '}';
    }

    public T c() {
        return this.d;
    }
}
