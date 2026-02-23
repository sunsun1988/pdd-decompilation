package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

    /* renamed from: a  reason: collision with root package name */
    public String f15807a;
    @SerializedName("method")
    public String b;
    @SerializedName("params")
    public JsonElement c;

    public String toString() {
        return "DynamicApi{url=" + this.f15807a + ", method=" + this.b + ", params=" + this.c + '}';
    }
}
