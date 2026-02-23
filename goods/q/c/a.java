package com.xunmeng.pinduoduo.goods.q.c;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("date")

    /* renamed from: a  reason: collision with root package name */
    public long f16133a;
    @SerializedName("goods_list")
    private List<String> c;

    public a(List<String> list, long j) {
        this.c = list;
        this.f16133a = j;
    }

    public List<String> b() {
        return this.c;
    }
}
