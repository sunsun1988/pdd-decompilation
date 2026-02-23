package com.xunmeng.pinduoduo.effectservice.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b<T> {
    @SerializedName("result")
    private T e;
    @SerializedName("success")
    private boolean f;
    @SerializedName(Consts.ERRPR_CODE)
    private long g;

    public void b(T t) {
        this.e = t;
    }

    public void c(long j) {
        this.g = j;
    }

    public T a() {
        return this.e;
    }

    public long d() {
        return this.g;
    }
}
