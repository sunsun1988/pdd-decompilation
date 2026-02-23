package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    @SerializedName("goods_id")

    /* renamed from: a  reason: collision with root package name */
    public String f15059a;
    @SerializedName("mall_id")
    public String b;

    public String toString() {
        return "CombineExchangeCardEntity{goodsId='" + this.f15059a + "', mallId='" + this.b + "'}";
    }

    public c(String str, String str2) {
        this.f15059a = str;
        this.b = str2;
    }
}
