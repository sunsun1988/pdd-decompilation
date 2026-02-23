package com.xunmeng.pinduoduo.app_search_common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("width")

    /* renamed from: a  reason: collision with root package name */
    public int f7786a;
    @SerializedName("height")
    public int b;
    @SerializedName("not_selected")
    public String c;
    @SerializedName("selected")
    public String d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f7786a == bVar.f7786a && this.b == bVar.b && q.a(this.c, bVar.c) && q.a(this.d, bVar.d);
    }

    public int hashCode() {
        return q.c(Integer.valueOf(this.f7786a), Integer.valueOf(this.b), this.c, this.d);
    }
}
